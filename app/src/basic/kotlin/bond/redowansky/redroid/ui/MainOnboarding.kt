package bond.redowansky.redroid.ui

import androidx.compose.runtime.Composable
import com.viktormykhailiv.compose.hints.Hint
import com.viktormykhailiv.compose.hints.HintProperties
import com.viktormykhailiv.compose.hints.rememberHint
import bond.redowansky.redroid.ui.navigation.NavigationKey

@Composable
@Suppress("unused") // used in full flavor
fun getMainOnboardingHint(onOnboardingSeen: () -> Unit, onNav: (NavigationKey) -> Unit): Hint {
  return rememberHint(HintProperties(dismissOnClickOutside = true)) {}
}
