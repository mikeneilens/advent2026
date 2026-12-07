package day06

import util.Point2D
import kotlin.collections.getValue

fun partOne(data:List<String>):Long {
    val grid = buildGrid(data)
    return grid[grid.size/2][grid.size/2]
}

fun buildGrid(data:List<String>):List<List<Long>> {
    val connections = mutableMapOf<Long, MutableSet<Long>>()
    data.forEach{string -> string.getRelatedIds(connections)}
    val connectionSize = connections.copySizes()
    val firstLine = connections.join(connections.corner(), 3, connectionSize, listOf(), listOf(connections.corner()))
    return connections.getLines(connectionSize, listOf(firstLine))
}

fun partTwo(data:List<String>):String {
    //Calculate the weights using the relative coordinates of all 4 points:
    //lambda_1= ((y_2-y_3)*(x_4-x_3) + (x_3-x_2)*(y_4-y_3)) / ((y_2-y_3)*(x_1-x_3) + (x_3-x_2)*(y_1-y_3))
    //lambda_2= ((y_3-y_1)*(x_4-x_3) + (x_1-x_3)*(y_4-y_3)) / ((y_2-y_3)*(x_1-x_3) + (x_3-x_2)*(y_1-y_3))
    //lambda_3= 1 - lambda_1 - lambda_2
    //
    //Step 2: Apply the weights to the real coordinates
    //
    //Multiply each known real point by its corresponding weight to get \((X_4, Y_4)\):
    //X_4 = lambda_1 * X_1 + lambda_2 * X_2 + lambda_3 * X_3)
    //Y_4 = lambda_1 * Y_1 + lambda_2 * Y_2 + lambda_3* Y_3)

    val grid = buildGrid(data)
    val points = grid.flatMapIndexed { row, line -> line.mapIndexed { col, n -> Pair(Point2D(row, col), n ) } }.toMap()
    val p1 = points.positionOf(1L)
    val p2 = points.positionOf(2L)
    val p3 = points.positionOf(3L)
    val p4 = points.positionOf(2026L)

    val P1 = Point2D(47,30)
    val P2 = Point2D(29,59)
    val P3 = Point2D(56,35)

    val lambda1 = 1.0 * ((p2.y - p3.y) * (p4.x - p3.x) + (p3.x - p2.x) * (p4.y - p3.y)) / ((p2.y - p3.y)*(p1.x - p3.x) + (p3.x - p2.x)*(p1.y - p3.y))
    val lambda2 = 1.0 * ((p3.y - p1.y) * (p4.x - p3.x) + (p1.x - p3.x) * (p4.y - p3.y)) / ((p2.y - p3.y)*(p1.x - p3.x) + (p3.x - p2.x)*(p1.y - p3.y))
    val lambda3 = 1.0 - lambda1 - lambda2
    val x = (lambda1 * P1.x + lambda2 * P2.x + lambda3 * P3.x).toInt()
    val y = (lambda1 * P1.y + lambda2 * P2.y + lambda3 * P3.y).toInt()

    return "${x},${y}"
}

fun Map<Point2D, Long>.rotate(indices:IntRange) =
    swap(indices).reverse(indices)

fun Map<Point2D, Long>.swap(indices:IntRange) = indices.flatMap{ row -> indices.map{ col -> Pair(Point2D( col,  row), getValue(Point2D(row, col)))}}.toMap()
fun Map<Point2D, Long>.reverse(indices: IntRange) = indices.flatMap{ row -> indices.map{ col -> Pair(Point2D( col,  row), getValue(Point2D(col, indices.last - row)))}}.toMap()

fun Map<Point2D, Long>.positionOf(n:Long) = toList().first{it.second == n}.first

fun String.getRelatedIds(connections:MutableMap<Long, MutableSet<Long>>) {
    val id1 = split("-")[0].toLong()
    val others = split("-")[1].split(",").map(String::toLong)
    connections.add(id1, others.toSet())
    others.forEach {connections.add(it, setOf(id1))}
}

fun MutableMap<Long, MutableSet<Long>>.getLines(connectionSize:Map<Long, Int>, output:List<List<Long>> ):List<List<Long>> {
    val previousLine  = output.last()
    val previousId = previousLine[0]
    if (getValue(previousId).isEmpty()) return output
    val id = getValue(previousId).first()
    removeConnection(id, previousId)
    val newLine =  join(id, connectionSize.getValue(id) + 1, connectionSize, previousLine, listOf(id))
    return getLines(connectionSize, output + listOf(newLine))
}

fun MutableMap<Long, MutableSet<Long>>.join(id:Long, maxSize:Int, connectionSize:Map<Long, Int>, previousLine:List<Long>,  output:List<Long>):List<Long> {
    val nextId = getValue(id).first { key -> getValue(key).size <= maxSize && key !in output && (previousLine.isEmpty() || (key !in previousLine && getValue(key).any{ it in previousLine} )) }
    removeConnection(id, nextId)
    return if (connectionSize.getValue(nextId) < connectionSize.getValue(id) ) output + nextId
    else join(nextId, maxSize, connectionSize, previousLine, output + nextId)
}

fun MutableMap<Long, MutableSet<Long>>.add(key:Long, s:Set<Long>) =
    if (containsKey(key)) getValue(key).addAll(s) else this[key] = s.toMutableSet()

fun MutableMap<Long, MutableSet<Long>>.removeConnection(id1:Long, id2:Long) {
    get(id1)?.remove(id2)
    get(id2)?.remove(id1)
}

fun MutableMap<Long, MutableSet<Long>>.corner() = toList().first{it.second.size == 2}.first
fun MutableMap<Long, MutableSet<Long>>.copySizes() = toList().associate { Pair(it.first, it.second.size) }
