package day04

fun partOne(data:List<String>):Int {
    return data.sumOf { it.smallestRepeatingGroup().length }
}

fun String.smallestRepeatingGroup(): String {
    indices.forEach {
        val repeat = substring(0..it).repeatsIn(this)
        if (repeat != "") return repeat
    }
    return ""
}

fun String.repeatsIn(s:String):String {
    val chunks = s.chunked(length)
    return allMatch(chunks)
}

fun String.allMatch(chunks:List<String>):String {
    if (chunks.isEmpty()) return this
    val match =  this.comparedWith(chunks.first())
    if (match == "") return "" else return match.allMatch(chunks.drop(1))
}

fun String.comparedWith(other:String):String {
    val match = zip(other).map{if (it.first == '?' || it.first == it.second) it.second else if(it.second == '?') it.first else "X"}
    if (match.contains("X")) return "" else return if (match.size == length) match.joinToString("") else this
}

fun partTwo(data:List<String>):Int {
    return data.reduce(String::plus).smallestRepeatingGroup().length
}