package com.example.ui.tools.scan

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.ln
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

/** A place in a picture, from 0 to 1 over its width and its height. */
data class Spot(val x: Float, val y: Float)

/** The corners of a sheet, starting at the top left and going round with the clock. */
data class Corners(val spots: List<Spot>) {
    fun with(index: Int, spot: Spot) = Corners(spots.mapIndexed { i, old -> if (i == index) spot else old })

    /** A sheet that is folded over itself cannot be straightened. */
    val isUsable: Boolean
        get() = (0..3).all { i ->
            val (a, b, c) = listOf(spots[i], spots[(i + 1) % 4], spots[(i + 2) % 4])
            (b.x - a.x) * (c.y - b.y) - (b.y - a.y) * (c.x - b.x) > 0.002f
        }

    companion object {
        val Whole = Corners(listOf(Spot(0f, 0f), Spot(1f, 0f), Spot(1f, 1f), Spot(0f, 1f)))
        val Inset = Corners(listOf(Spot(0.08f, 0.08f), Spot(0.92f, 0.08f), Spot(0.92f, 0.92f), Spot(0.08f, 0.92f)))
    }
}

private const val ANGLES = 180
private const val MAX_LINES = 20

private class Line(val angle: Int, val distance: Float) {
    val nx = cos(angle * PI / ANGLES).toFloat()
    val ny = sin(angle * PI / ANGLES).toFloat()

    fun cross(other: Line): FloatArray? {
        val turn = nx * other.ny - ny * other.nx
        if (abs(turn) < 0.3f) return null
        return floatArrayOf((distance * other.ny - other.distance * ny) / turn, (nx * other.distance - other.nx * distance) / turn)
    }
}

/**
 * Finds the sheet of paper or the card in a small grey picture, or null when there is none to be sure of.
 * Every strong edge votes for the straight line it may belong to. Then the four lines are chosen that have an edge
 * along all of their sides, end at the corners and hold the most of the picture. A card also has to have the shape of one.
 */
fun findPaper(grey: ByteArray, width: Int, height: Int, isCard: Boolean = false): Corners? {
    val soft = blurred(grey, width, height)
    val strength = FloatArray(width * height)
    val angle = IntArray(width * height)
    for (y in 1 until height - 1) for (x in 1 until width - 1) {
        val i = y * width + x
        val dx = (soft[i + 1] - soft[i - 1]) * 2f + soft[i + 1 - width] - soft[i - 1 - width] + soft[i + 1 + width] - soft[i - 1 + width]
        val dy = (soft[i + width] - soft[i - width]) * 2f + soft[i + width - 1] - soft[i - width - 1] + soft[i + width + 1] - soft[i - width + 1]
        strength[i] = hypot(dx, dy)
        val turn = atan2(dy, dx) * ANGLES / PI
        angle[i] = ((turn.roundToInt() % ANGLES) + ANGLES) % ANGLES
    }
    // Measured where nothing is, so that a page full of words does not hide its own faint edge
    val calm = strength.copyOf().apply { sort() }[strength.size / 3]
    val needed = (calm * 3.5f).coerceIn(14f, 48f)

    // Only the top of each edge votes, and only for lines close to its own direction
    val reach = hypot(width.toFloat(), height.toFloat()).toInt() + 1
    val votes = FloatArray(ANGLES * (2 * reach + 1))
    val cosines = FloatArray(ANGLES) { cos(it * PI / ANGLES).toFloat() }
    val sines = FloatArray(ANGLES) { sin(it * PI / ANGLES).toFloat() }
    val isEdge = BooleanArray(width * height)
    for (y in 2 until height - 2) for (x in 2 until width - 2) {
        val i = y * width + x
        val here = strength[i]
        if (here < needed) continue
        val stepX = cosines[angle[i]].roundToInt()
        val stepY = sines[angle[i]].roundToInt()
        if (here < strength[i + stepY * width + stepX] || here < strength[i - stepY * width - stepX]) continue
        isEdge[i] = true
        for (off in -5..5) {
            val a = (angle[i] + off + ANGLES) % ANGLES
            votes[a * (2 * reach + 1) + (x * cosines[a] + y * sines[a]).roundToInt() + reach] += sqrt(minOf(here, 400f))
        }
    }

    val lines = mutableListOf<Line>()
    val row = 2 * reach + 1
    repeat(MAX_LINES * 5) {
        if (lines.count { it.isUpright } >= MAX_LINES && lines.count { !it.isUpright } >= MAX_LINES) return@repeat
        var best = 0
        for (i in votes.indices) if (votes[i] > votes[best]) best = i
        if (votes[best] < minOf(width, height) * 0.6f) return@repeat
        val a = best / row
        val d = best % row
        val line = Line(a, (d - reach).toFloat())
        if (lines.count { it.isUpright == line.isUpright } < MAX_LINES) lines.add(line)
        for (offA in -8..8) for (offD in -7..7) {
            // Past half a turn the same line is counted from the other side
            val wrapped = a + offA
            val isOver = wrapped !in 0 until ANGLES
            val place = (if (isOver) 2 * reach - d else d) + offD
            if (place in 0 until row) votes[(wrapped + ANGLES) % ANGLES * row + place] = 0f
        }
    }

    fun hasEdge(x: Float, y: Float, line: Line) = (-2..2).any { off ->
        val px = (x + line.nx * off).roundToInt()
        val py = (y + line.ny * off).roundToInt()
        px in 0 until width && py in 0 until height && isEdge[py * width + px] &&
            abs(angle[py * width + px] - line.angle).let { minOf(it, ANGLES - it) } <= 22
    }

    fun support(from: FloatArray, to: FloatArray, line: Line): Float {
        val steps = 48
        return (1 until steps).count { hasEdge(from[0] + (to[0] - from[0]) * it / steps, from[1] + (to[1] - from[1]) * it / steps, line) } / (steps - 1f)
    }

    /** How much of an edge goes on past the corner. Then it is not a corner of the sheet but a line printed across it. */
    fun goesOn(from: FloatArray, corner: FloatArray, line: Line): Float {
        val length = hypot(corner[0] - from[0], corner[1] - from[1])
        val x = (corner[0] - from[0]) / length
        val y = (corner[1] - from[1]) / length
        return (4..14).count { hasEdge(corner[0] + x * it, corner[1] + y * it, line) } / 11f
    }

    val upright = lines.filter { it.isUpright }
    val lying = lines.filter { !it.isUpright }
    var best: List<FloatArray>? = null
    var bestScore = 0f
    val margin = 0.03f * maxOf(width, height)
    for (i in upright.indices) for (j in i + 1 until upright.size) for (k in lying.indices) for (l in k + 1 until lying.size) {
        val crossed = listOf(upright[i] to lying[k], upright[j] to lying[k], upright[j] to lying[l], upright[i] to lying[l]).map { (a, b) -> a.cross(b) ?: return@map null }
        if (crossed.any { it == null || it[0] < -margin || it[1] < -margin || it[0] > width + margin || it[1] > height + margin }) continue
        val round = crossed.map { it!! }
        val area = abs((0..3).sumOf { n -> (round[n][0] * round[(n + 1) % 4][1] - round[(n + 1) % 4][0] * round[n][1]).toDouble() } / 2).toFloat() / (width * height)
        if (area < 0.08f || !hasSquareCorners(round)) continue
        // All four sides could at best be complete, so the rest is not worth measuring
        if (sqrt(area) <= bestScore) continue
        val sides = listOf(support(round[0], round[1], lying[k]), support(round[1], round[2], upright[j]), support(round[2], round[3], lying[l]), support(round[3], round[0], upright[i]))
        if (sides.min() < 0.35f || sides.average() < 0.55) continue
        val whole = sides.average().toFloat().let { it * it } * sqrt(area) * (if (isCard) likeness(round) else 1f)
        if (whole <= bestScore) continue
        val edges = listOf(lying[k], upright[j], lying[l], upright[i])
        val past = (0..3).map { n -> maxOf(goesOn(round[n], round[(n + 1) % 4], edges[n]), goesOn(round[(n + 1) % 4], round[n], edges[n])) }.sorted()
        // Both long sides go on past a printed line, while one alone may only be the edge of the table
        val score = whole * (1 - 0.7f * past[2]) * (1 - 0.1f * past[3])
        if (score > bestScore) {
            bestScore = score
            best = round
        }
    }
    val found = best ?: return null
    return ordered(found.map { Spot((it[0] / width).coerceIn(0f, 1f), (it[1] / height).coerceIn(0f, 1f)) }).takeIf { it.isUsable }
}

