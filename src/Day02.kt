fun main() {
    fun part1(): Int {
        val program = readInput()[0]
        val waypoints = "roygbv"
        var cur_index = 0
        for (i in program) {
            var ptr = cur_index % 6
            if (waypoints.indexOf(i) <= ptr) {
                cur_index += (6 - ptr)
                ptr = cur_index % 6
            }
            cur_index += waypoints.indexOf(i) - ptr
        }
        return cur_index
    }

    fun part2(): Int {
        val program = readInput()[0]
        val waypoints = "roygbv"
        val sortedProgram = program.toCharArray().sortedBy { "rvbgyo".indexOf(it) }.joinToString("")
        var cur_index = 0
        for (i in sortedProgram) {
            var ptr = cur_index % 6
            if (waypoints.indexOf(i) <= ptr) {
                cur_index += (6 - ptr)
                ptr = cur_index % 6
            }
            cur_index += waypoints.indexOf(i) - ptr
        }
        return cur_index
    }

    println(part1())
    println(part2())
}