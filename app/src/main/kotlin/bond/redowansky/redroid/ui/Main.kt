package bond.redowansky.redroid.ui

import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import bond.redowansky.redroid.search.SavedSearch
import bond.redowansky.redroid.ui.apps.myAppsEntry
import bond.redowansky.redroid.ui.categories.CategoryItem
import bond.redowansky.redroid.ui.details.NoAppSelected
import bond.redowansky.redroid.ui.details.appDetailsEntry
import bond.redowansky.redroid.ui.discover.discoverEntry
import bond.redowansky.redroid.ui.history.History
import bond.redowansky.redroid.ui.history.HistoryViewModel
import bond.redowansky.redroid.ui.lists.appListEntry
import bond.redowansky.redroid.ui.navigation.IntentRouter
import bond.redowansky.redroid.ui.navigation.MainNavKey
import bond.redowansky.redroid.ui.navigation.NavigationKey
import bond.redowansky.redroid.ui.navigation.Navigator
import bond.redowansky.redroid.ui.navigation.extraNavigationEntries
import bond.redowansky.redroid.ui.navigation.rememberNavigationState
import bond.redowansky.redroid.ui.navigation.toEntries
import bond.redowansky.redroid.ui.navigation.topLevelRoutes
import bond.redowansky.redroid.ui.repositories.repoEntry
import bond.redowansky.redroid.ui.search.GlobalSearch
import bond.redowansky.redroid.ui.search.SearchActions
import bond.redowansky.redroid.ui.search.SearchInfo
import bond.redowansky.redroid.ui.search.SearchResults
import bond.redowansky.redroid.ui.search.SearchViewModel
import bond.redowansky.redroid.ui.settings.Settings
import bond.redowansky.redroid.ui.settings.SettingsViewModel

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun Main(onListeningForIntent: () -> Unit = {}) {
  val navigationState =
    rememberNavigationState(startRoute = NavigationKey.Discover, topLevelRoutes = topLevelRoutes)
  val navigator = remember { Navigator(navigationState) }
  // set up intent routing by listening to new intents from activity
  val activity = (LocalActivity.current as ComponentActivity)
  DisposableEffect(navigator) {
    val intentListener = IntentRouter(navigator)
    activity.addOnNewIntentListener(intentListener)
    onListeningForIntent() // call this to get informed about initial intents we have missed
    onDispose { activity.removeOnNewIntentListener(intentListener) }
  }
  // Override the defaults so that there isn't a horizontal space between the panes.
  val windowAdaptiveInfo = currentWindowAdaptiveInfo()
  val directive =
    remember(windowAdaptiveInfo) {
      calculatePaneScaffoldDirective(windowAdaptiveInfo).copy(horizontalPartitionSpacerSize = 2.dp)
    }
  val isBigScreen = directive.maxHorizontalPartitions > 1
  var showSearchKeyboard by remember { mutableStateOf(false) }

  val entryProvider: (NavKey) -> NavEntry<NavKey> = entryProvider {
    discoverEntry(navigator)
    myAppsEntry(navigator, isBigScreen)
    appDetailsEntry(navigator, isBigScreen)
    appListEntry(navigator, isBigScreen)
    repoEntry(navigator, isBigScreen)
    entry<NavigationKey.Search>(
      metadata = ListDetailSceneStrategy.listPane("appdetails") { NoAppSelected() }
    ) {
      val viewModel = hiltViewModel<SearchViewModel>()
      GlobalSearch(
        info =
          object : SearchInfo {
            override val searchResults: SearchResults? =
              viewModel.searchResults.collectAsStateWithLifecycle().value
            override val savedSearches: List<SavedSearch>? =
              viewModel.savedSearchesFlow.collectAsStateWithLifecycle().value
            override val categories: List<CategoryItem>? =
              viewModel.categories.collectAsStateWithLifecycle(null).value
            override val autoShowKeyboard: Boolean =
              viewModel.autoShowKeyboard.collectAsStateWithLifecycle().value
            override val showKeyboard: Boolean = showSearchKeyboard
            override val actions: SearchActions = viewModel

            override fun onKeyboardShown() {
              showSearchKeyboard = false
            }
          },
        onNav = { navKey -> navigator.navigate(navKey) },
        onBack = { navigator.goBack() },
      )
    }
    entry(NavigationKey.Settings) {
      val viewModel = hiltViewModel<SettingsViewModel>()
      Settings(
        model = viewModel.model,
        onChangeAppIcon = viewModel::onChangeAppIcon,
        onSaveLogcat = {
          viewModel.onSaveLogcat(it)
          navigator.goBack()
        },
        onBackClicked = { navigator.goBack() },
      )
    }
    entry(NavigationKey.InstallationHistory) {
      val viewModel = hiltViewModel<HistoryViewModel>()
      History(
        items = viewModel.items.collectAsStateWithLifecycle().value,
        enabled = viewModel.useInstallHistory.collectAsStateWithLifecycle(null).value,
        onEnabled = viewModel::useInstallHistory,
        onDeleteAll = viewModel::deleteHistory,
        onBackClicked = { navigator.goBack() },
      )
    }
    entry(key = NavigationKey.About, metadata = ListDetailSceneStrategy.detailPane("appdetails")) {
      About(
        onBackClicked =
          if (isBigScreen) null
          else {
            { navigator.goBack() }
          }
      )
    }
    // flavor specific navigation destinations go here
    extraNavigationEntries(navigator)
  }
  val viewModel = hiltViewModel<MainViewModel>()
  MainContent(
    model = viewModel.mainModel.collectAsStateWithLifecycle().value,
    navEntries = navigationState.toEntries(entryProvider),
    directive = directive,
    isBigScreen = isBigScreen,
    showBottomBar = !isBigScreen && navigator.last is MainNavKey,
    currentNavKey = navigationState.topLevelRoute,
    onOnboardingSeen = viewModel::onOnboardingSeen,
    onNav = {
      // don't navigate, if we are already on the selected top level route
      if (navigationState.topLevelRoute == it) {
        if (navigationState.topLevelRoute == NavigationKey.Search) {
          // double tapping the search brings up the keyboard
          showSearchKeyboard = true
        }
      } else {
        navigator.navigate(it)
      }
    },
    onBack = navigator::goBack,
  )
}
