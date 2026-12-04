package day03

import util.Point2D
import kotlin.math.max

fun sayHello() = "Hello"

fun partOne(data:List<String>):Int {
    val trees = data.getTrees()
    return trees.sumOf { tree -> data.isPartOfASquare(tree) }
}

fun List<String>.getTrees() = flatMapIndexed{row, s -> s.mapIndexedNotNull() { col, c -> if (c == '#') Point2D(col, row) else null  }}

fun List<String>.isPartOfASquare(p: Point2D):Int {
    val potentialSquares = potentialSquares(p, first().lastIndex, lastIndex)
    return potentialSquares.count{ potential -> potential.all{point: Point2D -> this[point.y][point.x] == '#' } }
}

fun potentialSquares(p:Point2D, maxWidth: Int, maxDepth:Int) =
    (1..(maxWidth - p.x)).map{offset -> listOf(p, Point2D(p.x + offset, p.y), Point2D(p.x + offset, p.y + offset), Point2D(p.x, p.y + offset))}
        .filter{it.all{it.x in 0..maxWidth && it.y in 0..maxDepth}}


fun partTwo(data:List<String>):Int {
    val trees = data.getTrees()
    return trees.sumOf { tree -> data.isPartOfASquare(tree) }
}

fun List<String>.isPartOfASquare2(p: Point2D):Int {
    val potentialSquares = potentialSquares2(p, first().lastIndex, lastIndex)
    return potentialSquares.count{ potential -> potential.all{point: Point2D -> this[point.y][point.x] == '#' } }
}

fun potentialSquares2(p:Point2D, maxWidth: Int, maxDepth:Int) =
    (1..(maxWidth - p.x)).flatMap{offset ->
        val offsets = potentialOffSets(offset)
        offsets.map { otherOffsets ->
            otherOffsets.map{p + it}
        }}.filter{it.all{it.x in 0..maxWidth && it.y in 0..maxDepth}}

fun potentialOffSets(offset:Int) =
    (0..(offset - 1)).map{ i ->
        listOf(Point2D(0,0), Point2D(offset - i, i), Point2D(offset - i * 2, offset)  ,Point2D(-i, offset - i))
    }
