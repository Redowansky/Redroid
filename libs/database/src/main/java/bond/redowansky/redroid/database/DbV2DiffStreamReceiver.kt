package bond.redowansky.redroid.database

import androidx.core.os.LocaleListCompat
import kotlinx.serialization.json.JsonObject
import bond.redowansky.redroid.CompatibilityChecker
import bond.redowansky.redroid.index.v2.IndexV2DiffStreamReceiver

internal class DbV2DiffStreamReceiver(
  private val db: FDroidDatabaseInt,
  private val repoId: Long,
  private val compatibilityChecker: CompatibilityChecker,
) : IndexV2DiffStreamReceiver {

  private val locales: LocaleListCompat = LocaleListCompat.getDefault()

  override fun receiveRepoDiff(version: Long, repoJsonObject: JsonObject) {
    db.getRepositoryDao().updateRepository(repoId, version, repoJsonObject)
  }

  override fun receivePackageMetadataDiff(packageName: String, packageJsonObject: JsonObject?) {
    db.getAppDao().updateApp(repoId, packageName, packageJsonObject, locales)
  }

  override fun receiveVersionsDiff(
    packageName: String,
    versionsDiffMap: Map<String, JsonObject?>?,
  ) {
    db.getVersionDao().update(repoId, packageName, versionsDiffMap) {
      compatibilityChecker.isCompatible(it)
    }
  }

  @Synchronized
  override fun onStreamEnded() {
    db.afterUpdatingRepo(repoId)
  }
}
