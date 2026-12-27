import days.Day1
import days.Day2
import days.Day3
import java.io.File

enum class Mode { Test, Input }

const val CURRENT_DAY = 3
val MODE = Mode.Test

fun main() {
    val days = mapOf(
        1 to Day1,
        2 to Day2,
        3 to Day3,
    )

    val input = File("./input/$CURRENT_DAY/${MODE.toString().lowercase()}.txt").readText()

    val today = days[CURRENT_DAY]!!
    println("Part 1 : ${today.part1(input)}")
    println("==========")
    println("Part 2 : ${today.part2(input)}")
}
