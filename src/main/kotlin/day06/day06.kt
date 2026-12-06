package day06

import kotlin.math.sqrt

fun sayHello() = "Hello"

fun String.getRelatedIds(connections:MutableMap<Long, MutableSet<Long>>) {
    val id1 = split("-")[0].toLong()
    val others = split("-")[1].split(",").map(String::toLong)
    connections.add(id1, others.toSet())
    others.forEach {connections.add(it, setOf(id1))}
}

val Set<Long>.sideLength get() = sqrt(size.toDouble()).toInt()
val Set<Long>.distanceToCentre get() = sideLength / 2

fun otherCorners(id:Long, connections:MutableMap<Long, MutableSet<Long>>, sideLength:Int = 0, visited: List<Long> = listOf()): List<List<Long>> {
    if (visited.size > sideLength) return listOf()
    if (connections[id]?.size == 2 && visited.size > 1) return listOf(visited)
    return connections.getValue(id).filter{connections.getValue(it).size < 4 && it !in visited}.flatMap { otherCorners(it, connections, sideLength, visited + it) }
}

fun MutableMap<Long, MutableSet<Long>>.add(key:Long, s:Set<Long>) =
    if (containsKey(key)) getValue(key).addAll(s) else this[key] = s.toMutableSet()