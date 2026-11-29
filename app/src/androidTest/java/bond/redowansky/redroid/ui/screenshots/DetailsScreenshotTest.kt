package bond.redowansky.redroid.ui.screenshots

import bond.redowansky.redroid.LocaleChooser.getBestLocale
import bond.redowansky.redroid.download.NetworkState
import bond.redowansky.redroid.install.InstallState
import bond.redowansky.redroid.ui.details.AppDetails
import bond.redowansky.redroid.ui.details.LoadedAppDetailsItem
import bond.redowansky.redroid.ui.details.VersionItem
import bond.redowansky.redroid.ui.utils.getAppDetailsActions
import bond.redowansky.redroid.ui.utils.testVersion1
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class DetailsScreenshotTest(localeName: String) : LocalizedScreenshotTest(localeName) {

  companion object {
    @JvmStatic @Parameterized.Parameters(name = "{0}") fun locales() = locales
  }

  @Test
  fun appDetails() =
    screenshotTest("4_Details", showBottomBar = false, dark = true) { localeList ->
      val item =
        LoadedAppDetailsItem(
          app = appMetadata,
          actions = getAppDetailsActions(),
          installState = InstallState.Unknown,
          networkState = NetworkState(isOnline = true, isMetered = false),
          name = appMetadata.name.getBestLocale(localeList) ?: "Unknown name",
          summary = appMetadata.summary.getBestLocale(localeList),
          description = appMetadata.description.getBestLocale(localeList),
          icon = appDetailsIcon,
          featureGraphic = appDetailsFeatureGraphic,
          phoneScreenshots = appDetailsScreenshots.getBestLocale(localeList) ?: emptyList(),
          versions =
            listOf(
              VersionItem(
                testVersion1,
                isInstalled = false,
                isSuggested = true,
                isCompatible = true,
                isSignerCompatible = true,
                showInstallButton = true,
              )
            ),
        )
      AppDetails(item = item, onNav = {}, onBackNav = {})
    }
}
