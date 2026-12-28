package com.example.ui.components

import androidx.compose.foundation.layout.width
import com.example.ui.theme.tabular
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.icons.filled.Check
import com.example.ui.theme.tileFill
import com.example.ui.theme.chosenFill
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoSecondary
import com.example.ui.theme.TextLight
import com.example.ui.theme.accentText
import com.example.ui.theme.isDarkSurface
import com.example.ui.theme.mutedText

/** A course is shown by a picture, or by the formula everyone knows it by. */
class CourseLook(val picture: ImageVector? = null, val formula: String? = null)

private fun drawn(name: String, vararg lines: PathBuilder.() -> Unit): ImageVector =
    ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f).apply {
        lines.forEach { line ->
            path(stroke = SolidColor(Color.Black), strokeLineWidth = 2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round, pathBuilder = line)
        }
    }.build()

/** Supply and demand: two curves crossing between the axes. */
private val supplyAndDemand by lazy {
    drawn(
        "supplyAndDemand",
        { moveTo(4f, 3f); lineTo(4f, 20f); lineTo(21f, 20f) },
        { moveTo(7.5f, 6f); curveTo(9.5f, 11.5f, 13f, 15f, 19f, 16.5f) },
        { moveTo(7.5f, 16.5f); curveTo(13f, 15f, 17f, 11.5f, 19f, 6f) }
    )
}

/** A stock price going up. */
private val stockUp by lazy {
    drawn(
        "stockUp",
        { moveTo(4f, 3f); lineTo(4f, 20f); lineTo(21f, 20f) },
        { moveTo(7.5f, 15.5f); lineTo(11f, 11.5f); lineTo(14f, 14f); lineTo(20f, 6f) },
        { moveTo(15.8f, 6f); lineTo(20f, 6f); lineTo(20f, 10.2f) }
    )
}

/** The bell curve. */
private val bellCurve by lazy {
    drawn(
        "bellCurve",
        { moveTo(3f, 20f); lineTo(21f, 20f) },
        { moveTo(3.5f, 16.5f); curveTo(8.5f, 16.5f, 8.5f, 4.5f, 12f, 4.5f); curveTo(15.5f, 4.5f, 15.5f, 16.5f, 20.5f, 16.5f) },
        { moveTo(12f, 9f); lineTo(12f, 16.5f) }
    )
}

/** Points with a line through them. */
private val regression by lazy {
    drawn(
        "regression",
        { moveTo(4f, 3f); lineTo(4f, 20f); lineTo(21f, 20f) },
        { moveTo(7f, 16f); lineTo(19.5f, 6f) },
        { moveTo(8.5f, 11f); lineTo(8.6f, 11f) },
        { moveTo(12.5f, 7.5f); lineTo(12.6f, 7.5f) },
        { moveTo(13f, 15.5f); lineTo(13.1f, 15.5f) },
        { moveTo(17.5f, 12f); lineTo(17.6f, 12f) }
    )
}

private class Rule(val words: List<String>, val look: CourseLook)

private fun rule(picture: ImageVector, vararg words: String) = Rule(words.toList(), CourseLook(picture))
private fun shown(formula: String, vararg words: String) = Rule(words.toList(), CourseLook(formula = formula))

