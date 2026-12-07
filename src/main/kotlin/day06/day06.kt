package day06

import kotlin.collections.getValue
import kotlin.math.sqrt

fun sayHello() = "Hello"

fun partOne(data:List<String>):Long {
    val map = mutableMapOf<Long, MutableSet<Long>>()
    data.forEach{string -> string.getRelatedIds(map)}
    val sizes = map.copySizes()
    val grid = map.getLines(sizes, listOf(), listOf())
    val x = sqrt(map.keys.size.toDouble()).toInt() / 2
    return grid[x][x]
}

fun String.getRelatedIds(connections:MutableMap<Long, MutableSet<Long>>) {
    val id1 = split("-")[0].toLong()
    val others = split("-")[1].split(",").map(String::toLong)
    connections.add(id1, others.toSet())
    others.forEach {connections.add(it, setOf(id1))}
}

val Set<Long>.sideLength get() = sqrt(size.toDouble()).toInt()

fun MutableMap<Long, MutableSet<Long>>.getLines(connectionSize:Map<Long, Int>, previousLine: List<Long>, output:List<List<Long>> ):List<List<Long>> {
    val previousId = if (output.isNotEmpty()) output.last().first() else null
    if (previousId != null && getValue(previousId).isEmpty()) return output
    val id = if ( previousId!= null)  getValue(previousId).first() else toList().first{it.second.size == 2}.first
    if(previousId != null) remove(id, previousId)
    val line =  join(id, connectionSize.getValue(id) + 1, connectionSize, previousLine, listOf(id))
    return getLines(connectionSize, line, output + listOf(line))
}

fun MutableMap<Long, MutableSet<Long>>.join(id:Long, maxSize:Int, connectionSize:Map<Long, Int>, previousLine:List<Long>,  output:List<Long>):List<Long> {
    val nextId = getValue(id).first { key -> getValue(key).size <= maxSize && (previousLine.isEmpty() || getValue(key).any{ it in previousLine} ) }
    if ((nextId) == null) return output
    remove(id, nextId)
    if (connectionSize.getValue(nextId) < connectionSize.getValue(id) ) return output + nextId
    else return join(nextId, maxSize, connectionSize, previousLine, output + nextId)
}

fun MutableMap<Long, MutableSet<Long>>.add(key:Long, s:Set<Long>) =
    if (containsKey(key)) getValue(key).addAll(s) else this[key] = s.toMutableSet()

fun MutableMap<Long, MutableSet<Long>>.remove(id1:Long, id2:Long) {
    get(id1)?.remove(id2)
    get(id2)?.remove(id1)
}

fun MutableMap<Long, MutableSet<Long>>.copySizes() = toList().associate { Pair(it.first, it.second.size) }
