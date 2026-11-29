package bond.redowansky.redroid.database

import kotlin.test.assertEquals
import kotlin.test.assertNull
import bond.redowansky.redroid.test.TestRepoUtils.getRandomLocalizedFileV2
import bond.redowansky.redroid.test.TestUtils.getRandomList
import bond.redowansky.redroid.test.TestUtils.getRandomString
import org.junit.Test

internal class ConvertersTest {

  @Test
  fun testListConversion() {
    val list = getRandomList { getRandomString() }

    val str = Converters.listStringToString(list)
    val convertedList = Converters.fromStringToListString(str)
    assertEquals(list, convertedList)
  }

  @Test
  fun testEmptyListConversion() {
    val list = emptyList<String>()

    val str = Converters.listStringToString(list)
    assertNull(str)
    assertNull(Converters.listStringToString(null))
    val convertedList = Converters.fromStringToListString(str)
    assertEquals(list, convertedList)
  }

  @Test
  fun testFileV2Conversion() {
    val file = getRandomLocalizedFileV2()

    val str = Converters.localizedFileV2toString(file)
    val convertedFile = Converters.fromStringToLocalizedFileV2(str)
    assertEquals(file, convertedFile)
  }
}
