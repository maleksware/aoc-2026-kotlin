import kotlin.math.abs

fun main() {
    fun part1(): Int {
        val program: List<String> = readInput()
        val n = program.size
        val m = program[0].length
        var cnt = 0
        for (i in 0..<n) {
            for (j in 0..<m) {
                for (ip in i+1..<program.size) {
                    for (jp in j+1..<program[ip].length) {
                        if (program[i][j] == '#' && program[i][jp] == '#' && program[ip][j] == '#' && program[ip][jp] == '#'
                            && ip - i == jp - j) {
                            cnt++
                        }
                    }
                }
            }
        }
        return cnt
    }

    fun part2(): Int {
        val program: List<String> = readInput()
        val n = program.size
        val m = program[0].length
        var cnt = 0
        for (i in 0..<n) {
            for (j in 0..<m) {
                // check all squares with corner in (i, j)
                for (w in -200..200) {
                    for (h in -200..200) {
                        if (w == 0 && h == 0) continue;
                        val c1 = Pair(i, j)
                        val c2 = Pair(i - h, j + w)
                        val c3 = Pair(i - h + w, j + w + h)
                        val c4 = Pair(i + w, j + h)
                        // want c1 to be the leftmost top angle
                        if (c1.first !in 0..<n) continue;
                        if (c2.first !in 0..<n) continue;
                        if (c3.first !in 0..<n) continue;
                        if (c4.first !in 0..<n) continue;
                        if (c1.second !in 0..<m) continue;
                        if (c2.second !in 0..<m) continue;
                        if (c3.second !in 0..<m) continue;
                        if (c4.second !in 0..<m) continue;
                        if (program[c1.first][c1.second] == '#' && program[c2.first][c2.second] == '#' && program[c3.first][c3.second] == '#' && program[c4.first][c4.second] == '#') {
                            println("$c1 $c2 $c3 $c4")
                            cnt++
                        }
                    }
                }
            }
        }
        return cnt / 4
    }

    println(part1())
    println(part2())
}