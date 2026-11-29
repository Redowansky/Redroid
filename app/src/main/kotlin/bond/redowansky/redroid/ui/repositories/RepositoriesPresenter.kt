package bond.redowansky.redroid.ui.repositories

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.flow.StateFlow
import bond.redowansky.redroid.R
import bond.redowansky.redroid.download.NetworkState
import bond.redowansky.redroid.ui.utils.asRelativeTimeString

@Composable
fun RepositoriesPresenter(
  context: Context,
  repositoriesFlow: StateFlow<List<RepositoryItem>?>,
  repoSortingMapFlow: StateFlow<Map<Long, Int>>,
  showOnboardingFlow: StateFlow<Boolean>,
  lastUpdateFlow: StateFlow<Long>,
  networkStateFlow: StateFlow<NetworkState>,
): RepositoryModel {
  val repositories = repositoriesFlow.collectAsState().value
  val repoSortingMap = repoSortingMapFlow.collectAsState().value
  val lastUpdated = lastUpdateFlow.collectAsState().value
  return RepositoryModel(
    repositories =
      repositories?.sortedBy { repo -> repoSortingMap[repo.repoId] ?: repoSortingMap.size },
    showOnboarding = showOnboardingFlow.collectAsState().value,
    lastCheckForUpdate =
      if (lastUpdated <= 0) {
        context.getString(R.string.repositories_last_update_never)
      } else {
        lastUpdated.asRelativeTimeString()
      },
    networkState = networkStateFlow.collectAsState().value,
  )
}
