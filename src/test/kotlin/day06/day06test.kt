package day06

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day06:WordSpec ({
    "part one" should {
        "add connections in sample data to a map" {
            val map = mutableMapOf<Long, MutableSet<Long>>()
            sampledata.forEach{string -> string.getRelatedIds(map)}
            map.toList() shouldBe listOf(
                Pair(7L, mutableSetOf(8L, 5L)),
                Pair(8L, setOf(7L, 6L, 3L)),
                Pair(6L, setOf(9L, 8L, 1L, 5L)),
                Pair(9L, setOf(6L, 2L, 4L)),
                Pair(1L, setOf(4L, 6L, 3L)),
                Pair(4L, setOf(1L, 9L)),
                Pair(5L, setOf(7L, 6L, 2L)),
                Pair(2L, setOf(5L, 9L)),
                Pair(3L, setOf(1L, 8L))
            )
        }
        "find first row" {
            val map = mutableMapOf<Long, MutableSet<Long>>()
            sampledata.forEach{string -> string.getRelatedIds(map)}
            val sizes = map.copySizes()
            val corner = map.toList().first{it.second.size == 2}.first
            map.join(corner, 3, sizes, listOf(), listOf(corner)) shouldBe listOf(
                7L, 8L, 3L
            )
        }
        "find 2nd row" {
            val map = mutableMapOf<Long, MutableSet<Long>>()
            sampledata.forEach{string -> string.getRelatedIds(map)}
            val sizes = map.copySizes()
            val corner = map.corner()
            val previousLine = map.join(corner, 3, sizes, listOf(), listOf(corner))
            val nextId = map.getValue(corner).first()
            map.remove(corner, nextId)
            map.join(nextId, sizes.getValue(nextId) + 1, sizes, previousLine, listOf(nextId)) shouldBe listOf(
                5L, 6L, 1
            )
        }
        "find last row" {
            val map = mutableMapOf<Long, MutableSet<Long>>()
            sampledata.forEach{string -> string.getRelatedIds(map)}
            val sizes = map.copySizes()
            val corner = map.corner()
            val previousLine = map.join(corner, 3, sizes, listOf(), listOf(corner))
            val nextId = map.getValue(corner).first()
            map.remove(corner, nextId)
            val middleLine = map.join(nextId, sizes.getValue(nextId) + 1, sizes, previousLine, listOf(nextId))
            val lastId = map.getValue(nextId).first()
            map.remove(nextId, lastId)
            map.join(lastId, sizes.getValue(lastId) + 1, sizes, middleLine, listOf(lastId)) shouldBe listOf(
                2L, 9L, 4L
            )
        }
        "get all lines" {
            val map = mutableMapOf<Long, MutableSet<Long>>()
            sampledata.forEach{string -> string.getRelatedIds(map)}
            val sizes = map.copySizes()
            val corner = map.corner()
            val firsstLine = map.join(corner, 3, sizes, listOf(), listOf(corner))
            map.getLines(sizes, listOf(firsstLine)) shouldBe listOf(
                listOf(7L, 8L, 3L), listOf(5L, 6L, 1L), listOf(2L, 9L, 4L)
            )
        }
        "part one with sample data is 6" {
            partOne(sampledata) shouldBe 6
        }
        "part one with puzzle input is 1315" {
            partOne(puzzleinput) shouldBe 1315
        }
    }
    "part two" should {
        "say hello" {
            sayHello() shouldBe "Hello"
        }
    }
})