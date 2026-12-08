package day07

import util.Point2D.Companion.toPoint
import kotlin.text.split

fun List<String>.find(symbol:String):String {

    val lines = filter{it.startsWith(symbol)}

    val result =  lines.mapNotNull { line ->
        if (line.contains("is at")) line.split(" ")[3].let{
        p1 -> findAt(p1).let{v -> if (v!="") v else null}
        } else
        if (line.contains("from ")) {
            val (p1, p2) = Pair(line.split(" ")[2], line.split(" ")[4])
            p1.let{ findFrom(p1, p2).let{v -> if (v!="") v else null}  }
        } else
        if (line.contains("between ")) {
            val (p1, p2) = Pair(line.split(" ")[3], line.split(" ")[5])
            p1.let{ findBetween(p1, p2).let{v -> if (v!="") v else null} }
        } else
        if (line.contains("twiceminus ")) {
            val (p1, p2) = Pair(line.split(" ")[3], line.split(" ")[4])
            p1.let{ findTwiceMinus(p1, p2).let{v -> if (v!="") v else null} }
        } else null
    }.maxOrNull()

    if (result == null){
        println(filter{it.startsWith(symbol)})
        return ""
    } else return result
}

fun List<String>.findAt(p1: String): String = (if (p1.isAPosition()) p1 else find(p1))

fun List<String>.findFrom(p1: String, p2: String): String =
    ((if (p1.isAPosition()) p1 else find(p1)).toPoint() + (if (p2.isAPosition()) p2 else find(p2)).toPoint()).text

fun List<String>.findBetween(p1: String, p2: String): String = (if (p1.isAPosition()) p1 else find(p1)).toPoint()
    .average((if (p2.isAPosition()) p2 else find(p2)).toPoint()).text

fun List<String>.findTwiceMinus(p1: String, p2: String): String =
    ((if (p1.isAPosition()) p1 else find(p1)).toPoint() * 2 - (if (p2.isAPosition()) p2 else find(p2)).toPoint()).text
fun String.isAPosition() =
    split(",").size == 2 && split(",")[0].toIntOrNull() != null && split(",")[1].toIntOrNull() != null

fun List<String>.addExtraFunctions() = flatMap{
    if (it.contains("from ")) it.toMinus()
    else if (it.contains("between ")) it.toTwiceMinus()
    else listOf(it) }

fun String.toMinus() = listOf(
    this,
    split(" ").let{ "${it[2]} is ${it[0]} minus ${it[4]}"},
    split(" ").let{ "${it[4]} is ${it[0]} minus ${it[2]}"},
)
fun String.toTwiceMinus() = listOf(
    this,
    split(" ").let{ "${it[3]} is twiceminus ${it[0]} ${it[5]}"},
    split(" ").let{ "${it[5]} is twiceminus ${it[0]} ${it[3]}"},
)

fun String.addHash() = split(" ").joinToString(" ") { if (it[0] in 'A'..'Z') "#$it#" else it }