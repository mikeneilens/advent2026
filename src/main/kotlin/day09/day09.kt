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

val validSteps = mapOf(
    '-' to setOf(Point2D(-1,0),Point2D(+1,0)),
    '|' to setOf(Point2D(0,-1),Point2D(0,1)),
    'F' to setOf(Point2D(1,0),Point2D(0,1)),
    '7' to setOf(Point2D(-1,0),Point2D(0,1)),
    'L' to setOf(Point2D(1,0),Point2D(0,-1)),
    'J' to setOf(Point2D(-1,0),Point2D(0,-1)),
)

fun Map<Point2D, Char>.updateUntilDone():Map<Point2D, Char> {
    val newMap = updateMap()
    return if (newMap.values.count { it == '.'} == this.values.count { it == '.'} ) newMap
    else newMap.updateUntilDone()
}

fun Map<Point2D, Char>.updateMap():Map<Point2D, Char> {
    val output =  this.toMutableMap()
    forEach { key, value ->
        if (value == '.') output[key] = findNewChars(key).let{ newChars -> if (newChars.size == 1) newChars.first() else '.'  }
    }
    return output
}
fun Map<Point2D, Char>.findNewChars(position:Point2D):Set<Char> {
    val validOptions = validNeighbours.filter{ (_, offsets) ->
            offsets.all{ (offset, validCharacters) ->
                getValue(position + offset) in validCharacters
            }
        }
    return  if (validOptions.keys.size == 1) validOptions.keys else validOptions.keys.filter{(connectsToADot(position, it))}.toSet()
}

fun Map<Point2D, Char>.connectsToADot(position:Point2D, char:Char) =
      validSteps.getValue(char).any{ getValue(position + it) == '.'}

fun partTwo(data:List<String>):Long {
    val grids = data.toMap().addBoundary().replaceDots()
    val answer = grids.first{
        val walkedMap = it.toMutableMap();
        val start = walkedMap.toList().first{it.second == 'F'}.first ;
        walkedMap.walk(start);
        walkedMap.hasNoWires() }
    answer.asList().forEach { println(it) }
    return answer.printTimes()
}

fun Map<Point2D, Char>.replaceDots():List<Map<Point2D, Char>> {
    if ('.' !in values) return listOf(this)
    val point = toList().first{ it.second == '.'}.first
    val newMaps = updateMaps(point)
    return newMaps.flatMap{newMap -> newMap.replaceDots()}
}

fun Map<Point2D, Char>.updateMaps(point:Point2D):List<Map<Point2D, Char>> {
    return findNewChars(point).map{newChar ->
        val output =  this.toMutableMap()
        output[point] = newChar
        output
    }
}

fun MutableMap<Point2D, Char>.walk(point:Point2D) {
    if (this.hasNoWires()) {
        return
    }
    val validSteps = validSteps.getValue((getValue(point)))
    this[point] = '.'
    val nextPoint:List<Point2D> =
        validSteps.mapNotNull { validStep -> if (getValue(point + validStep) != '.' && getValue(point + validStep) != '#') point + validStep else null }
    if (nextPoint.isEmpty()) {
        return
    }
    return walk(nextPoint.first())
}

fun Map<Point2D, Char>.hasNoWires() = values.all { it == '#' || it == '.' }

fun Map<Point2D, Char>.printTimes() = toList().sumOf { (p, c) -> calcPrintTimes(p,c) }

fun calcPrintTimes(p:Point2D, char:Char, printTimes:Map<Char,Long> = mapOf('|' to 2, '-' to 3, 'F' to 5, '7' to 7, 'L' to 11, 'J' to 13)) =
    (printTimes[char] ?: 0) * (1 + p.y + p.x * 1000L)

fun Map<Point2D, Char>.asList() = ((keys.minOf{it.y})..(keys.maxOf{it.y})).map{y-> ((keys.minOf{it.x})..(keys.maxOf{it.x})).map{x -> this[Point2D(x,y)]}.joinToString("") }