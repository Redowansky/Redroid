package bond.redowansky.redroid.ui.repositories.add

import android.app.Application
import androidx.core.net.toUri
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import mu.KotlinLogging
import bond.redowansky.redroid.download.NetworkMonitor
import bond.redowansky.redroid.index.RepoManager
import bond.redowansky.redroid.repo.AddRepoError
import bond.redowansky.redroid.repo.AddRepoState
import bond.redowansky.redroid.repo.Added
import bond.redowansky.redroid.repo.Adding
import bond.redowansky.redroid.repo.Fetching
import bond.redowansky.redroid.repo.None
import bond.redowansky.redroid.settings.SettingsManager
import bond.redowansky.redroid.updates.UpdatesManager
import bond.redowansky.redroid.utils.IoDispatcher

@HiltViewModel
class AddRepoViewModel
@Inject
constructor(
  app: Application,
  networkMonitor: NetworkMonitor,
  private val settingsManager: SettingsManager,
  private val repoManager: RepoManager,
  private val updateManager: UpdatesManager,
  @param:IoDispatcher private val ioScope: CoroutineScope,
) : AndroidViewModel(app) {

  private val log = KotlinLogging.logger {}
  val state: StateFlow<AddRepoState> = repoManager.addRepoState

  val proxyConfig = settingsManager.proxyConfig
  val networkState = networkMonitor.networkState

  override fun onCleared() {
    log.info { "onCleared() abort adding repository" }
    repoManager.abortAddingRepository()
  }

  fun onFetchRepo(uriStr: String) {
    val uri = uriStr.trim().toUri()
    if (repoManager.isSwapUri(uri)) {
      // TODO full only
    } else {
      repoManager.abortAddingRepository()
      repoManager.fetchRepositoryPreview(uri.toString(), proxyConfig)
    }
  }

  fun addFetchedRepository() {
    log.info { "addFetchedRepository()" }
    ioScope.launch {
      repoManager.addFetchedRepository()
      // wait for repo to get added, so we can load updates afterward
      repoManager.addRepoState.collect {
        when (it) {
          is Fetching,
          Adding,
          None -> {}
          is Added -> {
            updateManager.loadUpdates().join()
            cancel()
          }
          is AddRepoError -> cancel()
        }
      }
    }
  }

  fun onNotWarnWhenMetered() {
    settingsManager.onDontWarnOnMeteredNetwork()
  }
}
