package days

enum class Kind {
    Tree,
    Ground;

    companion object {
        fun from(char: Char) = when (char) {
            '#' -> Tree
            else -> Ground
        }
    }

}

object Day3 : Day {

    override fun part1(input: String): Number {
        var squares = 0

        val map = input.lines().map { it.toList().map(Kind::from) }

        val positions = mutableListOf<Pair<Int, Int>>()
        for (y in 0 until map.size) {
            for (x in 0 until map[y].size) {
                if (map[y][x] == Kind.Tree) {
                    positions.add(Pair(y, x))
                }
            }
        }

        for (position in positions) {
            squares += findSquares(positions, position)
        }

        return squares
    }

    override fun part2(input: String): Number {
        return 0
    }

    private fun findSquares(pairs: List<Pair<Int, Int>>, topLeft: Pair<Int, Int>): Int {
        var valids = 0

        val topRights = pairs.filter { it.first == topLeft.first && it.second > topLeft.second }

        for (topRight in topRights) {
            val distance = topRight.second - topLeft.second

            val bottomLeft = Pair(topLeft.first + distance, topLeft.second)
            val bottomRight = Pair(topLeft.first + distance, topLeft.second + distance)

            if (pairs.containsAll(listOf(bottomLeft, bottomRight))) {
                valids += 1
            }
        }

        return valids
    }

}