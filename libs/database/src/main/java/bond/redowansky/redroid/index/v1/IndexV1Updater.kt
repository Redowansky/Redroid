@file:Suppress("DEPRECATION")

package bond.redowansky.redroid.index.v1

import mu.KotlinLogging
import bond.redowansky.redroid.CompatibilityChecker
import bond.redowansky.redroid.database.DbV1StreamReceiver
import bond.redowansky.redroid.database.FDroidDatabase
import bond.redowansky.redroid.database.FDroidDatabaseInt
import bond.redowansky.redroid.database.Repository
import bond.redowansky.redroid.database.RepositoryDaoInt
import bond.redowansky.redroid.download.DownloaderFactory
import bond.redowansky.redroid.index.IndexFormatVersion
import bond.redowansky.redroid.index.IndexFormatVersion.ONE
import bond.redowansky.redroid.index.IndexUpdateListener
import bond.redowansky.redroid.index.IndexUpdateResult
import bond.redowansky.redroid.index.IndexUpdater
import bond.redowansky.redroid.index.RepoUriBuilder
import bond.redowansky.redroid.index.TempFileProvider
import bond.redowansky.redroid.index.defaultRepoUriBuilder
import bond.redowansky.redroid.index.setIndexUpdateListener
import bond.redowansky.redroid.index.v2.FileV2

public const val SIGNED_FILE_NAME: String = "index-v1.jar"

public class IndexV1Updater(
  database: FDroidDatabase,
  private val tempFileProvider: TempFileProvider,
  private val downloaderFactory: DownloaderFactory,
  private val repoUriBuilder: RepoUriBuilder = defaultRepoUriBuilder,
  private val compatibilityChecker: CompatibilityChecker,
  private val listener: IndexUpdateListener? = null,
) : IndexUpdater() {

  private val log = KotlinLogging.logger {}
  public override val formatVersion: IndexFormatVersion = ONE
  private val db: FDroidDatabaseInt = database as FDroidDatabaseInt
  override val repoDao: RepositoryDaoInt = db.getRepositoryDao()

  override fun updateRepo(repo: Repository): IndexUpdateResult {
    // Normally, we shouldn't allow repository downgrades and assert the condition below.
    // However, F-Droid is concerned that late v2 bugs will require users to downgrade to v1,
    // as it happened already with the migration from v0 to v1.
    if (repo.formatVersion != null && repo.formatVersion != ONE) {
      log.error { "Format downgrade for ${repo.address}" }
    }
    val file = tempFileProvider.createTempFile(null)
    val downloader =
      downloaderFactory
        .createWithTryFirstMirror(
          repo = repo,
          uri = repoUriBuilder.getUri(repo, SIGNED_FILE_NAME),
          indexFile = FileV2.fromPath("/$SIGNED_FILE_NAME"),
          destFile = file,
        )
        .apply {
          cacheTag = repo.lastETag
          setIndexUpdateListener(listener, repo)
        }
    try {
      downloader.download()
      if (!downloader.hasChanged()) return IndexUpdateResult.Unchanged
      val eTag = downloader.cacheTag

      val verifier = IndexV1Verifier(file, repo.certificate, null)
      db.runInTransaction {
        verifier.getStreamAndVerify { inputStream ->
          listener?.onUpdateProgress(repo, 0, 0)
          val streamReceiver = DbV1StreamReceiver(db, repo.repoId, compatibilityChecker)
          val streamProcessor = IndexV1StreamProcessor(streamReceiver, repo.timestamp)
          streamProcessor.process(inputStream)
        }
        // update RepositoryPreferences with timestamp and ETag (for v1)
        val updatedPrefs =
          repo.preferences.copy(
            lastUpdated = System.currentTimeMillis(),
            lastETag = eTag,
            errorCount = 0,
            lastError = null,
          )
        repoDao.updateRepositoryPreferences(updatedPrefs)
      }
    } catch (e: OldIndexException) {
      if (e.isSameTimestamp) return IndexUpdateResult.Unchanged else throw e
    } finally {
      file.delete()
    }
    return IndexUpdateResult.Processed
  }
}
