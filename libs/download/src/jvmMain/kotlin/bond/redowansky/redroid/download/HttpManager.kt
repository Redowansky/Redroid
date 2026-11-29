package bond.redowansky.redroid.download

import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.cio.CIO

internal actual fun getHttpClientEngineFactory(customDns: CustomDns?): HttpClientEngineFactory<*> {
  return CIO
}
