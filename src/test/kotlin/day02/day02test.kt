package day02

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class day02:WordSpec ({
    "part one" should {
        "calculate distance between colours" {
            colours.distance() shouldBe listOf(
                Pair(Pair('r', 'o'), 1),
                Pair(Pair('r', 'y'), 2),
                Pair(Pair('r', 'g'), 3),
                Pair(Pair('r', 'b'), 4),
                Pair(Pair('r', 'v'), 5),
                Pair(Pair('r', 'r'), 6)
            )
        }
        "calculate distance between all colours" {
            val distances = distanceBetweenChars(colours)
            println(distances)
            distances.size shouldBe 36
            distances[Pair('r','b')] shouldBe 4
            distances[Pair('b','r')] shouldBe 2
            distances[Pair('y','y')] shouldBe 6
            distances[Pair('r','r')] shouldBe 6
        }
        "calculate distance travelled" {
            val distances = distanceBetweenChars(colours)
            "rroygbv".distanceTravelled(distances) shouldBe 11
            "rvbgyor".distanceTravelled(distances) shouldBe 30
            "rvvvvvv".distanceTravelled(distances) shouldBe 35
        }
        "part one is 3577" {
            partOne(puzzleinput) shouldBe 3577
        }
    }
    "part two" should {
        "part one is 5947" {
            partTwo(puzzleinput) shouldBe 5947
        }
    }
})