package day07

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day07:WordSpec ({
    "part one" should {
        "resolve D is between E and B gives not resolved" {
            "D is between E and B".between() shouldBe Resolved.Not
        }
        "resolve D is between E and 12,34 gives not resolved" {
            "D is between E and 12,34".between() shouldBe Resolved.Not
        }
        "resolve D is between 45,67 and 12,34 gives Done(D,28,50)" {
            "D is between 45,67 and 12,34".between() shouldBe Resolved.Done("D","28,50")
        }
        "resolve A is at 10606,13707 gives Done(A, 10606, 13707)" {
            "A is at 10606,13707".isAt() shouldBe Resolved.Done("A","10606,13707")
        }
        "resolve A is at B gives Not(A is at B)" {
            "A is at B".isAt() shouldBe Resolved.Not
        }
        "resolve B is +17,-161 from A gives Not(B is +17,-161 from AB)" {
            "B is +17,-161 from A".isFrom() shouldBe Resolved.Not
        }
        "resolve B is +17,-161 from 1,2 gives Done(B, 18,-159)" {
            "B is +17,-161 from 1,2".isFrom() shouldBe Resolved.Done("B", "18,-159")
        }
        "resolve sample data" {
            sampledata.map(String::addHash).resolve("#SHOVEL#") shouldBe listOf("10185,13797")
        }
        "resolve puzzle input" {
            puzzleinput.map(String::addHash).resolve("#SHOVEL#") shouldBe listOf("15589,12211")
        }
    }
    "part two" should {
        "say hello" {
            puzzleinput.map(String::addHash).resolve("#X#") shouldBe listOf("10185,13797")

        }
    }
})