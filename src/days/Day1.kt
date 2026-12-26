package days

object Day1 : Day {

    override fun part1(input: String): Number {
        val counter = createMap(input)

        val ids = counter.entries.sortedByDescending { it.value }.map { it.key }.take(3)
        val result = ids.reduce(Int::times)

        return result
    }

    override fun part2(input: String): Number {
        val counter = createMap(input)

        val ids = counter.entries.sortedByDescending { it.value }.map { it.key }.takeLast(3)
        val result = ids.reduce(Int::times)

        return result
    }

    private fun createMap(input: String): Map<Int, Int> {
        val counter = mutableMapOf<Int, Int>()

        for (line in input.lines()) {
            val id = line.toInt()
            counter[id] = counter[id]?.plus(1) ?: 1
        }

        return counter
    }

}