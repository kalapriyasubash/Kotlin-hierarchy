
package hierarchy

import kotlin.test.Test
import kotlin.test.assertEquals

class FilterTest {
    @Test
    fun testBasicFilter() {
        val unfiltered = ArrayBasedHierarchy(
            intArrayOf(1,2,3,4,5,6,7,8,9,10,11),
            intArrayOf(0,1,2,3,1,0,1,0,1,1,2)
        )
        val actual = unfiltered.filter { it % 3 != 0 }
        val expected = ArrayBasedHierarchy(
            intArrayOf(1,2,5,8,10,11),
            intArrayOf(0,1,1,0,1,2)
        )
        assertEquals(expected.formatString(), actual.formatString())
    }
}
