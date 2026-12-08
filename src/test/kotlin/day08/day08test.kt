package day08

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day08:WordSpec ({
    "part one" should {
        "abcde step 1 should be abcdea" {
            "abcde".extend(1) shouldBe "abcdea"
        }
        "abcdea step 2 should be abcdeacb" {
            "abcdea".extend(2) shouldBe "abcdeacb"
        }
        "abcde for the start = 60, length = 8" {
            "abcde".keepExtending(1,60,8) shouldBe
                    "abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccdceacbedeacc"
        }
        "sample data for start = 60 length = 8 has answer of dceacbed" {
            val start = 60
            val length = 8
            "abcde".keepExtending(1,60,8).substring((start - 1)..(start + length -2)) shouldBe "dceacbed"
        }
        "with puzzle input the answer is" {
            partOne("ndsmjrhf",1489,16) shouldBe ""
        }
        "say hello" {
            sayHello() shouldBe "Hello"
        }
    }
    "part two" should {
        "say hello" {
            sayHello() shouldBe "Hello"
        }
    }
})