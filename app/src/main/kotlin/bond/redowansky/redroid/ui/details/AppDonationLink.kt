package bond.redowansky.redroid.ui.details

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Link
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import bond.redowansky.redroid.R
import bond.redowansky.redroid.ui.icons.Bitcoin
import bond.redowansky.redroid.ui.icons.Liberapay
import bond.redowansky.redroid.ui.icons.Litecoin
import bond.redowansky.redroid.ui.icons.OpenCollective
import bond.redowansky.redroid.ui.icons.Taler
import bond.redowansky.redroid.ui.icons.TalerNight

@Composable
fun AppDonationLink(
  link: DonateLink,
  modifier: Modifier = Modifier,
) {
  AppDetailsLink(
    when (link.type) {
      DonateType.OPEN_COLLECTIVE -> OpenCollective
      DonateType.LIBERAPAY -> Liberapay
      DonateType.BITCOIN -> Bitcoin
      DonateType.LITECOIN -> Litecoin
      DonateType.TALER -> if (isSystemInDarkTheme()) TalerNight else Taler
      DonateType.GENERIC -> Icons.Default.Link
    },
    when (link.type) {
      DonateType.OPEN_COLLECTIVE -> stringResource(R.string.open_collective)
      DonateType.LIBERAPAY -> stringResource(R.string.liberapay)
      DonateType.BITCOIN -> stringResource(R.string.bitcoin)
      DonateType.LITECOIN -> stringResource(R.string.litecoin)
      DonateType.TALER -> stringResource(R.string.taler)
      DonateType.GENERIC -> link.url
    },
    link.url,
    disableTinting = link.type != DonateType.GENERIC,
    subTitle = link.subtitle,
    modifier = modifier,
  )
}

@Preview(showBackground = true)
@Composable
fun GenericAppDonationLinkPreview() {
  AppDonationLink(
    DonateLink(
      "https://github.com/Redowansky/Redroid",
      DonateType.GENERIC,
      null,
    )
  )
}

@Preview(showBackground = true)
@Composable
fun LiberapayAppDonationLinkPreview() {
  AppDonationLink(
    DonateLink(
      "https://github.com/Redowansky/Redroid",
      DonateType.LIBERAPAY,
      "Redroid",
    )
  )
}

@Preview(showBackground = true)
@Composable
fun OpencollectiveAppDonationLinkPreview() {
  AppDonationLink(
    DonateLink(
      "https://opencollective.com/f-droid/donate",
      DonateType.OPEN_COLLECTIVE,
      "f-droid",
    )
  )
}

@Preview(showBackground = true)
@Composable
fun BitcoinAppDonationLinkPreview() {
  AppDonationLink(
    DonateLink(
      "bitcoin:bc1qd8few44yaxc3wv5ceeedhdszl238qkvu50rj4v",
      DonateType.BITCOIN,
      "bc1qd8few44yaxc3wv5ceeedhdszl238qkvu50rj4v",
    )
  )
}

@Preview(showBackground = true)
@Composable
fun LitecoinAppDonationLinkPreview() {
  AppDonationLink(
    DonateLink(
      "litecoin:lc1asdfew44asdf3wv5asdfdhdsasdf8qkvasdffff",
      DonateType.LITECOIN,
      "lc1asdfew44asdf3wv5asdfdhdsasdf8qkvasdffff",
    )
  )
}

@Preview(showBackground = true)
@Composable
fun TalerAppDonationLinkPreview() {
  AppDonationLink(
    DonateLink(
      "taler://pay-template/backend.demo.taler.net/instances/fdroid-taler-test/demo-donation",
      DonateType.TALER,
      "demo-donation",
    )
  )
}
