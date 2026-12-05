// Parsing was easier to do manually lol
val buttons: List<(Int)->Int> = listOf(
    {it / 3},
    {it * 9},
    {it.toString().replace('1', '9').toInt()},
    {it * 6},
    {it / 10},
    {it.toString(8).toInt()},
    {it * 10 + 3},
    {it * 10 + 6},
    {it.toString().replace('0', '9').toInt()},
)

fun main() {
    fun part1(): Int {
        var numbers = HashSet<Int>(setOf(0))
        for (i in 0..<3) {
            val newNumbers = HashSet<Int>()
            numbers.forEach {
                for (button in buttons) {
                    newNumbers.add(button(it))
                }
            }
            numbers = newNumbers
        }
        return numbers.sum()
    }

    fun part2(): Int {
        var numbers = HashSet<Int>(setOf(0))
        for (i in 0..<1000) {
            val newNumbers = HashSet<Int>()
            numbers.forEach {
                for (button in buttons) {
                    val number = button(it)
                    if (number < 10000) {
                        newNumbers.add(number)
                    } else {
                        newNumbers.add(it)
                    }
                }
            }
            numbers = newNumbers
        }
        return numbers.sum()
    }

    println(part1())
    println(part2())
}