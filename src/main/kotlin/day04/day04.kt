package day04

fun partOne(data:List<String>):Int = data.sumOf {string -> string.smallestRepeatingGroup().length }

fun String.smallestRepeatingGroup(): String {
    indices.forEach { position ->
        val repeatingGroup = substring(0..position).repeatsIn(this)
        if (repeatingGroup.isNotEmpty()) return repeatingGroup
    }
    return ""
}

fun String.repeatsIn(fullString:String):String = allMatch(fullString.chunked(length))

//returns either an empty string or the string that repeats in each chunk
fun String.allMatch(chunks:List<String>):String =
    if (this.isEmpty()|| chunks.isEmpty()) this
    else comparedWith(chunks.first()).allMatch(chunks.drop(1))

//if abc is compared with 'abc', returns abc.
//if ab? is compared with 'abc', returns abc.
//if abc is compared with 'ab?', returns abc.
//if abc is compared with 'abd', returns empty string.
//if abc is compared with 'a', returns abc.
fun String.comparedWith(other:String):String {
    val matches = zip(other).map{if (it.first == '?' || it.first == it.second) it.second else if(it.second == '?') it.first else "X"}
    return if (matches.contains("X")) "" else if (matches.size == length) matches.joinToString("") else this
}

fun partTwo(data:List<String>):Int = data.reduce(String::plus).smallestRepeatingGroup().length
