package bond.redowansky.redroid.ui.panic

import bond.redowansky.redroid.download.PackageName

data class PanicSettingsState(
  val panicApps: List<PanicApp?> = listOf(null),
  val selectedPanicApp: PanicApp? = null,
) {
  val actionsEnabled: Boolean = selectedPanicApp != null
}

data class PanicApp(val packageName: String, val name: String) {
  val iconModel = PackageName(packageName, null, true)
}
