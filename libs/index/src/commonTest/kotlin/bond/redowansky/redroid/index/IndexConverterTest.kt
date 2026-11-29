package bond.redowansky.redroid.index

import com.goncalossilva.resources.Resource
import kotlin.test.Test
import kotlin.test.assertEquals
import bond.redowansky.redroid.index.IndexParser.parseV1
import bond.redowansky.redroid.index.v2.IndexV2
import bond.redowansky.redroid.test.TestDataEmptyV2
import bond.redowansky.redroid.test.TestDataMaxV2
import bond.redowansky.redroid.test.TestDataMidV2
import bond.redowansky.redroid.test.TestDataMinV2
import bond.redowansky.redroid.test.TestUtils.sorted
import bond.redowansky.redroid.test.v1compat

internal class IndexConverterTest {

  @Test
  fun testEmpty() {
    testConversation("index-empty-v1.json", TestDataEmptyV2.index.v1compat())
  }

  @Test
  fun testMin() {
    testConversation("index-min-v1.json", TestDataMinV2.index.v1compat())
  }

  @Test
  fun testMid() {
    testConversation("index-mid-v1.json", TestDataMidV2.indexCompat)
  }

  @Test
  fun testMax() {
    testConversation("index-max-v1.json", TestDataMaxV2.indexCompat)
  }

  private fun testConversation(file: String, expectedIndex: IndexV2) {
    val indexV1Res = Resource(file)
    val indexV1Str = indexV1Res.readText()
    val indexV1 = parseV1(indexV1Str)

    val v2 = IndexConverter().toIndexV2(indexV1)

    assertEquals(expectedIndex.sorted(), v2.sorted())
  }
}
