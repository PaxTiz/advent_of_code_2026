package days

object Day2 : Day {

    override fun part1(input: String): Number {
        val indexes = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)

        val program = input.toList()
        val waypoints = "roygbv".repeat(input.length)

        var displacement = 0
        var currentInputIndex = 1
        var current = 'r'

        for (next in program) {
            val index = waypoints.indexOf(next, currentInputIndex)
            val currentIndex = indexes[current]!!

            current = next
            currentInputIndex = index + 1

            val nextDisplacement = (index - currentIndex) % 6
            displacement += if (nextDisplacement == 0) 6 else nextDisplacement
        }

        return displacement
    }

    override fun part2(input: String): Number {
        return 0
    }

}