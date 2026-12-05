package day05

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day05:WordSpec ({
    "part one" should {
        "say hello" {
            sayHello() shouldBe "Hello"
        }
        "permutations of [0,1] with size 2 are [],[0],[1],[0,0],[1,0],[1,1]"{
            permutations(listOf(0,1),2) shouldBe listOf(
                listOf(),
                listOf(0),
                listOf(1),
                listOf(0,0),
                listOf(0,1),
                listOf(1,0),
                listOf(1,1)
                )
        }
        "appending 3 to 0 gives 3, appending 3 to 3 gives 33" {
            append(0L,3L) shouldBe 3L
            append(3L,3L) shouldBe 33L
        }
        "multiply 123 by 11 gives 1353" {
            multiply(123L, 11L) shouldBe 1353
        }
        "divide 118 by 7 gives 16, divide 16 by 7 gives 2" {
            divide(118L, 7L) shouldBe 16L
            divide(16L, 7L) shouldBe 2L
        }
        "replace 101 with 1->8 gives 808" {
            replace(101L, 1L, 8L) shouldBe 808L
        }
        "oct 123 gives 173" {
            oct(123L) shouldBe 173L
        }
        "bksp 26 gives 2, bksp 2 gives 0" {
            bksp(26) shouldBe 2
            bksp(2) shouldBe 0
        }
        "divisor of [/123] is 123" {
            "[/123]".getOperand("/") shouldBe 123L
        }
        "multiplier of [*123] is 123" {
            "[*123]".getOperand("*") shouldBe 123L
        }
        "pairs of [12->34] is (12,34)"{
            "[12->34]".getPair() shouldBe Pair(12L,34L)
        }
        "part one with sample data should be 4268" {
            part1(sampledata) shouldBe 4268L
        }
        "part one with puzzle input should be 18997" {
            part1(puzzleinput) shouldBe 18997L
        }
    }
    "part two" should {
        "sum of all numbers using sampledata is 35332647 " {
            val foundNumbers = mutableSetOf<Long>()
            val functions = sampledata.convertToFunctions()
            findMoreNumbers(0L, functions, foundNumbers)
            foundNumbers.sum() shouldBe 35332647L
        }
        "sum of all numbers using puzzleinput is 41593922L " {
            part2(puzzleinput) shouldBe 41593922L
        }
    }
})