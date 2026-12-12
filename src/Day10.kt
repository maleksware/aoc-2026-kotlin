import java.util.ArrayDeque

fun changeState(position: Pair<Int, Int>, move: Pair<Int, Int>, labyrinth: List<String>): Pair<Int, Int> {
    val (vi, vj) = position
    val (di, dj) = move
    if (vi + di !in labyrinth.indices || vj + dj !in labyrinth[0].indices) return position
    if (labyrinth[vi + di][vj + dj] == '#') return position
    return Pair(vi + di, vj + dj)
}

fun solveLabyrinth(labyrinth: List<String>): Long {
    val dist: Array<Array<Int>> = Array(labyrinth.size) {Array(labyrinth[0].length) { -1 } }

    val queue = ArrayDeque<Pair<Int, Int>>()
    for ((i, element) in labyrinth.withIndex()) {
        for (j in element.indices) {
            if (element[j] == '@') {
                queue.add(Pair(i, j))
                dist[i][j] = 0
            }
        }
    }

    while (queue.isNotEmpty()) {
        val (vi, vj) = queue.pop()
        for ((di, dj) in listOf(Pair(-1, 0), Pair(1, 0), Pair(0, -1), Pair(0, 1))) {
            if (vi + di !in labyrinth.indices || vj + dj !in labyrinth[0].indices) continue
            if (labyrinth[vi + di][vj + dj] == '#') continue
            if (dist[vi + di][vj + dj] == -1 || dist[vi + di][vj + dj] > dist[vi][vj] + 1) {
                dist[vi + di][vj + dj] = dist[vi][vj] + 1
                queue.add(Pair(vi + di, vj + dj))
            }
        }
    }

    var distanceSum = 0L
    for ((i, element) in labyrinth.withIndex()) {
        for (j in element.indices) {
            if (element[j] == 'S') {
                distanceSum += dist[i][j]
            }
        }
    }
    println(distanceSum)
    return distanceSum
}

fun solveLabyrinthInParallel(labyrinth: List<String>): Int {
    val dist: MutableMap<List<Pair<Int, Int>>, Int> = mutableMapOf()

    val queue = ArrayDeque<List<Pair<Int, Int>>>()
    val initialPositions: MutableList<Pair<Int, Int>> = mutableListOf()
    val targetPosition: MutableList<Pair<Int, Int>> = mutableListOf()
    for ((i, element) in labyrinth.withIndex()) {
        for (j in element.indices) {
            if (element[j] == '@') {
                initialPositions.add(Pair(i, j))
            } else if (element[j] == 'S') {
                targetPosition.add(Pair(i, j))
            }
        }
    }
    dist[initialPositions] = 0
    queue.add(initialPositions)
    var maxDepth = 0

    while (queue.isNotEmpty()) {
        val currentPositions = queue.pop()
        for ((di, dj) in listOf(Pair(-1, 0), Pair(1, 0), Pair(0, -1), Pair(0, 1))) {
            val positionsAfterMove = currentPositions.map {changeState(it, Pair(di, dj), labyrinth)}
            if (dist.getOrDefault(positionsAfterMove, -1) == -1) {
                dist[positionsAfterMove] = dist[currentPositions]!! + 1
                if (dist[positionsAfterMove]!! > maxDepth) {
                    maxDepth = dist[positionsAfterMove]!!
                    println("update $maxDepth")
                }
                queue.add(positionsAfterMove)
                if (positionsAfterMove == targetPosition) {
                    println(dist[targetPosition]!!)
                    return dist[targetPosition]!!
                }
            }
        }
    }

    return -1
}

fun main() {
    fun part1(): Long {
        val input = readInput()
        var result = 1L
        var curLabyrinth: MutableList<String> = mutableListOf()
        for (line in input) {
            if (line == "") {
                for (i in curLabyrinth) {
                    println(i)
                }
                result *= solveLabyrinth(curLabyrinth)
                println()
                curLabyrinth = mutableListOf()
            } else {
                curLabyrinth.add(line)
            }
        }
        for (i in curLabyrinth) {
            println(i)
        }
        result *= solveLabyrinth(curLabyrinth)
        return result
    }

    fun part2(): Long {
        // To be ran with some high amount of RAM (>8G). A heuristic (not implemented) is to run an exhaustive local search from all positions
        // in the queue when reaching some high depth (assuming the problem is solvable with a short solution).
        val input = readInput()
        var result = 1L
        var curLabyrinth: MutableList<String> = mutableListOf()
        for (line in input) {
            if (line == "") {
                for (i in curLabyrinth) {
                    println(i)
                }
                result *= solveLabyrinthInParallel(curLabyrinth).toLong()
                println()
                curLabyrinth = mutableListOf()
            } else {
                curLabyrinth.add(line)
            }
        }
        for (i in curLabyrinth) {
            println(i)
        }
        result *= solveLabyrinthInParallel(curLabyrinth)
        return result
    }

    println(part1())
    println(part2())
}