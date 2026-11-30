package util

data class Point2D(val x:Long, val y:Long) {

    operator fun plus(other:Point2D) = Point2D(x + other.x, y + other.y)
    operator fun minus(other:Point2D) = Point2D(x - other.x, y - other.y)
    operator fun times(n:Long) = Point2D(x * n, y * n)

    val adjacentPoints get() = offsets.map { this + it }

    companion object {
        val offsets = listOf(-1L,0L,1L).flatMap{ x -> listOf(-1L,0L,1L).map{Point2D(x,it)}}.filter{it!=Point2D(0L,0L)}
        val straightOffsets = offsets.filter{it.x == 0L || it.y == 0L}
    }
}

data class Point3D(val x:Long, val y:Long, val z:Long) {

    operator fun plus(other:Point3D) = Point3D(x + other.x, y + other.y, z + other.z)
    operator fun minus(other:Point3D) = Point3D(x - other.x, y - other.y, z - other.z)

}

fun <T,U>memoize(f: (T)->U, mem:MutableMap<T,U>) = { t:T -> if (t in mem) mem[t] else f(t).apply{ mem[t] = this} }
