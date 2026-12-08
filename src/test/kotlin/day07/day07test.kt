package day07

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day07:WordSpec ({
    "part one" should {
        "for sample data A resolves to 10606,13707" {
            sampledata.find("A") shouldBe "10606,13707"
        }
        "for sample data B resolves to 10623,13546" {
            sampledata.find("B") shouldBe "10623,13546"
        }
        "for sample data D resolves to 10501,13717" {
            sampledata.find("D") shouldBe "10501,13717"
        }
        "for sample data SHOVEL resolves to 10185,13797" {
            sampledata.find("SHOVEL") shouldBe "10185,13797"
        }
        "for puzzle input SHOVEL resolves to 15589,12211" {
            puzzleinput.map(String::addHash).find("#SHOVEL#") shouldBe "15589,12211"
        }
    }
    "part two" should {
        "convert between to two other versions" {
            "A is B from C".toMinus() shouldBe listOf("A is B from C","B is A minus C", "C is A minus B")
        }
        "convert between to two other versions" {
            "A is between B and C".toTwiceMinus() shouldBe listOf(
                "A is between B and C","B is twiceminus A C", "C is twiceminus A B")
        }

        "resolve puzzle input" {
            puzzleinput.map(String::addHash)
                .addExtraFunctions()
                .find("#X#") shouldBe listOf("15589,12211")
        }
    }
})