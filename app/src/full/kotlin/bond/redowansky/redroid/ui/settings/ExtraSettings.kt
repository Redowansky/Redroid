package bond.redowansky.redroid.ui.settings

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import me.zhanghai.compose.preference.preference
import bond.redowansky.redroid.R
import bond.redowansky.redroid.ui.ipfs.IpfsGatewaySettingsActivity
import bond.redowansky.redroid.ui.panic.PanicActivity

fun LazyListScope.extraPrivacySettings(context: Context) {
  preference(
    key = "panic",
    icon = {},
    title = { Text(stringResource(R.string.panic_settings)) },
    summary = { Text(stringResource(R.string.panic_settings_summary)) },
    onClick = {
      val intent = Intent(context, PanicActivity::class.java)
      context.startActivity(intent)
    },
  )
}

fun LazyListScope.extraNetworkSettings(context: Context) {
  preference(
    key = "ipfsGateways",
    icon = {},
    title = { Text(stringResource(R.string.ipfsgw_title)) },
    summary = { Text(stringResource(R.string.ipfsgw_summary_new)) },
    onClick = {
      val intent = Intent(context, IpfsGatewaySettingsActivity::class.java)
      context.startActivity(intent)
    },
  )
}
