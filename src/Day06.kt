import java.util.ArrayDeque
import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.getOrPut
import kotlin.math.abs

fun computeDistance(source: Int, target: Int, graph: MutableMap<Int, MutableSet<Int>>): Int {
    val q = ArrayDeque<Int>()
    val dist = MutableList(graph.entries.maxBy { it.key }.key + 1) { -1 }

    q.add(source)
    dist[source] = 0

    while (!q.isEmpty()) {
        val v = q.pop()
        for (u in graph.getOrDefault(v, listOf())) {
            if (dist[u] == -1) {
                dist[u] = dist[v] + 1
                q.add(u)
            }
        }
    }

    return dist[target]
}

fun distance(a: Pair<Int, Int>, b: Pair<Int, Int>) = abs(a.first - b.first) + abs(a.second - b.second)

fun main() {
    fun part1(): Int {
        val inputs = readInput()
        val graph: MutableMap<Int, MutableSet<Int>> = HashMap()
        for (line in inputs) {
            val (v, us) = line.split('-')
            val vi = v.toInt()
            for (u in us.split(',').map(String::toInt)) {
                graph.getOrPut(vi) { HashSet() }.add(u)
                graph.getOrPut(u) { HashSet() }.add(vi)
            }
        }

        val groups = graph.entries.groupBy {it.value.size}

        val q = ArrayDeque<Int>()
        val dist = MutableList(graph.entries.maxBy { it.key }.key + 1) { -1 }

        for ((k, v) in groups[2]!!) {
            println("Source $k")
            q.add(k)
            dist[k] = 0
        }

        while (!q.isEmpty()) {
            val v = q.pop()
            for (u in graph.getOrDefault(v, listOf())) {
                if (dist[u] == -1) {
                    dist[u] = dist[v] + 1
                    q.add(u)
                }
            }
        }

        println("2026: dist = ${dist[2026]}")
        return dist.withIndex().maxBy { it.value }.index
    }

    fun part2(): Pair<Int, Int> {
        val inputs = readInput()
        val graph: MutableMap<Int, MutableSet<Int>> = HashMap()
        for (line in inputs) {
            val (v, us) = line.split('-')
            val vi = v.toInt()
            for (u in us.split(',').map(String::toInt)) {
                graph.getOrPut(vi) { HashSet() }.add(u)
                graph.getOrPut(u) { HashSet() }.add(vi)
            }
        }

        val distances = listOf(
            computeDistance(1, 2026, graph),
            computeDistance(2, 2026, graph),
            computeDistance(3, 2026, graph),
        )

        println(listOf(
            computeDistance(174, 2026, graph),
            computeDistance(411, 2026, graph),
            computeDistance(579, 2026, graph),
            computeDistance(1206, 2026, graph)))

        println(distances)

        val coords = listOf(Pair(47, 30), Pair(29, 59), Pair(56, 35))

        for (i in 0..300) {
            check@for (j in 0..300) {
                for (d in 0..2) {
                    if (distance(coords[d], Pair(i, j)) != distances[d]) {
                        continue@check
                    }
                }
                println(Pair(i, j))
            }
        }
        return Pair(-1, -1)
    }

    println(part1())
    println(part2())
}