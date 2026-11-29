package bond.redowansky.redroid.ui.screenshots

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.core.os.LocaleListCompat
import bond.redowansky.redroid.LocaleChooser.getBestLocale
import bond.redowansky.redroid.ui.lists.AppListItem
import bond.redowansky.redroid.ui.navigation.NavigationKey
import bond.redowansky.redroid.ui.search.GlobalSearch
import bond.redowansky.redroid.ui.search.SearchResults
import bond.redowansky.redroid.ui.utils.getSearchInfo
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class SearchScreenshotTest(localeName: String) : LocalizedScreenshotTest(localeName) {

  companion object {
    @JvmStatic @Parameterized.Parameters(name = "{0}") fun locales() = locales
  }

  @Test
  fun search() =
    screenshotTest("2_Search", currentNavKey = NavigationKey.Search, numUpdates = 0) { localeList ->
      val categories = setOf("Network Analyzer", "Social Network", "Workout")
      val results =
        SearchResults(
          categories = getCategoryItems(localeList).filter { it.id in categories },
          apps = getSearchResultItems(localeList),
        )
      GlobalSearch(
        info = getSearchInfo(results, emptyList()),
        textFieldState = rememberTextFieldState("work"),
        onNav = {},
        onBack = {},
      )
    }
}

private fun getSearchResultItems(localeList: LocaleListCompat) =
  searchResultApps.map { (packageName, metadata) ->
    AppListItem(
      repoId = 1L,
      packageName = packageName,
      name = metadata.name?.getBestLocale(localeList) ?: "Unknown",
      summary = metadata.summary?.getBestLocale(localeList) ?: "",
      lastUpdated = metadata.lastUpdated,
      isInstalled = packageName.startsWith("de"),
      isCompatible = true,
      iconModel = "https://f-droid.org/repo${metadata.icon.getBestLocale(localeList)?.name}",
    )
  }
