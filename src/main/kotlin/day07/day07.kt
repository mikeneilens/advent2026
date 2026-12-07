package day07

import util.Point2D.Companion.toPoint

fun List<String>.resolve(target:String):List<String> {
    forEachIndexed { ndx, s ->
        val resolution = s.resolution()
        if (resolution is Resolved.Done) {
            if (resolution.symbol == target) return listOf(resolution.p)
            return mapIndexedNotNull { ndx2, other ->
                if (ndx == ndx2) null
                else other.replace(resolution.symbol, resolution.p)
            }.resolve(target)
        }
    }
    return this
}

fun String.resolution(): Resolved {
    if (between() is Resolved.Done) return between()
    if (isFrom() is Resolved.Done) return isFrom()
    return if (isAt() is Resolved.Done) isAt()
    else Resolved.Not
}

sealed class Resolved {
    object Not: Resolved()
    data class Done(val symbol: String, val p: String): Resolved()
}

fun String.between():Resolved {
    if (contains("between ")) {
        split("between ")[1].split(" and ").let{ (position1, position2) ->
            return if (position1.isAPosition() && position2.isAPosition())
                Resolved.Done(split(" ")[0], position1.toPoint().average(position2.toPoint()).text)
            else Resolved.Not }
    } else return Resolved.Not
}

fun String.isFrom():Resolved {
    if (contains("from ")) {
        return listOf(split(" ")[2], split(" ")[4]).let { (position1, position2)->
            if (position1.isAPosition() && position2.isAPosition())
                Resolved.Done(split(" ")[0], (position1.toPoint() + position2.toPoint()).text)
            else Resolved.Not }
    } else return Resolved.Not
}

fun String.isAt():Resolved {
    if (contains("at ")) {
        return split("at ")[1].let{ position ->
        if (position.isAPosition()) Resolved.Done(split(" ")[0], position)
        else Resolved.Not}
    } else return Resolved.Not
}

fun String.isAPosition() =
    split(",").size == 2 && split(",")[0].toIntOrNull() != null && split(",")[1].toIntOrNull() != null

fun String.addHash() = split(" ").joinToString(" ") { if (it[0] in 'A'..'Z') "#$it#" else it }