package com.scrappy.app.data

import com.scrappy.app.R
import java.util.Calendar

/**
 * Real Georgia scrap figures and real Georgia yards.
 *
 * Prices come from published Georgia index figures (Dec 2026) and are
 * index guidance only — never a guaranteed payout. No price or percentage
 * change is shown unless it was actually published; unknown deltas are omitted.
 * The full category guide lives in MetalGuide.kt. Never add yards here
 * without verifying them first.
 */
data class GeorgiaPrice(
    val grade: String,
    val category: String,
    val pricePerLb: Double,
    val source: String,
    val priceDate: String
)

object GeorgiaPrices {
    const val updatedLabel = MetalGuide.updatedLabel

    val rows = listOf(
        GeorgiaPrice("Bare Bright Copper", "Copper", 4.33, "priceofscrapmetals.com Georgia page", "Dec 11, 2026"),
        GeorgiaPrice("Copper #1", "Copper", 4.33, "scrapmetalindex.com Georgia page (3 reporting yards)", "Dec 12, 2026"),
        GeorgiaPrice("Copper #2", "Copper", 4.17, "scrapmetalindex.com Georgia page (3 reporting yards)", "Dec 12, 2026"),
        GeorgiaPrice("#1 Insulated Wire", "Copper", 2.55, "scrapmetalindex.com Georgia page (2 reporting yards)", "Dec 12, 2026")
    )

    const val comexNote =
        "COMEX copper \$5.52/lb (Dec 11, 2026). Yard prices below are Georgia index " +
        "averages — tap any metal for what qualifies and how to identify it."

    const val sourceLine = MetalGuide.sourceLine

    /**
     * Bundled Georgia #1 copper history (scrapmetalindex.com Georgia page,
     * checked daily). Update alongside the price rows so the Metal news
     * trend line never claims a move that was not actually published.
     */
    val copperHistory = listOf(
        "Dec 7" to 4.28,
        "Dec 8" to 4.28,
        "Dec 9" to 4.28,
        "Dec 10" to 4.33,
        "Dec 11" to 4.33,
        "Dec 12" to 4.33
    )

    /** One-line trend from the first to the last bundled history point. */
    fun copperTrendLine(): String {
        val (firstDay, first) = copperHistory.first()
        val (lastDay, last) = copperHistory.last()
        val cents = Math.round((last - first) * 100).toInt()
        val move = when {
            cents > 0 -> "▲ up ${cents}¢ this week"
            cents < 0 -> "▼ down ${-cents}¢ this week"
            else -> "— flat this week"
        }
        return "#1 copper ${money(first)} ($firstDay) → ${money(last)} ($lastDay): $move\n" +
            "Georgia index averages, scrapmetalindex.com — yard payouts vary."
    }

    private fun money(v: Double) = String.format(java.util.Locale.US, "$%.2f", v)

    /** Home-screen thumbnail for a price-row grade. */
    fun thumbFor(grade: String): Int = when (grade) {
        "Bare Bright Copper" -> R.drawable.metal_bare_bright_copper
        "Copper #1" -> R.drawable.metal_copper_1
        "Copper #2" -> R.drawable.metal_copper_2
        "#1 Insulated Wire" -> R.drawable.metal_insulated_wire
        else -> R.drawable.metal_copper_2
    }

    /** Filter-chip category for a repository metal name. */
    fun categoryOf(metalName: String): String = when (metalName) {
        "Copper #1", "Copper #2", "Bare Bright Copper" -> "Copper"
        "Brass" -> "Brass"
        "Aluminum" -> "Aluminum"
        "Steel", "Cast Iron" -> "Steel"
        "Stainless Steel" -> "Stainless"
        else -> "Other"
    }

    /**
     * Georgia index price for an AI metal group. The AI cannot tell grades
     * apart, so each group uses a conservative representative category from
     * the guide. Null means no published price exists for that group.
     */
    fun priceForGroup(group: String): GeorgiaPrice? {
        val categoryName = when (group) {
            "Copper" -> "Copper #2"
            "Brass" -> "Yellow Brass"
            "Aluminum" -> "Sheet Aluminum"
            "Steel/Iron" -> "#1 Steel / Heavy Melt"
            "Stainless Steel" -> "Stainless Steel"
            "Lead" -> "Lead"
            else -> return null
        }
        val cat = MetalGuide.byName(categoryName) ?: return null
        val price = cat.pricePerLb ?: return null
        return GeorgiaPrice(cat.name, cat.family, price, cat.source, cat.priceDate)
    }

