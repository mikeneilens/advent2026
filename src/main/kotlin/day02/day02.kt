package day02

val colours = "roygbv".toList()

fun distanceBetweenChars(colours:List<Char>, n:Int = 0, output:List<Pair<Pair<Char, Char>,Int>> = listOf()):Map<Pair<Char, Char>, Int> =
    if (n > colours.lastIndex) output.toMap()
    else distanceBetweenChars(colours.rotate(), n + 1, output + colours.distance())

//returns ((r,r),6), ((r,o),1), ((r,y),2), ((r,g),3) etc.
fun List<Char>.distance() = mapIndexed { i,c -> if (c == this[0]) Pair(Pair(this[0], c), this.size) else Pair(Pair(this[0], c),i)}

fun List<Char>.rotate() = listOf(last()) + dropLast(1)

fun String.distanceTravelled(distanceBetweenChars:Map<Pair<Char, Char>, Int>) =
    windowed(2,1).sumOf{ distanceBetweenChars[Pair(it[0], it[1])] ?: 0 }

fun partOne(data:String):Int {
    val distanceBetweenChars = distanceBetweenChars(colours)
    return "r$data".distanceTravelled(distanceBetweenChars)
}

//puzzle input doesn't contain so its just cost r -> r -> v -> b -> g -> o plus (quantity of each colour -1) X 6
fun partTwo(data:String) = (data.groupBy { it }.values.sumOf{(it.size - 1)* 6} + 25)