// The first rule that fits wins, so the more exact course names stand above the general ones
private val rules by lazy {
    listOf(
        // Natural sciences
        shown("E=mc²", "physics"),
        rule(Icons.Default.Biotech, "biology"),
        rule(Icons.Default.Science, "chemistry"),
        rule(Icons.Default.FitnessCenter, "fitness"),
        rule(Icons.Default.Psychology, "psychology"),
        rule(Icons.Default.PrecisionManufacturing, "mechanical"),
        rule(Icons.Default.ElectricBolt, "electrical"),
        // Numbers
        shown("∫dx", "calculus", "applied mathematics"),
        rule(Icons.Default.DataArray, "linear algebra"),
        shown("f(x)", "mathematical economics", "mathematics for social"),
        shown("%", "business math", "mathematics for management"),
        shown("x²+y", "quantitative"),
        shown("√x", "mathematics", "maths"),
        rule(regression, "econometric"),
        rule(bellCurve, "statistic", "stata"),
        rule(Icons.Default.Route, "operation research", "operations research"),
        // Language and reasoning
        rule(Icons.Default.Extension, "aptitude"),
        rule(Icons.Default.Lightbulb, "critical thinking"),
        rule(Icons.Default.RecordVoiceOver, "communicative english"),
        rule(Icons.Default.EditNote, "writing"),
        rule(Icons.Default.Campaign, "marketing communication"),
        rule(Icons.Default.Forum, "communication"),
        shown("Aa", "english", "verbal"),
        // Economics
        rule(Icons.Default.HistoryEdu, "economic thought"),
        rule(Icons.Default.Agriculture, "agricultur", "rural"),
        rule(Icons.Default.LocationCity, "urban"),
        rule(Icons.Default.Park, "environmental"),
        rule(Icons.Default.Factory, "industrial"),
        rule(Icons.Default.Engineering, "labor"),
        rule(Icons.Default.CurrencyExchange, "international economics"),
        rule(Icons.Default.Payments, "monetary"),
        rule(Icons.Default.Psychology, "behavioral economics"),
        rule(Icons.Default.Construction, "development economics", "developmental economics"),
        rule(Icons.Default.EventNote, "economic planning"),
        // Accounting and finance
        rule(Icons.Default.FactCheck, "auditing"),
        rule(Icons.Default.PointOfSale, "accounting software"),
        rule(Icons.Default.VolunteerActivism, "ngo", "humanitarian"),
        rule(Icons.Default.ReceiptLong, "tax", "public finance"),
        rule(Icons.Default.PriceCheck, "cost account", "cost and"),
        rule(Icons.Default.CandlestickChart, "investment"),
        rule(Icons.Default.Umbrella, "insurance"),
        rule(Icons.Default.AccountBalance, "institution"),
        rule(stockUp, "accounting and finance", "financial economics", "financial management", "financial modeling", "finance"),
        rule(Icons.Default.Calculate, "accounting"),
        rule(supplyAndDemand, "economics"),
        // Law, state and society
        rule(Icons.Default.Handshake, "negotiation"),
        rule(Icons.Default.Gavel, "law"),
        rule(Icons.Default.Balance, "civics", "ethics"),
        rule(Icons.Default.Assignment, "policy framework"),
        rule(Icons.Default.Flag, "political"),
        rule(Icons.Default.AccountBalance, "public administration"),
        rule(Icons.Default.Map, "geography"),
        rule(Icons.Default.Public, "global trends"),
        rule(Icons.Default.HistoryEdu, "history"),
        rule(Icons.Default.Diversity3, "anthropology"),
        rule(Icons.Default.AccessibilityNew, "inclusiveness"),
        // Computing
        rule(Icons.Default.SmartToy, "artificial intelligence", "emerging tech"),
        rule(Icons.Default.Security, "security"),
        rule(Icons.Default.Hub, "network"),
        rule(Icons.Default.Storage, "database"),
        rule(Icons.Default.AccountTree, "data structures"),
        rule(Icons.Default.Memory, "computer architecture"),
        rule(Icons.Default.Terminal, "operating system"),
        rule(Icons.Default.Cloud, "distributed"),
        rule(Icons.Default.Web, "web"),
        rule(Icons.Default.ViewInAr, "object oriented programming"),
        rule(Icons.Default.Schema, "system analysis", "systems analysis"),
        shown("</>", "programming"),
        shown("{ }", "software"),
        rule(Icons.Default.Insights, "business intelligence"),
        rule(Icons.Default.ManageSearch, "retrieval"),
        rule(Icons.Default.ShoppingCartCheckout, "e-commerce"),
        rule(Icons.Default.Domain, "business administration"),
        rule(Icons.Default.Dns, "information system", "information science"),
        rule(Icons.Default.Computer, "computer", "ict"),
        // Marketing
        rule(Icons.Default.AdsClick, "e-marketing"),
        rule(Icons.Default.Storefront, "retail"),
        rule(Icons.Default.FlightTakeoff, "tourism"),
        rule(Icons.Default.Sell, "sales", "brand"),
        rule(Icons.Default.ShoppingBag, "consumer"),
        rule(Icons.Default.Celebration, "event"),
        rule(Icons.Default.RoomService, "services marketing"),
        rule(Icons.Default.Public, "international marketing"),
        // Logistics
        rule(Icons.Default.Warehouse, "warehouse"),
        rule(Icons.Default.Inventory2, "inventory"),
        rule(Icons.Default.DirectionsBoat, "port and", "freight"),
        rule(Icons.Default.ImportExport, "import/export"),
        rule(Icons.Default.ShoppingCart, "procurement", "sourcing"),
        rule(Icons.Default.Eco, "sustainable"),
        rule(Icons.Default.AltRoute, "distribution", "channel"),
        rule(Icons.Default.LocalShipping, "logistics", "supply chain", "scm", "transport"),
        rule(Icons.Default.Campaign, "marketing"),
        // Management
        rule(Icons.Default.RocketLaunch, "entrepreneurship"),
        rule(Icons.Default.Badge, "human resource", "internship", "apprentice", "practicum", "attachment"),
        rule(Icons.Default.TrackChanges, "strategic"),
        rule(Icons.Default.EmojiPeople, "leadership"),
        rule(Icons.Default.ViewTimeline, "project management", "project analysis"),
        rule(Icons.Default.Settings, "operation"),
        rule(Icons.Default.AccountTree, "organization"),
        rule(Icons.Default.Category, "materials"),
        // Final years
        rule(Icons.Default.FindInPage, "research"),
        rule(Icons.Default.Article, "thesis", "essay"),
        rule(Icons.Default.Groups, "seminar"),
        rule(Icons.Default.DesignServices, "project", "studio"),
        rule(Icons.Default.ManageAccounts, "management"),
        // Courses the rules above do not name
        shown("አማ", "amharic"),
        rule(Icons.Default.Computer, "information technology", "multimedia"),
        rule(Icons.Default.Balance, "citizenship", "jurisprudence"),
        rule(Icons.Default.FitnessCenter, "physical education"),
        rule(Icons.Default.Functions, "algorithm", "automata"),
        rule(Icons.Default.Code, "compiler"),
        rule(Icons.Default.Checklist, "requirements"),
        rule(Icons.Default.PhoneAndroid, "mobile application"),
        rule(Icons.Default.BarChart, "big data"),
        rule(Icons.Default.Bolt, "electromagnetic", "power electronics", "power systems"),
        rule(Icons.Default.Memory, "digital logic", "analog electronics", "embedded"),
        rule(Icons.Default.GraphicEq, "signals"),
        rule(Icons.Default.Construction, "statics"),
        rule(Icons.Default.Thermostat, "thermodynamics", "heat transfer"),
        rule(Icons.Default.PrecisionManufacturing, "manufacturing", "machine elements", "mechatronics"),
        rule(Icons.Default.WaterDrop, "fluid"),
        rule(Icons.Default.WindPower, "energy conversion"),
        rule(Icons.Default.Visibility, "perception"),
        rule(Icons.Default.School, "academic skills", "theories of learning"),
        rule(Icons.Default.Psychology, "memory", "motivation", "personality", "psychological"),
        rule(Icons.Default.Groups, "life skills", "interpersonal", "social skills", "social movements"),
        rule(Icons.Default.Public, "international relations", "interstate", "foreign policy"),
        rule(Icons.Default.Flag, "politics", "state and society", "local government"),
        rule(Icons.Default.AccountBalance, "public financial", "public policy", "public service")
    )
}

