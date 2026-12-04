package day04

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day04:WordSpec ({
    "part one" should {
        "abc compared with abc is abc" {
            "abc".comparedWith("abc") shouldBe "abc"
        }
        "abc compared with abc is abd" {
            "abc".comparedWith("abd") shouldBe ""
        }
        "abc compared with ab? is abc" {
            "abc".comparedWith("ab?") shouldBe "abc"
        }
        "smallest repeating string in rgbrgbrgbr is rgb" {
            "rgbrgbrgbr".smallestRepeatingGroup() shouldBe "rgb"
        }
        "smallest repeating string in ?rv is ?rv" {
            "?rv".smallestRepeatingGroup() shouldBe "?r"
        }
        "smallest repeating string in o??v???y is o??v?" {
            "o??v???y".smallestRepeatingGroup() shouldBe "o??v?"
        }
        "smallest repeating string in ??bg?v?? is ?rv" {
            "??bg?v?".smallestRepeatingGroup() shouldBe "??bg"
        }
        "smallest repeating string in ??b????? is b" {
            "??b?????".smallestRepeatingGroup() shouldBe "b"
        }
        "part one with sample data is 16" {
            partOne(sampledata) shouldBe 16
        }
        "part one with puzzle input is 8119" {
            partOne(puzzleinput) shouldBe 8119
        }
    }
    "part two" should {
        "part two with puzzle input is 1610" {
            partTwo(puzzleinput) shouldBe 1610
        }
    }
})