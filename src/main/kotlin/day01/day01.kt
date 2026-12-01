package day01

fun List<String>.rankedByQuantity() = groupBy { it }.values
    .sortedByDescending(List<String>::size)
    .map{it.first().toLong()}

fun List<Long>.productOfFirstThree() = take(3).fold(1,Long::times)

fun partOne(data:List<String>) = data.rankedByQuantity().productOfFirstThree()

fun List<Long>.productOfLastThree() = takeLast(3).fold(1,Long::times)

fun partTwo(data:List<String>) = data.rankedByQuantity().productOfLastThree()
