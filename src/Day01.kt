fun main() {
    fun part1(): Int {
        val lines = readInput()
        val numbers = lines.map { it.toInt() }
        val counts: MutableMap<Int, Int> = HashMap()
        for (i in numbers) {
            counts[i] = counts[i]?.plus(1) ?: 1
        }
        val pairs = counts.entries.toList().sortedBy { it.value }
        return pairs[pairs.size - 1].key * pairs[pairs.size - 2].key * pairs[pairs.size - 3].key
    }

    fun part2(): Int {
        val lines = readInput()
        val numbers = lines.map { it.toInt() }
        val counts: MutableMap<Int, Int> = HashMap()
        for (i in numbers) {
            counts[i] = counts[i]?.plus(1) ?: 1
        }
        val pairs = counts.entries.toList().sortedBy { it.value }
        return pairs[0].key * pairs[1].key * pairs[2].key
    }

    println(part1())
    println(part2())
}