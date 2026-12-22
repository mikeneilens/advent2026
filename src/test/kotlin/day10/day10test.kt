package day10

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe
import util.Point2D

class day10:WordSpec ({
    "part one" should {
        "route for first robot in first part of sample data is DDDDRRRR" {
            val map = sampledata[0]
            val start = Point2D(1,1)
            map.route(start, setOf(start)).map{it.name}.joinToString("") shouldBe "DDDDRRRR"
        }
        "route for 2nd robot in first part of sample data is RRRRDDDD" {
            val map = sampledata[0]
            val start = Point2D(7,1)
            map.route(start, setOf(start)).map{it.name}.joinToString("") shouldBe "RRRRDDDD"
        }
        "route for 3rd robot in first part of sample data is DDDDRRUURRDD" {
            val map = sampledata[0]
            val start = Point2D(13,1)
            map.route(start, setOf(start)).map{it.name}.joinToString("") shouldBe "DDDDRRUURRDD"
        }
        "position of robots in first part of sample is " {
            sampledata[0].robots() shouldBe listOf(Point2D(x=1, y=1), Point2D(x=7, y=1), Point2D(x=13, y=1))
        }
        "part one with sample data is 48384" {
            partOne(sampledata) shouldBe 48384L
        }
        "part one with puzzle input is 48384" {
            partOne(puzzleinput) shouldBe 48384L
        }
    }
    "part two" should {
        "say hello" {
            sayHello() shouldBe "Hello"
        }
    }
})