package util

data class Point2D(val x:Int, val y:Int) {

    operator fun plus(other:Point2D) = Point2D(x + other.x, y + other.y)
    operator fun minus(other:Point2D) = Point2D(x - other.x, y - other.y)
    operator fun times(n:Int) = Point2D(x * n, y * n)
    fun average(other:Point2D) = Point2D((x + other.x)/2,(y + other.y)/2)

    val adjacentPoints get() = offsets.map { this + it }
    val text get() = "$x,$y"

    companion object {
        val offsets = listOf(-1,0,1).flatMap{ x -> listOf(-1,0,1).map{Point2D(x,it)}}.filter{it!=Point2D(0,0)}
        val straightOffsets = offsets.filter{it.x == 0 || it.y == 0}
        fun String.toPoint() = Point2D(split(",")[0].toInt(),split(",")[1].toInt())
    }
}

data class Point3D(val x:Int, val y:Int, val z:Int) {
    operator fun plus(other:Point3D) = Point3D(x + other.x, y + other.y, z + other.z)
    operator fun minus(other:Point3D) = Point3D(x - other.x, y - other.y, z - other.z)
}

fun <T,U>memoize(f: (T)->U, mem:MutableMap<T,U>) = { t:T -> if (t in mem) mem[t] else f(t).apply{ mem[t] = this} }
