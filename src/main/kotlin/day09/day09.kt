package day09

import util.Point2D

fun partOne(data:List<String>):Long {
    val grid = data.toMap().addBoundary().updateUntilDone()
    return grid.printTimes()
}

fun List<String>.toMap() = flatMapIndexed{y, s-> s.mapIndexed { x, char -> Pair(Point2D(x, y), char) }}.toMap()

fun Map<Point2D, Char>.addBoundary():Map<Point2D, Char> {
    val newMap = toMutableMap()
    (-1..(keys.maxOf{it.x} + 1)).forEach{ newMap[Point2D(it, -1)] = '#'}
    (-1..(keys.maxOf{it.x} + 1)).forEach{newMap[Point2D(it, (keys.maxOf{it.y} + 1))] = '#'}
    (-1..(keys.maxOf{it.y} + 1)).forEach{newMap[Point2D(-1, it)] = '#'}
    (-1..(keys.maxOf{it.y} + 1)).forEach{newMap[Point2D((keys.maxOf{it.x} + 1),it)] = '#'}
    return newMap
}

val validNeighbours:Map<Char,  Map<Point2D, Set<Char>>> = mapOf(
    'F' to mapOf(Point2D(+1,+0) to setOf('.','-','7','J'),Point2D(-1,+0) to setOf<Char>('.','#','|','7','J'),
        Point2D(+0,+1) to setOf('.','|','J','L'),Point2D(+0,-1) to setOf<Char>('.','#','-','J','L')
    ),
    '7' to mapOf(Point2D(+1,+0) to setOf('.','#','|','F','L'),Point2D(-1,+0) to setOf<Char>('.','-','F','L'),
        Point2D(+0,+1) to setOf('.','|','J','L'),Point2D(+0,-1) to setOf<Char>('.','#','-','J','L')
    ),
    'L' to mapOf(Point2D(+1,+0) to setOf('.','-','7','J'),Point2D(-1,+0) to setOf<Char>('.','#','|','7','J'),
        Point2D(+0,+1) to setOf('.','#','-','F','7'),Point2D(+0,-1) to setOf<Char>('.','|','F','7')
    ),
    'J' to mapOf(Point2D(+1,+0) to setOf('.','#','|','F','L'),Point2D(-1,+0) to setOf<Char>('.','-','F','L'),
        Point2D(+0,+1) to setOf('.','#','-','F','7'),Point2D(+0,-1) to setOf<Char>('.','|','F','7')
    ),
    '-' to mapOf(Point2D(+1,+0) to setOf('.','-','7','J'),Point2D(-1,+0) to setOf<Char>('.','-','F','L'),
        Point2D(+0,+1) to setOf('.','#','-','F','7'),Point2D(+0,-1) to setOf<Char>('.','#','-','J','L')
    ),
    '|' to mapOf(Point2D(+1,+0) to setOf('.','#','|','F','L'),Point2D(-1,+0) to setOf<Char>('.','#','|','J','7'),
        Point2D(+0,+1) to setOf('.','|','J','L'),Point2D(+0,-1) to setOf<Char>('.','|','F','7')
    )
    )

fun Map<Point2D, Char>.updateUntilDone():Map<Point2D, Char> {
    val newMap = updateMap()
    if (newMap.values.count { it == '.'} == this.values.count { it == '.'} ) return newMap
    else return newMap.updateUntilDone()
}

fun Map<Point2D, Char>.updateMap():Map<Point2D, Char> {
    val output =  this.toMutableMap()
    forEach { key, value ->
        if (value == '.') output[key] = findNewChar(key) ?: '.'
    }
    return output
}
fun Map<Point2D, Char>.findNewChar(position:Point2D):Char? {
    val validOptions = validNeighbours.filter{ (_, offsets) ->
            offsets.all{ (offset, validCharacters) ->
                getValue(position + offset) in validCharacters
            }
        }

    if (validOptions.size == 1) return validOptions.keys.first() else return null
}

fun Map<Point2D, Char>.printTimes() = toList().sumOf { (p, c) -> calcPrintTimes(p,c) }

fun calcPrintTimes(p:Point2D, char:Char, printTimes:Map<Char,Long> = mapOf('|' to 2, '-' to 3, 'F' to 5, '7' to 7, 'L' to 11, 'J' to 13)) =
    (printTimes[char] ?: 0) * (1 + p.y + p.x * 1000L)