/** 1 for the shape of a card, less for one that is too long or too square. */
private fun likeness(round: List<FloatArray>): Float {
    fun side(a: Int, b: Int) = hypot(round[a][0] - round[b][0], round[a][1] - round[b][1])
    val across = side(0, 1) + side(3, 2)
    val down = side(1, 2) + side(0, 3)
    return (1 - 2.5f * abs(ln(maxOf(across, down) / minOf(across, down) / (CARD_WIDTH / CARD_HEIGHT)))).coerceAtLeast(0.1f)
}

private val Line.isUpright get() = angle < ANGLES / 4 || angle >= ANGLES * 3 / 4

private fun hasSquareCorners(spots: List<FloatArray>): Boolean = (0..3).all { n ->
    val (before, here, after) = listOf(spots[(n + 3) % 4], spots[n], spots[(n + 1) % 4])
    val ax = before[0] - here[0]; val ay = before[1] - here[1]
    val bx = after[0] - here[0]; val by = after[1] - here[1]
    val lengths = hypot(ax, ay) * hypot(bx, by)
    lengths > 100f && abs((ax * bx + ay * by) / lengths) < 0.6f
}

/** Top left first, then round with the clock. */
internal fun ordered(spots: List<Spot>): Corners {
    val x = spots.map { it.x }.average()
    val y = spots.map { it.y }.average()
    val round = spots.sortedBy { atan2(it.y - y, it.x - x) }
    val first = round.indices.minBy { round[it].x + round[it].y }
    return Corners(List(4) { round[(first + it) % 4] })
}

private fun blurred(grey: ByteArray, width: Int, height: Int): FloatArray {
    val across = FloatArray(width * height)
    val out = FloatArray(width * height)
    val weights = floatArrayOf(0.0625f, 0.25f, 0.375f, 0.25f, 0.0625f)
    for (y in 0 until height) for (x in 0 until width) {
        var sum = 0f
        for (off in -2..2) sum += weights[off + 2] * (grey[y * width + (x + off).coerceIn(0, width - 1)].toInt() and 255)
        across[y * width + x] = sum
    }
    for (y in 0 until height) for (x in 0 until width) {
        var sum = 0f
        for (off in -2..2) sum += weights[off + 2] * across[(y + off).coerceIn(0, height - 1) * width + x]
        out[y * width + x] = sum
    }
    return out
}
