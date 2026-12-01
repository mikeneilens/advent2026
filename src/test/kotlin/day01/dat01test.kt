package day01

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day01:WordSpec ({
    "part one" should {
        "sample data ranked by quantity should have 76, 57 and 43 as most popular items" {
            sampledata.rankedByQuantity() shouldBe listOf(57L, 43L, 76L, 78L, 45L, 55L)
        }
        "product of top 3 items in the list is 186276" {
            val rankedData = sampledata.rankedByQuantity()
            rankedData.productOfFirstThree() shouldBe 186276L
        }
        "part one is 129518750" {
            partOne(puzzleinput) shouldBe 129518750L
        }
    }
    "part two" should {
        "product of last 3 items in the list is 193050" {
            val rankedData = sampledata.rankedByQuantity()
            rankedData.productOfLastThree() shouldBe 193050L
        }
        "part two is 1284756420" {
            partTwo(puzzleinput) shouldBe 284756420L
        }
    }
})