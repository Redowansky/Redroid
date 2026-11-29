package bond.redowansky.redroid.repo

import android.net.Uri
import java.io.File
import java.io.IOException
import kotlinx.serialization.SerializationException
import bond.redowansky.redroid.database.AppOverviewItem
import bond.redowansky.redroid.database.Repository
import bond.redowansky.redroid.download.NotFoundException
import bond.redowansky.redroid.index.SigningException

internal fun interface RepoFetcher {
  /**
   * Fetches the repo from the given [uri] and posts updates to [receiver].
   *
   * @return the temporary file the repo was written to. Note that the OS may delete this at any
   *   time.
   */
  @Throws(
    IOException::class,
    SigningException::class,
    NotFoundException::class,
    SerializationException::class,
  )
  suspend fun fetchRepo(
    uri: Uri,
    repo: Repository,
    receiver: RepoPreviewReceiver,
    fingerprint: String?,
  ): File
}

internal interface RepoPreviewReceiver {
  fun onRepoReceived(repo: Repository)

  fun onAppReceived(app: AppOverviewItem)
}
