package day01

fun List<String>.rankedByQuantity(map:MutableMap<String, Int> = mutableMapOf()):List<Long> {
    map{ if (map.contains(it)) map[it] = map.getValue(it) + 1 else map[it] = 1 }
    return map.map{Pair(it.key, it.value)}.sortedByDescending { it.second }.map{it.first.toLong()}
}

fun List<Long>.productOfFirstThree() = take(3).fold(1,Long::times)

fun partOne(data:List<String>) = data.rankedByQuantity().productOfFirstThree()

fun List<Long>.productOfLastThree() = takeLast(3).fold(1,Long::times)

fun partTwo(data:List<String>) = data.rankedByQuantity().productOfLastThree()
