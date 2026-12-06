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
        "find other corners reachable from corner 7L in the sample data" {
            val map = mutableMapOf<Long, MutableSet<Long>>()
            sampledata.forEach{string -> string.getRelatedIds(map)}
            otherCorners(7L,map.toMutableMap(), map.keys.sideLength, visited = listOf(7L) ) shouldBe listOf(
                listOf(7L, 8L, 3L), listOf(7L, 5L, 2L)
            )
            val map2 = mutableMapOf<Long, MutableSet<Long>>()
            puzzleinput.forEach{string -> string.getRelatedIds(map2)}
            val cornerId = map2.toList().first{it.second.size == 2}.first
            otherCorners(cornerId,map2.toMutableMap(), map2.keys.sideLength, visited = listOf(cornerId) ) shouldBe listOf(

            )
        }
    }
    "part two" should {
        "say hello" {
            sayHello() shouldBe "Hello"
        }
    }
})