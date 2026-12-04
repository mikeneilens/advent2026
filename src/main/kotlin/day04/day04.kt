package day04

fun partOne(data:List<String>):Int = data.sumOf { it.smallestRepeatingGroup().length }

fun String.smallestRepeatingGroup(): String {
    indices.forEach {
        val repeat = substring(0..it).repeatsIn(this)
        if (repeat != "") return repeat
    }
    return ""
}

fun String.repeatsIn(fullString:String):String = allMatch(fullString.chunked(length))

//returns either an empty string or the string that repeats in each chunk
fun String.allMatch(chunks:List<String>):String =
    if (this.isEmpty()|| chunks.isEmpty()) this
    else comparedWith(chunks.first()).allMatch(chunks.drop(1))

//if abc is compared with abc, returns abc.
//if ab? is compared with abc, returns abc.
//if abc is compared with ab?, returns abc.
//if abc is compared with abd, returns empty string.
fun String.comparedWith(other:String):String {
    val match = zip(other).map{if (it.first == '?' || it.first == it.second) it.second else if(it.second == '?') it.first else "X"}
    return if (match.contains("X")) "" else if (match.size == length) match.joinToString("") else this
}

fun partTwo(data:List<String>):Int = data.reduce(String::plus).smallestRepeatingGroup().length
