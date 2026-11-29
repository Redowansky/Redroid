package bond.redowansky.redroid.repo

import androidx.core.os.LocaleListCompat
import bond.redowansky.redroid.LocaleChooser.getBestLocale
import bond.redowansky.redroid.database.AppOverviewItem
import bond.redowansky.redroid.database.LocalizedIcon
import bond.redowansky.redroid.database.Repository
import bond.redowansky.redroid.database.RepositoryPreferences
import bond.redowansky.redroid.database.toCoreRepository
import bond.redowansky.redroid.database.toMirrors
import bond.redowansky.redroid.database.toRepoAntiFeatures
import bond.redowansky.redroid.database.toRepoCategories
import bond.redowansky.redroid.database.toRepoReleaseChannel
import bond.redowansky.redroid.index.IndexFormatVersion
import bond.redowansky.redroid.index.v2.IndexV2StreamReceiver
import bond.redowansky.redroid.index.v2.PackageV2
import bond.redowansky.redroid.index.v2.RepoV2

internal open class RepoV2StreamReceiver(
  private val receiver: RepoPreviewReceiver,
  private val certificate: String,
  private val username: String?,
  private val password: String?,
) : IndexV2StreamReceiver {

  companion object {
    fun getRepository(
      repo: RepoV2,
      version: Long,
      formatVersion: IndexFormatVersion,
      certificate: String,
      username: String?,
      password: String?,
    ) =
      Repository(
        repository =
          repo.toCoreRepository(
            version = version,
            formatVersion = formatVersion,
            certificate = certificate,
          ),
        mirrors = repo.mirrors.toMirrors(REPO_ID),
        antiFeatures = repo.antiFeatures.toRepoAntiFeatures(REPO_ID),
        categories = repo.categories.toRepoCategories(REPO_ID),
        releaseChannels = repo.releaseChannels.toRepoReleaseChannel(REPO_ID),
        preferences =
          RepositoryPreferences(
            repoId = REPO_ID,
            weight = 0,
            enabled = true,
            username = username,
            password = password,
          ),
      )

    fun getAppOverViewItem(packageName: String, p: PackageV2, locales: LocaleListCompat) =
      AppOverviewItem(
        repoId = REPO_ID,
        packageName = packageName,
        added = p.metadata.added,
        lastUpdated = p.metadata.lastUpdated,
        name = p.metadata.name.getBestLocale(locales),
        summary = p.metadata.summary.getBestLocale(locales),
        internalName = p.metadata.name,
        internalSummary = p.metadata.summary,
        antiFeatures = p.versions.values.lastOrNull()?.antiFeatures,
        localizedIcon =
          p.metadata.icon?.map { (locale, file) ->
            LocalizedIcon(
              repoId = 0L,
              packageName = packageName,
              type = "icon",
              locale = locale,
              name = file.name,
              sha256 = file.sha256,
              size = file.size,
              ipfsCidV1 = file.ipfsCidV1,
            )
          },
        isCompatible = true, // not concerned with compatibility at this point
      )
  }

  private val locales: LocaleListCompat = LocaleListCompat.getDefault()

  override fun receive(repo: RepoV2, version: Long) {
    receiver.onRepoReceived(
      getRepository(
        repo = repo,
        version = version,
        formatVersion = IndexFormatVersion.TWO,
        certificate = certificate,
        username = username,
        password = password,
      )
    )
  }

  override fun receive(packageName: String, p: PackageV2) {
    receiver.onAppReceived(getAppOverViewItem(packageName, p, locales))
  }

  override fun onStreamEnded() {}
}
