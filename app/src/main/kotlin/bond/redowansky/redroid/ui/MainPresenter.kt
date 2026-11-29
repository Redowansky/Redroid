package bond.redowansky.redroid.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import bond.redowansky.redroid.settings.SettingsConstants.PREF_DEFAULT_ACCENT_COLOR
import bond.redowansky.redroid.settings.SettingsConstants.PREF_DEFAULT_DYNAMIC_COLORS
import bond.redowansky.redroid.ui.apps.AppWithIssueItem

data class MainModel(
  val dynamicColors: Boolean,
  val accentColor: String = PREF_DEFAULT_ACCENT_COLOR,
  val numUpdates: Int,
  val hasAppIssues: Boolean,
  val showOnboarding: Boolean,
)

@Composable
fun MainPresenter(
  dynamicColorsFlow: Flow<Boolean>,
  accentColorFlow: Flow<String>,
  numUpdatesFlow: StateFlow<Int>,
  appsWithIssuesFlow: StateFlow<List<AppWithIssueItem>?>,
  showOnboardingFlow: StateFlow<Boolean>,
): MainModel {
  return MainModel(
    dynamicColors = dynamicColorsFlow.collectAsState(initial = PREF_DEFAULT_DYNAMIC_COLORS).value,
    accentColor = accentColorFlow.collectAsState(initial = PREF_DEFAULT_ACCENT_COLOR).value,
    numUpdates = numUpdatesFlow.collectAsState().value,
    hasAppIssues = !appsWithIssuesFlow.collectAsState().value.isNullOrEmpty(),
    showOnboarding = showOnboardingFlow.collectAsState().value,
  )
}
