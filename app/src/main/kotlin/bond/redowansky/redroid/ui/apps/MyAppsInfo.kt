package bond.redowansky.redroid.ui.apps

import bond.redowansky.redroid.database.AppListSortOrder
import bond.redowansky.redroid.download.NetworkState
import bond.redowansky.redroid.install.InstallConfirmationState

interface MyAppsInfo {
  val model: MyAppsModel
  val actions: MyAppsActions
}

data class MyAppsModel(
  val appToConfirm: InstallingAppItem? = null,
  val appUpdates: List<AppUpdateItem>? = null,
  val installingApps: List<InstallingAppItem>,
  val appsWithIssue: List<AppWithIssueItem>? = null,
  val installedApps: List<InstalledAppItem>? = null,
  val showUpdatesHint: Boolean,
  val showAppIssueHint: Boolean,
  val sortOrder: AppListSortOrder = AppListSortOrder.NAME,
  val networkState: NetworkState,
  val isSearching: Boolean = false,
  val appUpdatesBytes: Long? = null,
) {
  val showClearInstallingAppsButton: Boolean = installingApps.all { !it.installState.showProgress }
}

interface MyAppsActions {
  fun updateAll()

  fun changeSortOrder(sort: AppListSortOrder)

  fun search(query: String)

  fun confirmAppInstall(packageName: String, state: InstallConfirmationState)

  fun clearInstallingApps()

  fun ignoreAppIssue(item: AppWithIssueItem)

  fun onUpdatesHintSeen()

  fun onAppIssueHintSeen()

  fun onNotWarnWhenMetered()

  fun checkForUpdates()

  fun exportInstalledApps()
}
