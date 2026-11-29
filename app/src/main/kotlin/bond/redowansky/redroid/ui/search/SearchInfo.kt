package bond.redowansky.redroid.ui.search

import bond.redowansky.redroid.search.SavedSearch
import bond.redowansky.redroid.ui.categories.CategoryItem

interface SearchInfo {
  val searchResults: SearchResults?
  val savedSearches: List<SavedSearch>?
  val categories: List<CategoryItem>?
  val autoShowKeyboard: Boolean
  val showKeyboard: Boolean
  val actions: SearchActions

  fun onKeyboardShown()
}

interface SearchActions {
  suspend fun onSearch(term: String)

  fun onSearchCleared()

  fun onClearSearchHistory()

  fun setAutoShowKeyboard(autoShow: Boolean)
}
