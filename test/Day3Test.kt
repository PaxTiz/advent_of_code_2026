import days.Day3
import kotlin.test.Test
import kotlin.test.assertEquals

class Day3Test {
    @Test
    fun part1() {
        val tests = mapOf(
            """
            #...#
            .....
            .....
            .....
            #...#
            """ to 1,

            """
            .#..#
            .....
            .....
            .#..#
            .....
            """ to 1,

            """
            .....
            .....
            .##..
            .##..
            .....
            """ to 1,

            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """ to 1,

            """
            #..#
            .##.
            .##.
            #..#
            """ to 2,

            """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """ to 2,

            """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """ to 2,

            """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """ to 2,

            """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """ to 5,

            """
            #####
            #####
            #####
            #####
            #####
            """ to 30,
        )

        for ((input, result) in tests) {
            assertEquals(Day3.part1(input.trimIndent()), result)
        }
    }

    @Test
    fun part_2_tests_1() {
        assertEquals(
            Day3.part2(
                """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()
            ), 1
        )

        assertEquals(
            Day3.part2(
                """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent()
            ), 1
        )

        assertEquals(
            Day3.part2(
                """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent()
            ), 1
        )

        assertEquals(
            Day3.part2(
                """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent()
            ), 1
        )
    }

    @Test
    fun part_2_tests_6() {
        assertEquals(
            Day3.part2(
                """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent()
            ), 6
        )

        assertEquals(
            Day3.part2(
                """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent()
            ), 6
        )
    }

    @Test
    fun part_2_tests_5() {
        assertEquals(
            Day3.part2(
                """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent()
            ), 5
        )
    }

    @Test
    fun part_2_tests_196() {
        assertEquals(
            Day3.part2(
                """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent()
            ), 196
        )
    }
}