/** Null when no rule knows the course. */
fun courseLookOrNull(courseName: String): CourseLook? {
    val name = courseName.lowercase()
    return rules.firstOrNull { rule -> rule.words.any { it in name } }?.look
}

private val anyCourse = CourseLook(Icons.Default.MenuBook)

/** Temhiro's icon: indigo ink with a gold shadow, on a soft tile. */
@Composable
fun CourseIcon(courseName: String, modifier: Modifier = Modifier, size: Dp = 52.dp, isLocked: Boolean = false, isDone: Boolean = false) {
    val look = remember(courseName) { courseLookOrNull(courseName) ?: anyCourse }
    IconTile(look.picture, modifier, size, look.formula, isMuted = isLocked, isDone = isDone)
}

@Composable
fun IconTile(picture: ImageVector?, modifier: Modifier = Modifier, size: Dp = 48.dp, formula: String? = null, isMuted: Boolean = false, isDone: Boolean = false) {
    val fill = when {
        isDone -> chosenFill
        else -> tileFill
    }
    val ink = when {
        isMuted -> mutedText
        isDone -> accentText
        isDarkSurface -> TextLight
        else -> IndigoSecondary
    }
    Box(modifier.size(size).clip(RoundedCornerShape(size * 0.3f)).background(fill), contentAlignment = Alignment.Center) {
        Duotone(picture, formula, ink, size, hasShadow = !isMuted)
    }
}

/** The icon in front of a menu row: one plain colour and no tile, so the words lead. */
@Composable
fun RowIcon(icon: ImageVector, isMuted: Boolean = false) {
    Icon(icon, contentDescription = null, tint = if (isMuted) mutedText else MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(24.dp))
}

/** The place of a unit in the book, or a tick once it is read. */
@Composable
fun UnitNumber(number: String, isDone: Boolean = false, doneLabel: String? = null) {
    Box(Modifier.width(24.dp), contentAlignment = Alignment.Center) {
        if (isDone) Icon(Icons.Default.Check, contentDescription = doneLabel, tint = accentText)
        else Text(number, style = MaterialTheme.typography.titleMedium.tabular, color = mutedText, maxLines = 1)
    }
}

@Composable
private fun Duotone(picture: ImageVector?, formula: String?, ink: Color, size: Dp, hasShadow: Boolean) {
    // Each layer on its own, so the gold one can sit a little lower to the right
    @Composable
    fun layer(color: Color, modifier: Modifier) {
        if (formula != null) {
            // Sized with the tile, not with the reader's text size, or it would be cut off
            val share = when (formula.length) { 1, 2 -> 0.46f; 3 -> 0.4f; 4 -> 0.36f; else -> 0.29f }
            Text(
                formula, color = color, maxLines = 1, softWrap = false, modifier = modifier,
                style = with(LocalDensity.current) {
                    TextStyle(fontSize = (size * share).toSp(), fontWeight = FontWeight.Black, platformStyle = PlatformTextStyle(includeFontPadding = false))
                }
            )
        } else if (picture != null) {
            Icon(picture, contentDescription = null, tint = color, modifier = modifier.size(size * 0.54f))
        }
    }
    val shift = if (formula != null) size * 0.026f else size * 0.038f
    if (hasShadow) layer(GoldAccent.copy(alpha = 0.55f), Modifier.offset(shift, shift))
    layer(ink, Modifier)
}
