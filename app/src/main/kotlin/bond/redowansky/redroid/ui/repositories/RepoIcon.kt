package bond.redowansky.redroid.ui.repositories

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.core.os.LocaleListCompat
import io.ktor.client.engine.ProxyConfig
import bond.redowansky.redroid.R
import bond.redowansky.redroid.database.Repository
import bond.redowansky.redroid.download.getImageModel
import bond.redowansky.redroid.ui.utils.AsyncShimmerImage

@Composable
fun RepoIcon(repo: Repository, proxy: ProxyConfig?, modifier: Modifier = Modifier) {
  AsyncShimmerImage(
    model = repo.getIcon(LocaleListCompat.getDefault())?.getImageModel(repo, proxy),
    contentDescription = null,
    error = painterResource(R.drawable.ic_repo_app_default),
    modifier = modifier,
  )
}
