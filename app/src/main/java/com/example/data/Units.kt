package com.example.data

private val UNIT_NUMBER = Regex("""(?:Unit|Chapter)\s+(\d+)""", RegexOption.IGNORE_CASE)

/** "Unit 1 - Cells" and "Chapter 1: Cells" are the same unit. */
fun unitKey(unit: String): String = UNIT_NUMBER.find(unit)?.groupValues?.get(1) ?: unit.lowercase()

/** Every unit once, in the order of the book. */
fun unitsInOrder(names: Collection<String>): List<String> =
    names.filterNot { it.isBlank() || it.startsWith("All", ignoreCase = true) }.distinct().distinctBy(::unitKey).sortedBy { unitKey(it).toIntOrNull() ?: 999 }

/** "Unit 1" for a small button; a unit without a number keeps its name. */
fun shortUnitName(unit: String): String = UNIT_NUMBER.find(unit)?.value ?: unit
