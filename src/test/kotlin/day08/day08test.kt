package day08

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe
import kotlin.math.pow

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
    }
    "part two" should {
        "say hello" {
            val start = 100000000000000L + 1489L
            val length = 16
            val output = "ndsmjrhf".keepExtending(1,10000,16)
            val repeater:String =  output.windowed(110,1).groupBy { it }.map{ Pair(it.key, it.value.size)}.sortedByDescending { it.second }[0].first
            val p1 = output.indexOf(repeater)
            val p2 = output.indexOf(repeater, p1 + 1)
            val p3 = output.indexOf(repeater, p2 + 1)
            val p4 = output.indexOf(repeater, p3 + 2)
            val p5 = output.indexOf(repeater, p4 + 2)
            val p6 = output.indexOf(repeater, p5 + 2)
            val p7 = output.indexOf(repeater, p6 + 2)
            println(" $p1 $p3:${p3 - p2} $p4:${p4 -p3} $p5:${p5 - p4} $p6:${p6 - p5} $p7:${p7 - p6}")
        //n = no of repeats, p = position of repeat.  p = (n - 1) * ((n - 1) + 1)/2 + 127 * n,
        //So if a starting position is known then should be able to calculate precise position to start looking for the password.
        //According to AI n = -253 + sqrt(64009 + 8*p)/  2
            fun calc(start:Long) = -253 + (64009 + 8 * start).toDouble().pow(0.5) /2
            println(calc(127).toLong())
        }
    }
})