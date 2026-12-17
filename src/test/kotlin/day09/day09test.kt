package day09

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe
import util.Point2D

class day09:WordSpec ({
    "part one" should {
        "with sample data get candidates for (0,0) , (2,0)" {
            val grid = sampledata.toMap().addBoundary()
            grid.findNewChars(Point2D(0,0)) shouldBe listOf('F')
            grid.findNewChars(Point2D(2,0)) shouldBe listOf('7')
            grid.findNewChars(Point2D(5,0)) shouldBe listOf('7')
            grid.findNewChars(Point2D(5,5)) shouldBe listOf('J')
            grid.findNewChars(Point2D(0,5)) shouldBe listOf('L')

        }
        "update map once" {
            val grid = sampledata.toMap().addBoundary()
            grid.updateMap().toList() shouldBe listOf(
                "########",
                "#F.7#F7#",
                "#L.....#",
                "#F..JF.#",
                "#L..7..#",
                "#F.....#",
                "#L.J#LJ#",
                "########"
            )
        }
        "update map until done" {
            val grid = sampledata.toMap().addBoundary()
            grid.updateUntilDone().toList() shouldBe listOf(
                "########",
                "#F-7#F7#",
                "#L.....#",
                "#F..JF.#",
                "#L..7..#",
                "#F.....#",
                "#L-J#LJ#",
                "########"
            )
        }
        "sampledata2 print times is 1853455" {
            partOne(sampledata2) shouldBe 1853455
        }
        "puzzleinput print times is 7906983895L" {
            partOne(puzzleinput) shouldBe 7906983895L
        }
    }
    "part two" should {
        "sampledata print times is" {
            partTwo(sampledata) shouldBe 662985
        }
        "sampledata2 print times is" {
            partTwo(sampledata2) shouldBe 2663193L
        }
        "puzzleinput print times is" {
            partTwo(puzzleinput) shouldBe 2663193L
        }

    }
})

fun Map<Point2D, Char>.toList() = ((keys.minOf{it.y})..(keys.maxOf{it.y})).map{y-> ((keys.minOf{it.x})..(keys.maxOf{it.x})).map{x -> this[Point2D(x,y)]}.joinToString("") }