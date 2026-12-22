package day10

import util.Point2D

fun sayHello() = "Hello"

fun partOne(data:List<List<String>>):Long {
    val x = data.map{map ->
        val robots = map.robots()
        robots.sumOf { start ->
            map.route(start, setOf(start)).size}.toLong()
    }.fold(1L){a,n -> a * n}
    return x
}


data class Direction(val name:Char, val bearing: Point2D)

val directions = setOf(
    Direction('D',Point2D(0,1)),
    Direction('U',Point2D(0,-1)),
    Direction('R',Point2D(1,0)),
    Direction('L',Point2D(-1,0))
)

fun List<String>.robots() = indices.flatMap{y -> first().indices.mapNotNull{ x -> if (this[y][x] == '@') Point2D(x,y) else null } }

fun List<String>.route( position:Point2D, visited:Set<Point2D>, steps:List<Direction> = listOf() ):List<Direction> {
    if (charAt(position) == 'S') return steps
    val validSteps = directions.filter{
        (position + it.bearing) !in visited && (charAt(position + it.bearing) == '.' || charAt(position + it.bearing) == 'S')
    }
    return validSteps.flatMap { direction ->

        route(position + direction.bearing, visited + position, steps + direction )
    }
}

fun List<String>.charAt(position:Point2D) = this[position.y][position.x]