    fun sortingTip(group: String): String = when (group) {
        "Copper" -> "Remove fittings, solder and non-copper materials for the best price. " +
            "Strip insulation only if the yard pays more for bare wire than the extra work costs."
        "Brass" -> "Separate brass from copper — mixed loads pay the lower grade. " +
            "Remove steel screws and plastic handles."
        "Aluminum" -> "Separate cast, extrusion and sheet — grades pay differently. " +
            "Remove steel screws, rubber and plastic."
        "Steel/Iron" -> "Check with a magnet and separate heavy steel from light iron. " +
            "Remove wood, rubber and non-metal parts."
        "Stainless Steel" -> "Some grades are weakly magnetic. Ask the yard which grades they buy — " +
            "nickel content changes the price."
        "Lead" -> "Dense and soft. Avoid dust, wash hands after handling, " +
            "and keep lead separate from other metals."
        "Zinc" -> "Often die-cast or galvanized coatings. Keep zinc separate — " +
            "mixed loads pay less."
        else -> "Use the identification helper to narrow it down, and confirm the grade " +
            "with the yard before selling."
    }
}

data class RealYard(
    val name: String,
    val address: String,
    val phone: String,
    val hours: String,
    /** Weekday closing time in minutes after midnight (Oconee closes 5:15 PM). */
    val weekdayCloseMins: Int = 17 * 60,
    val weekdayCloseLabel: String = "5:00 PM"
)

object RealYards {
    val yards = listOf(
        RealYard(
            "Sure Power Inc",
            "195D Four Points Rd, Jackson, GA 30233",
            "770-775-5303",
            "Mon–Fri 8:00 AM–5:00 PM, Sat 8:00 AM–3:00 PM, Sun closed"
        ),
        RealYard(
            "LB Recycling Center",
            "8194 Washington St SW, Covington, GA",
            "770-786-5119",
            "Mon–Fri 8:00 AM–5:00 PM, Sat 8:00 AM–3:00 PM, Sun closed"
        ),
        RealYard(
            "Allied Recycling Inc",
            "11164 GA-36, Covington, GA",
            "770-385-1881",
            "Mon–Fri 8:00 AM–5:00 PM, Sat 8:00 AM–3:00 PM, Sun closed"
        ),
        RealYard(
            "Oconee Metal Recovery",
            "9193 Washington St SW, Covington, GA",
            "770-385-0087",
            "Mon–Fri 8:00 AM–5:15 PM, Sat 8:00 AM–3:00 PM, Sun closed",
            weekdayCloseMins = 17 * 60 + 15,
            weekdayCloseLabel = "5:15 PM"
        )
    )

    /** Closest yard, used for the home-screen card and the result "Get directions" button. */
    val closest: RealYard get() = yards[0]

    /**
     * Open/closed status from the yard's regular hours and the device clock.
     * Holiday closures are not in these hours — the screens remind the user
     * to call before driving on holidays.
     */
    fun statusAt(yard: RealYard, now: Calendar = Calendar.getInstance()): String {
        val day = now.get(Calendar.DAY_OF_WEEK)
        val mins = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)
        val isWeekday = day in Calendar.MONDAY..Calendar.FRIDAY
        val isSaturday = day == Calendar.SATURDAY
        val closeMins = yard.weekdayCloseMins
        val closeLabel = yard.weekdayCloseLabel
        return when {
            day == Calendar.SUNDAY -> "Closed today"
            isSaturday -> when {
                mins in 480 until 900 -> "Open now · Closes 3:00 PM"
                mins < 480 -> "Closed · Opens 8:00 AM today"
                else -> "Closed · Opens 8:00 AM Mon"
            }
            isWeekday -> when {
                mins in 480 until closeMins -> "Open now · Closes $closeLabel"
                mins < 480 -> "Closed · Opens 8:00 AM today"
                day == Calendar.FRIDAY -> "Closed · Opens 8:00 AM Sat"
                else -> "Closed · Opens 8:00 AM tomorrow"
            }
            else -> "Call for hours"
        }
    }
}
