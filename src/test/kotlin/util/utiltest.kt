package util

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class Util:StringSpec({
    "adding Point2D(2,3) to Point2D(3,4) gives Point2D(5,7)" {
        Point2D(2, 3) + Point2D(3, 4) shouldBe Point2D(5, 7)
    }
    "subtracting Point2D(2,3) from Point2D(3,4) gives Point2D(1,1,1)" {
        Point2D(3, 4) - Point2D(2, 3) shouldBe Point2D(1, 1)
    }
    "Point2D(2,3) times 3 gives Point2D(6,9)" {
        Point2D(2, 3) * 3 shouldBe Point2D(6, 9)
    }
    "Point2D offsets are 8 points" {
        Point2D.offsets shouldBe listOf(
            Point2D(x = -1, y = -1), Point2D(x = -1, y = 0), Point2D(x = -1, y = 1),
            Point2D(x = 0, y = -1), Point2D(x = 0, y = 1),
            Point2D(x = 1, y = -1), Point2D(x = 1, y = 0), Point2D(x = 1, y = 1)
        )
    }
    "Point2D straight offsets are 4 points" {
        Point2D.straightOffsets shouldBe listOf(
            Point2D(x = -1, y = 0),
            Point2D(x = 0, y = -1), Point2D(x = 0, y = 1),
            Point2D(x = 1, y = 0)
        )
    }
    "There are 8 points adjacent to Point(3,4)" {
        Point2D(3, 4).adjacentPoints shouldBe listOf(
            Point2D(x=2, y=3), Point2D(x=2, y=4), Point2D(x=2, y=5),
            Point2D(x=3, y=3), Point2D(x=3, y=5),
            Point2D(x=4, y=3), Point2D(x=4, y=4), Point2D(x=4, y=5)
        )
    }

    "adding Point3D(2,3,4) to Point3D(3,4,5) gives Point3D(5,7,9)" {
        Point3D(2,3,4) + Point3D(3,4,5) shouldBe Point3D(5,7,9)
    }
    "subtracting Point3D(2,3,4) from Point3D(3,4,5) gives Point3D(1,1,1)" {
         Point3D(3,4,5) - Point3D(2,3,4) shouldBe Point3D(1,1,1)
    }

    "memoize a single param function" {
        var a = 0
        val f = {_:Int -> ++a}
        repeat(2){f(0)}
        a shouldBe 2
        val mem = mutableMapOf<Int, Int>()
        val g = memoize(f, mem)
        repeat(5){g(0)}
        a shouldBe 3
    }
})