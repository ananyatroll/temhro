package com.example.ui.tools.math

import kotlin.math.PI

/** One unit: [size] of the first unit of its kind go into one of these, and [zero] is where its scale starts. */
class MeasureUnit(val symbol: String, val size: Double, val zero: Double = 0.0)

class UnitKind(val id: String, val units: List<MeasureUnit>)

private fun kind(id: String, vararg units: Pair<String, Double>) = UnitKind(id, units.map { (symbol, size) -> MeasureUnit(symbol, size) })

val unitKinds = listOf(
    kind("length", "m" to 1.0, "km" to 1000.0, "cm" to 0.01, "mm" to 0.001, "mi" to 1609.344, "ft" to 0.3048, "in" to 0.0254),
    kind("mass", "kg" to 1.0, "g" to 0.001, "mg" to 1e-6, "t" to 1000.0, "quintal" to 100.0, "lb" to 0.45359237),
    UnitKind("temperature", listOf(MeasureUnit("°C", 1.0, 273.15), MeasureUnit("°F", 5.0 / 9.0, 459.67 * 5.0 / 9.0), MeasureUnit("K", 1.0))),
    kind("area", "m²" to 1.0, "km²" to 1e6, "ha" to 10_000.0, "cm²" to 1e-4, "ft²" to 0.09290304),
    kind("volume", "L" to 1.0, "mL" to 0.001, "m³" to 1000.0, "cm³" to 0.001),
    kind("speed", "m/s" to 1.0, "km/h" to 1 / 3.6, "mi/h" to 0.44704),
    kind("time", "s" to 1.0, "min" to 60.0, "h" to 3600.0, "d" to 86_400.0),
    kind("energy", "J" to 1.0, "kJ" to 1000.0, "cal" to 4.184, "kcal" to 4184.0, "kWh" to 3.6e6, "eV" to 1.602176634e-19),
    kind("pressure", "Pa" to 1.0, "kPa" to 1000.0, "atm" to 101_325.0, "bar" to 100_000.0, "mmHg" to 133.322387415),
    kind("angle", "°" to 1.0, "rad" to 180.0 / PI, "grad" to 0.9, "arcmin" to 1.0 / 60, "turn" to 360.0),
    kind("data", "MB" to 1.0, "KB" to 0.001, "GB" to 1000.0, "TB" to 1e6, "byte" to 1e-6, "bit" to 1.25e-7),
    kind("power", "W" to 1.0, "kW" to 1000.0, "MW" to 1e6, "hp" to 745.699872, "cal/s" to 4.184),
    kind("force", "N" to 1.0, "kN" to 1000.0, "kgf" to 9.80665, "lbf" to 4.4482216153, "dyn" to 1e-5),
    kind("frequency", "Hz" to 1.0, "kHz" to 1000.0, "MHz" to 1e6, "GHz" to 1e9, "rpm" to 1.0 / 60),
    kind("fuel", "km/L" to 1.0, "mpg" to 0.425143707)
)

fun convert(value: Double, from: MeasureUnit, to: MeasureUnit): Double = if (from === to) value else (value * from.size + from.zero - to.zero) / to.size
