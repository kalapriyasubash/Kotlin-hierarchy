
package hierarchy

interface Hierarchy {
    val size: Int
    fun nodeId(index: Int): Int
    fun depth(index: Int): Int

    fun formatString(): String =
        (0 until size).joinToString(", ", "[", "]") { i -> "${nodeId(i)}:${depth(i)}" }
}

fun Hierarchy.filter(nodeIdPredicate: (Int) -> Boolean): Hierarchy {
    val outIds = ArrayList<Int>()
    val outDepths = ArrayList<Int>()

    val parentIncludedAtDepth = HashMap<Int, Boolean>()

    for (i in 0 until size) {
        val id = nodeId(i)
        val d = depth(i)

        val parentOk = if (d == 0) true else parentIncludedAtDepth[d - 1] == true
        val thisOk = parentOk && nodeIdPredicate(id)

        parentIncludedAtDepth[d] = thisOk

        if (thisOk) {
            val newDepth = if (d == 0) 0 else outDepths.size.let {
                // Determine new depth = parent depth +1 if parent exists else 0
                val parentLevel = (0 until outDepths.size).filter { outDepths[it] == d-1 }
                if (parentLevel.isNotEmpty()) d else 0
            }
            outIds.add(id)
            outDepths.add(if (d == 0) 0 else outDepths.lastOrNull { it < d }?.plus(1) ?: 0)
        }
    }

    return ArrayBasedHierarchy(outIds.toIntArray(), outDepths.toIntArray())
}

class ArrayBasedHierarchy(
    private val myNodeIds: IntArray,
    private val myDepths: IntArray,
) : Hierarchy {
    override val size: Int get() = myDepths.size
    override fun nodeId(index: Int): Int = myNodeIds[index]
    override fun depth(index: Int): Int = myDepths[index]
}
