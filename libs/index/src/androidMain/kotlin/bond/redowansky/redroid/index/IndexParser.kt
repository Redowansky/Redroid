package bond.redowansky.redroid.index

import java.io.InputStream
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.decodeFromStream
import bond.redowansky.redroid.index.v1.IndexV1
import bond.redowansky.redroid.index.v2.Entry
import bond.redowansky.redroid.index.v2.IndexV2

@OptIn(ExperimentalSerializationApi::class)
public fun IndexParser.parseV1(inputStream: InputStream): IndexV1 {
  return json.decodeFromStream(inputStream)
}

@OptIn(ExperimentalSerializationApi::class)
public fun IndexParser.parseV2(inputStream: InputStream): IndexV2 {
  return json.decodeFromStream(inputStream)
}

@OptIn(ExperimentalSerializationApi::class)
public fun IndexParser.parseEntry(inputStream: InputStream): Entry {
  return json.decodeFromStream(inputStream)
}
