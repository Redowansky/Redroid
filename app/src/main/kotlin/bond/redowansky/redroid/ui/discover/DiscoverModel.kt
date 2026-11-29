package bond.redowansky.redroid.ui.discover

import bond.redowansky.redroid.download.NetworkState
import bond.redowansky.redroid.repo.RepoUpdateState
import bond.redowansky.redroid.ui.categories.CategoryGroup
import bond.redowansky.redroid.ui.categories.CategoryItem

sealed class DiscoverModel

data class FirstStartDiscoverModel(
  val networkState: NetworkState,
  val repoUpdateState: RepoUpdateState?,
) : DiscoverModel()

data object LoadingDiscoverModel : DiscoverModel()

data object NoEnabledReposDiscoverModel : DiscoverModel()

data class LoadedDiscoverModel(
  val newApps: List<AppDiscoverItem>,
  val recentlyUpdatedApps: List<AppDiscoverItem>,
  val mostDownloadedApps: List<AppDiscoverItem>?,
  val categories: Map<CategoryGroup, List<CategoryItem>>?,
  val hasRepoIssues: Boolean,
) : DiscoverModel()
