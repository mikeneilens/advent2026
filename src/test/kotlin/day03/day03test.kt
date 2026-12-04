package day03

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe
import util.Point2D

class day03:WordSpec ({
    "part one" should {
        "say hello" {
            sayHello() shouldBe "Hello"
        }
        "potential squares for position (0,0)" {
            potentialSquares(Point2D(0,0), 3,3) shouldBe listOf(
                listOf(Point2D(x=0, y=0), Point2D(x=1, y=0), Point2D(x=1, y=1), Point2D(x=0, y=1)),
                listOf(Point2D(x=0, y=0), Point2D(x=2, y=0), Point2D(x=2, y=2), Point2D(x=0, y=2)),
                listOf(Point2D(x=0, y=0), Point2D(x=3, y=0), Point2D(x=3, y=3), Point2D(x=0, y=3))
            )
        }
        "part one should be 357" {
            partOne(puzzleinput) shouldBe 357
        }

    }
    "part two" should {
        "say hello" {
            sayHello() shouldBe "Hello"
        }
        "potential offset for width of 4" {
            potentialOffSets(4) shouldBe listOf(
                listOf(Point2D(x=0, y=0), Point2D(x=4, y=0), Point2D(x=4, y=4), Point2D(x=0, y=4)),
                listOf(Point2D(x=0, y=0), Point2D(x=3, y=1), Point2D(x=2, y=4), Point2D(x=-1, y=3)),
                listOf(Point2D(x=0, y=0), Point2D(x=2, y=2), Point2D(x=0, y=4), Point2D(x=-2, y=2)),
                listOf(Point2D(x=0, y=0), Point2D(x=1, y=3), Point2D(x=-2, y=4), Point2D(x=-3, y=1))
            )
        }
        "potential squares for position (0,0)" {
            potentialSquares2(Point2D(0,0), 3,3) shouldBe listOf(
                listOf(Point2D(x=0, y=0), Point2D(x=1, y=0), Point2D(x=1, y=1), Point2D(x=0, y=1)),
                listOf(Point2D(x=0, y=0), Point2D(x=2, y=0), Point2D(x=2, y=2), Point2D(x=0, y=2)),
                listOf(Point2D(x=0, y=0), Point2D(x=3, y=0), Point2D(x=3, y=3), Point2D(x=0, y=3))
            )
        }
        "potential squares for position (3,0)" {
            potentialSquares2(Point2D(3,0), 6,6) shouldBe listOf(
                listOf(Point2D(x=3, y=0), Point2D(x=4, y=0), Point2D(x=4, y=1), Point2D(x=3, y=1)),
                listOf(Point2D(x=3, y=0), Point2D(x=5, y=0), Point2D(x=5, y=2), Point2D(x=3, y=2)),
                listOf(Point2D(x=3, y=0), Point2D(x=4, y=1), Point2D(x=3, y=2), Point2D(x=2, y=1)),

                listOf(Point2D(x=3, y=0), Point2D(x=6, y=0), Point2D(x=6, y=3), Point2D(x=3, y=3)),
                listOf(Point2D(x=3, y=0), Point2D(x=5, y=1), Point2D(x=4, y=3), Point2D(x=2, y=2)),
                listOf(Point2D(x=3, y=0), Point2D(x=4, y=2), Point2D(x=2, y=3), Point2D(x=1, y=1))
            )
        }
        "part two with sampledata2" {
            partTwo(sampledata2) shouldBe 1234
        }

    }
})