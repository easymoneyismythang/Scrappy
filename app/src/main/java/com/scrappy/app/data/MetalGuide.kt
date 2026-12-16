package com.scrappy.app.data

import com.scrappy.app.R

/**
 * Full metal-category price guide: every grade yards pay differently for,
 * with a picture, what qualifies, what gets it downgraded, magnet and
 * spark-test identification, and a practical tip.
 *
 * Prices are published figures with source and date — index guidance only,
 * never a guaranteed payout. Where no Georgia index price exists, the label
 * says "typical" and gives a range from national yard boards instead of a
 * made-up exact price. Confirm with the yard before selling.
 */
data class MetalCategory(
    val name: String,
    val family: String,
    /** Display price, e.g. "$4.33/lb" or "≈$0.40–0.60/lb typical". */
    val priceLabel: String,
    /** Per-lb figure used for value math; null when price varies too much. */
    val pricePerLb: Double?,
    val source: String,
    val priceDate: String,
    val thumb: Int,
    val description: String,
    val magnetic: String,
    val spark: String,
    val tip: String
)

object MetalGuide {
    const val updatedLabel = "Prices updated Dec 12, 2026"

    const val sourceLine =
        "Georgia figures: scrapmetalindex.com Georgia page (Dec 12, 2026, state averages " +
        "from reporting yards) unless a category says otherwise. \"Typical\" prices are ranges " +
        "from national yard boards — no Georgia index price published. Index guidance — " +
        "confirm with the yard."

    val families = listOf("All", "Copper", "Aluminum", "Brass", "Steel", "Stainless", "Other")

    private const val GA_INDEX = "scrapmetalindex.com Georgia page"
    private const val GA_DATE = "Dec 12, 2026"
    private const val TYPICAL = "Typical range, national yard boards (no Georgia index price)"

    val categories = listOf(
        MetalCategory(
            "Bare Bright Copper", "Copper", "$4.33/lb", 4.33,
            "priceofscrapmetals.com Georgia page", "Dec 11, 2026",
            R.drawable.metal_bare_bright_copper,
            "The top copper grade: clean, bare, uncoated copper wire, bright and shiny like a new penny. " +
                "No insulation, no solder, no paint, no fittings, no corrosion. Usually thick wire (about 16 gauge " +
                "and heavier) stripped clean. Anything dull, coated or dirty drops to #1 or #2.",
            "Not magnetic — a magnet will not stick.",
            "No sparks on a grinder.",
            "Strip thick insulated wire only when the bare-bright premium beats the #1 insulated price by enough to pay for your time."
        ),
        MetalCategory(
            "Copper #1", "Copper", "$4.33/lb", 4.33,
            "$GA_INDEX (3 reporting yards)", GA_DATE,
            R.drawable.metal_copper_1,
            "Clean copper tube, pipe and heavy wire with nothing on it. #1 copper can't have solder on it — " +
                "no solder joints, no brass fittings, no paint, no insulation. Light surface tarnish is usually OK, " +
                "but green corrosion or solder drops it to #2.",
            "Not magnetic — a magnet will not stick.",
            "No sparks on a grinder.",
            "Cut solder joints and fittings off the ends and throw those pieces in the #2 bucket — a few inches of cut can save the whole load's grade."
        ),
        MetalCategory(
            "Copper #2", "Copper", "$4.17/lb", 4.17,
            "$GA_INDEX (3 reporting yards)", GA_DATE,
            R.drawable.metal_copper_2,
            "Copper with stuff on it: solder joints, paint, oxidation, light corrosion, thin wire, and motor " +
                "windings with enamel coating. Still solid copper underneath, just not clean enough for #1.",
            "Not magnetic — a magnet will not stick.",
            "No sparks on a grinder.",
            "Motor windings and burnt wire grade as #2. Don't mix brass fittings in — yards dock the whole bucket."
        ),
        MetalCategory(
            "#1 Insulated Wire", "Copper", "$2.55/lb", 2.55,
            "$GA_INDEX (2 reporting yards)", GA_DATE,
            R.drawable.metal_insulated_wire,
            "Thick insulated copper wire with a high copper recovery — heavy building wire, welding cable, " +
                "battery cable. The yard pays by the pound with insulation on, based on how much copper is inside. " +
                "Thicker wire and thinner insulation pay more.",
            "Not magnetic — a magnet will not stick to the copper (steel-armored cable is the exception).",
            "No sparks from the copper; don't grind insulated wire.",
            "Weigh a short piece, strip it, and weigh the copper — if recovery is high, stripping to bare bright may pay more."
        ),
        MetalCategory(
            "#2 Insulated Wire", "Copper", "≈$1.25–1.75/lb typical", 1.50,
            TYPICAL, "Dec 2026",
            R.drawable.metal_insulated_wire_2,
            "Thin insulated wire: extension cords, appliance cords, Christmas lights, computer and phone wire, " +
                "wiring harness. Low copper recovery — a lot of the weight is plastic — so it pays much less per pound than #1 insulated.",
            "Not magnetic, unless it's steel-armored or has steel plugs mixed in.",
            "No sparks from the copper.",
            "Cut plugs and ends off; yards dock for them. Christmas lights pay the least of all — some yards barely want them."
        ),
        MetalCategory(
            "Sheet Aluminum", "Aluminum", "$0.55/lb", 0.55,
            "$GA_INDEX, clean aluminum sheet (2 reporting yards)", GA_DATE,
            R.drawable.metal_aluminum_sheet,
            "Flat aluminum: siding, roofing, gutters, sheet, extrusion trim, pots and pans. Clean sheet pays " +
                "this grade; painted siding and dirty sheet pay less. Aluminum is light for its size — about a " +
                "third the weight of steel.",
            "Not magnetic — a magnet will not stick.",
            "No sparks when you grind it — aluminum does not spark. It is not magnetic and it is usually light.",
            "Remove steel screws, nails and caulk. A magnet sweep over the pile finds steel hiding in aluminum fast."
        ),
        MetalCategory(
            "Cast Aluminum", "Aluminum", "$0.55/lb", 0.55,
            "$GA_INDEX (1 reporting yard)", GA_DATE,
            R.drawable.metal_aluminum_cast,
            "Aluminum poured into a mold: intake manifolds, transmission cases, bell housings, lawn mower decks, " +
                "grill bodies. Rough, grainy texture and thicker walls than sheet. Steel inserts, bolts and bearings " +
                "left in it get it docked or downgraded to irony aluminum.",
            "Not magnetic — a magnet will not stick to the aluminum itself.",
            "No sparks when you grind it.",
            "Knock out steel bearing races and pull bolts. Cast pieces with steel still in them can drop to a fraction of the price."
        ),
        MetalCategory(
            "Aluminum Cans", "Aluminum", "$0.65/lb", 0.65,
            "$GA_INDEX (2 reporting yards)", GA_DATE,
            R.drawable.metal_aluminum_cans,
            "Beverage cans only — soda and beer cans. Clean and dry pays best; cans full of dirt, liquid or " +
                "cigarette butts get docked. About 30 cans make a pound, so it takes a lot of cans to make real money.",
            "Not magnetic — a magnet will not stick (steel cans will, and yards reject them).",
            "No sparks when you grind it.",
            "Crush cans to fit more in the truck, but keep them dry and keep steel food cans out."
        ),
        MetalCategory(
            "Aluminum Wheels", "Aluminum", "$1.05/lb", 1.05,
            "$GA_INDEX, clean auto wheels (1 reporting yard)", GA_DATE,
            R.drawable.metal_aluminum_wheel,
            "Clean aluminum alloy car and truck rims with no tire, no steel weights and no chrome plating. " +
                "Chrome and clad wheels pay much less. One clean wheel is usually 15–25 lb, so each one is real money.",
            "Not magnetic — a magnet will not stick to a true aluminum wheel. If it sticks, it's steel and pays steel price.",
            "No sparks when you grind it.",
            "Always magnet-test rims before buying or hauling — steel wheels painted silver fool a lot of people."
        ),
        MetalCategory(
            "Aluminum Radiator", "Aluminum", "≈$0.40–0.55/lb typical", 0.50,
            TYPICAL, "Dec 2026",
            R.drawable.metal_aluminum_radiator,
            "All-aluminum car radiator: aluminum core and aluminum tanks, no copper. Modern cars mostly use " +
                "these, often with plastic tanks — plastic tanks pay less or must be removed. Much lighter than a " +
                "copper/brass radiator of the same size.",
            "Not magnetic — a magnet will not stick.",
            "No sparks when you grind it.",
            "If the tubes where hoses connect are copper-colored, it's not all-aluminum — check for the copper/aluminum grade instead."
        ),
        MetalCategory(
            "Copper/Aluminum Radiator", "Aluminum", "$1.88/lb", 1.88,
            "$GA_INDEX, aluminum copper radiators / ACR (2 reporting yards)", GA_DATE,
            R.drawable.metal_radiator_acr,
            "Copper tubes running through aluminum fins — AC condenser and evaporator coils from cars, window " +
                "units and central AC. The copper tube ends give it away. Clean coils with steel end plates removed " +
                "pay this grade; dirty or irony coils pay less.",
            "Not magnetic — neither the copper nor the aluminum sticks. Steel end plates do.",
            "No sparks when you grind it.",
            "Cut steel end plates and brackets off the coil. Sell coils whole — separating fins from tube usually pays less than the whole-coil price."
        ),
        MetalCategory(
            "Yellow Brass", "Brass", "$2.98/lb", 2.98,
            "$GA_INDEX, yellow brass solids (2 reporting yards)", GA_DATE,
            R.drawable.metal_brass_yellow,
            "Golden-yellow brass: faucets, valves, fittings, keys, plumbing hardware. Clean solids pay this " +
                "grade. Steel screws, plastic handles and rubber washers left on get it docked. Brass is heavy " +
                "for its size, close to copper weight.",
            "Not magnetic — a magnet will not stick to brass. If it sticks, it's plated steel.",
            "No sparks, or only a few dull ones, when you grind it.",
            "Magnet-test every faucet — cheap ones are chrome-plated zinc or steel and worth almost nothing."
        ),
        MetalCategory(
            "Red Brass", "Brass", "$3.90/lb", 3.90,
            "$GA_INDEX (1 reporting yard)", GA_DATE,
            R.drawable.metal_brass_red,
            "Reddish, copper-colored brass with more copper in it: older valves, water meters, sprinkler heads, " +
                "some fittings. Pays more than yellow brass because of the higher copper content. The red color is " +
                "the giveaway — grind a spot if you're not sure.",
            "Not magnetic — a magnet will not stick.",
            "No sparks when you grind it; the fresh grind shows red.",
            "Keep red and yellow brass in separate buckets — mixing them pays the yellow price for everything."
        ),
        MetalCategory(
            "Copper/Brass Radiator", "Brass", "$2.83/lb", 2.83,
            "$GA_INDEX, clean copper & brass radiators (2 reporting yards)", GA_DATE,
            R.drawable.metal_radiator_copper_brass,
            "Old-style radiator: copper core with brass tanks, from older cars and trucks. Heavy for its size. " +
                "Clean means no steel brackets, no plastic, drained. Irony (steel still attached) pays far less — " +
                "about $1.75/lb on the Georgia index.",
            "Not magnetic — a magnet will not stick to the copper or brass. Steel brackets do.",
            "No sparks when you grind it.",
            "Drain it and cut steel brackets off before you go. A magnet sweep tells you if steel is hiding on it."
        ),
        MetalCategory(
            "#1 Steel / Heavy Melt", "Steel", "$0.10/lb · $200/ton", 0.10,
            "$GA_INDEX, #1 prepared steel HMS (1 reporting yard)", GA_DATE,
            R.drawable.metal_steel_heavy,
            "Thick, heavy steel: I-beams, plate, structural steel, heavy equipment parts, railroad-type steel. " +
                "\"Prepared\" means cut to about 3 feet or under so the mill can handle it. Thick steel pays the " +
                "best of the steel grades, but it's still pennies a pound — weight is where the money is.",
            "Magnetic — a magnet sticks hard.",
            "Sparks when you grind it — a shower of orange sparks. That's how you tell steel from stainless and aluminum.",
            "Cut long pieces down if you can; unprepared long steel pays less per pound."
        ),
        MetalCategory(
            "Light Iron / Sheet Iron", "Steel", "≈$0.05–0.08/lb typical", 0.06,
            "Georgia unprepared steel $0.08/lb, $GA_INDEX; light iron usually pays at or below that", GA_DATE,
            R.drawable.metal_light_iron,
            "Thin steel: appliance shells, car body panels, ductwork, roofing tin, washers, dryers, water " +
                "heaters, whole appliances. The lowest steel grade because it's thin, painted and bulky. Whole " +
                "fridges and AC units sold as-is usually pay this rate.",
            "Magnetic — a magnet sticks.",
            "Sparks when you grind it, though thin sheet sparks less than heavy steel.",
            "Pull the copper, motors and compressors out of appliances first — those parts are worth far more than the shell."
        ),
        MetalCategory(
            "Cast Iron", "Steel", "≈$0.07–0.10/lb typical", 0.08,
            TYPICAL, "Dec 2026",
            R.drawable.metal_cast_iron,
            "Iron poured into a mold: brake rotors and drums, engine blocks, cast pipe, manhole covers, wood " +
                "stoves. Very heavy, brittle — it breaks instead of bending. Clean rotors and drums often pay a " +
                "little better than mixed cast.",
            "Magnetic — a magnet sticks hard.",
            "Short, dull red sparks when you grind it — fewer and darker than steel sparks.",
            "Cast iron shatters if dropped — watch your feet. Keep rotors separate; some yards pay a rotor premium."
        ),
        MetalCategory(
            "Stainless Steel", "Stainless", "$0.25/lb", 0.25,
            "ScrapMonster Georgia average", "Nov 29, 2026",
            R.drawable.metal_stainless,
            "Silver steel that doesn't rust: kitchen sinks, restaurant equipment, some exhaust, dairy and food " +
                "equipment. Grade matters — 304 is common, 316 pays more, cheap 430 pays less. This Georgia " +
                "average is for mixed/common stainless; clean 304 often pays more nationally.",
            "Usually not magnetic or only weakly — 304 barely pulls a magnet, especially on flat sheet. Cheap 430 stainless sticks. Weak pull plus no rust usually means stainless.",
            "Few or no sparks when you grind it — that's how you tell it from regular steel, which throws a shower of sparks.",
            "Grind test plus magnet test together: no spark shower and weak magnet pull means stainless, not steel."
        ),
        MetalCategory(
            "Electric Motors", "Other", "$0.34/lb", 0.34,
            "$GA_INDEX, copper electric motors (1 reporting yard)", GA_DATE,
            R.drawable.metal_electric_motor,
            "Whole electric motors sold as-is: fan motors, blower motors, pump motors, washer motors. The price " +
                "is for the copper windings inside. Copper-wound motors pay this grade; aluminum-wound motors pay " +
                "much less — scratch a winding: copper color is copper, silver is aluminum.",
            "The steel case and core are magnetic; the copper windings are not.",
            "Steel parts spark; copper windings do not.",
            "Copper is only about 6–12% of a motor's weight. Small motors usually pay better whole than stripped."
        ),
        MetalCategory(
            "Sealed Units", "Other", "$0.25/lb", 0.25,
            "$GA_INDEX, sealed unit compressors (1 reporting yard)", GA_DATE,
            R.drawable.metal_sealed_unit,
            "The black round compressor out of a fridge, freezer or AC — a motor sealed inside a steel shell. " +
                "Sold whole by the pound. Inside is 1–2 lb of copper windings in most older units; some newer " +
                "budget units are aluminum-wound and worth less stripped.",
            "The steel shell is magnetic; the copper inside is not.",
            "The steel shell sparks when cut; copper windings do not.",
            "Refrigerant must be legally recovered before cutting one open — never vent it. Cutting pays only if the windings are copper."
        ),
        MetalCategory(
            "Alternators & Starters", "Other", "≈$0.40–0.60/lb typical", 0.50,
            TYPICAL, "Dec 2026",
            R.drawable.metal_alternator_starter,
            "Whole car alternators and starter motors. They pay better per pound than regular motors because " +
                "they're richer in copper — roughly 10–16% copper, plus an aluminum housing on alternators. " +
                "Aluminum-nose starters pay a little more than steel-nose.",
            "Steel parts are magnetic; the aluminum housing and copper windings are not.",
            "Steel parts spark; copper and aluminum do not.",
            "Weigh them — yards pay by the pound, and a heavy truck alternator is worth a lot more than a small car one."
        ),
        MetalCategory(
            "Lead", "Other", "$0.25/lb", 0.25,
            "ScrapMonster Georgia average; clean soft lead often pays more", "Nov 29, 2026",
            R.drawable.metal_lead,
            "Soft, dull gray and very heavy: lead pipe, sheet lead, roofing lead, wheel weights, range lead. " +
                "Clean soft lead pays best; wheel weights pay the least because of the steel clips. Lead is soft " +
                "enough to scratch with a fingernail and cuts easily.",
            "Not magnetic — a magnet will not stick.",
            "No sparks when you grind it — and don't breathe the dust.",
            "Wash your hands after handling lead, every time. Keep it separate from other metals."
        ),
        MetalCategory(
            "Lead-Acid Batteries", "Other", "≈$0.16–0.25/lb typical", 0.20,
            "priceofscrapmetals.com Georgia page $0.16/lb Dec 11, 2026; many yards pay per battery instead",
            "Dec 11, 2026",
            R.drawable.metal_battery,
            "Car, truck and equipment batteries. Yards pay by the pound or a flat price each — commonly about " +
                "$6–10 for a car battery. Cracked or leaking batteries may pay less or be refused. Georgia law: " +
                "batteries are paid by check or voucher, not cash.",
            "Not magnetic — a magnet will not stick (the lead inside isn't magnetic).",
            "Never grind or cut a battery — acid inside.",
            "Keep batteries upright so acid doesn't spill, and never stack anything heavy on top of them."
        ),
        MetalCategory(
            "Catalytic Converters", "Other", "Varies — get it quoted", null,
            "Price depends on the serial number and precious-metal content", "Dec 2026",
            R.drawable.metal_catalytic_converter,
            "The canister in the exhaust with platinum, palladium and rhodium inside. Value varies hugely by " +
                "the serial number stamped on the shell — from about $20 for small aftermarket units to $300+ " +
                "for large OEM truck converters. Aftermarket or gutted converters are worth very little.",
            "The steel shell is magnetic; the honeycomb inside is not.",
            "The shell sparks when cut — but cutting one open usually destroys its value. Sell it whole.",
            "Get the serial number off the shell and get quotes from dedicated cat buyers, not the regular yard. Georgia law: paid by check, not cash, and you must show ID and proof it's yours."
        )
    )

    fun byFamily(family: String): List<MetalCategory> =
        if (family == "All") categories else categories.filter { it.family == family }

    fun byName(name: String): MetalCategory? = categories.firstOrNull { it.name == name }

    fun priceOf(name: String): Double? = byName(name)?.pricePerLb
}

/**
 * Whole-vs-separated value breakdown for common scrap items.
 *
 * Weights and metal content are typical estimates from published teardown
 * figures — every unit varies. Values are computed from the category prices
 * in [MetalGuide], so they carry the same sources and dates. Processing
 * times are typical averages for someone with basic tools; the effective
 * hourly wage is the extra money from separating divided by that time.
 */
data class ItemPart(
    val label: String,
    /** Pounds of this part in a typical unit. */
    val weightLb: Double,
    /** MetalGuide category name that prices this part. */
    val categoryName: String
)

data class ScrapItem(
    val name: String,
    val thumb: Int,
    val typicalWeightLb: Double,
    /** What the whole unit sells as, e.g. "Alternators & Starters rate". */
    val wholeLabel: String,
    val wholePricePerLb: Double,
    val parts: List<ItemPart>,
    /** Typical minutes to separate the item. */
    val processMinutes: Int,
    val effortNote: String
) {
    fun wholeValue(weightLb: Double): Double = weightLb * wholePricePerLb

    /** Gross total separated — the max the item's metals bring sold apart. */
    fun separatedValue(weightLb: Double): Double {
        val scale = if (typicalWeightLb > 0) weightLb / typicalWeightLb else 1.0
        return parts.sumOf { part ->
            part.weightLb * scale * (MetalGuide.priceOf(part.categoryName) ?: 0.0)
        }
    }
}

object ItemValues {
    val items = listOf(
        ScrapItem(
            "Alternator", R.drawable.metal_alternator_starter, 13.0,
            "Alternators & Starters rate", 0.50,
            listOf(
                ItemPart("Copper windings", 2.0, "Copper #2"),
                ItemPart("Aluminum housing", 4.5, "Cast Aluminum"),
                ItemPart("Steel rotor & shaft", 5.5, "Light Iron / Sheet Iron")
            ),
            25,
            "Moderate teardown: unbolt the case halves, pull the stator and rotor, cut the windings out. " +
                "Copper runs roughly 10–16% of the weight. Bigger truck alternators hold more copper."
        ),
        ScrapItem(
            "Starter", R.drawable.metal_alternator_starter, 10.0,
            "Alternators & Starters rate", 0.50,
            listOf(
                ItemPart("Copper windings", 1.5, "Copper #2"),
                ItemPart("Aluminum nose", 2.0, "Cast Aluminum"),
                ItemPart("Steel body & gears", 6.0, "Light Iron / Sheet Iron")
            ),
            20,
            "Moderate teardown: split the case, pull the armature, cut the field windings out. " +
                "Gear-reduction starters hold less copper than old direct-drive ones."
        ),
        ScrapItem(
            "Sealed Unit (fridge compressor)", R.drawable.metal_sealed_unit, 25.0,
            "Sealed Units rate (Georgia index)", 0.25,
            listOf(
                ItemPart("Copper windings", 1.5, "Copper #2"),
                ItemPart("Steel shell & core", 22.0, "Cast Iron")
            ),
            15,
            "Cut the shell open with a grinder or saw and pull the motor out. Refrigerant must be legally " +
                "recovered first — never vent it. Scratch a winding before you cut: silver means aluminum-wound, " +
                "and those are not worth opening."
        ),
        ScrapItem(
            "Electric Motor", R.drawable.metal_electric_motor, 20.0,
            "Electric Motors rate (Georgia index)", 0.34,
            listOf(
                ItemPart("Copper windings", 1.6, "Copper #2"),
                ItemPart("Aluminum end bells", 1.0, "Cast Aluminum"),
                ItemPart("Steel core & case", 16.5, "Light Iron / Sheet Iron")
            ),
            25,
            "Cut one end of the windings and pull them out of the steel core — slow work. Copper is only " +
                "about 6–12% of the weight, so small motors usually pay better sold whole."
        ),
        ScrapItem(
            "Washing Machine Motor", R.drawable.metal_electric_motor, 18.0,
            "Electric Motors rate (Georgia index)", 0.34,
            listOf(
                ItemPart("Copper windings", 1.8, "Copper #2"),
                ItemPart("Aluminum parts", 0.5, "Cast Aluminum"),
                ItemPart("Steel core & case", 15.0, "Light Iron / Sheet Iron")
            ),
            20,
            "Same job as any motor: cut and pull the windings. Many newer washer motors are aluminum-wound — " +
                "scratch-test a winding first; silver means sell it whole."
        ),
        ScrapItem(
            "Refrigerator (whole)", R.drawable.item_refrigerator, 190.0,
            "Light Iron / breakage rate", 0.06,
            listOf(
                ItemPart("Sealed unit, sold whole", 25.0, "Sealed Units"),
                ItemPart("Copper tube & coils", 2.5, "Copper #2"),
                ItemPart("Aluminum shelves & parts", 5.0, "Sheet Aluminum"),
                ItemPart("Steel shell", 150.0, "Light Iron / Sheet Iron")
            ),
            50,
            "Pull the compressor, coils and copper lines, then the shell goes as light iron. Refrigerant must " +
                "be legally recovered first — many yards want proof before they take a fridge at all."
        ),
        ScrapItem(
            "Window AC Unit", R.drawable.item_window_ac, 60.0,
            "Light Iron / breakage rate", 0.06,
            listOf(
                ItemPart("Compressor, sold whole", 30.0, "Sealed Units"),
                ItemPart("Copper/aluminum coils", 12.0, "Copper/Aluminum Radiator"),
                ItemPart("Copper tube & wire", 1.5, "Copper #2"),
                ItemPart("Steel case", 15.0, "Light Iron / Sheet Iron")
            ),
            30,
            "The coils and compressor are where the money is. Refrigerant must be legally recovered before " +
                "cutting lines — never vent it. Bigger units hold more coil and a heavier compressor."
        ),
        ScrapItem(
            "Central AC Condenser", R.drawable.item_condenser, 150.0,
            "Light Iron / breakage rate", 0.06,
            listOf(
                ItemPart("Compressor, sold whole", 40.0, "Sealed Units"),
                ItemPart("Copper/aluminum coil", 45.0, "Copper/Aluminum Radiator"),
                ItemPart("Copper tube & wire", 3.0, "Copper #2"),
                ItemPart("Steel cabinet", 55.0, "Light Iron / Sheet Iron")
            ),
            45,
            "The coil is the prize — cut steel end plates off it. Refrigerant must be legally recovered first. " +
                "All-aluminum coils are worth much less than copper/aluminum coils, so check the tube ends."
        ),
        ScrapItem(
            "Copper/Brass Radiator", R.drawable.metal_radiator_copper_brass, 25.0,
            "Copper/Brass Radiator rate, clean (Georgia index)", 2.83,
            listOf(
                ItemPart("Copper core", 15.0, "Copper #2"),
                ItemPart("Brass tanks", 8.0, "Yellow Brass")
            ),
            15,
            "Cut the brass tanks off the copper core and clean both. Only worth it on a truly clean radiator — " +
                "a dirty or irony one pays far less whole, so cleaning it up matters more than separating it."
        ),
        ScrapItem(
            "Copper/Aluminum Radiator (car)", R.drawable.metal_radiator_acr, 12.0,
            "Copper/Aluminum Radiator rate (Georgia index)", 1.88,
            listOf(
                ItemPart("Copper tube", 4.0, "Copper #2"),
                ItemPart("Aluminum fins & tanks", 7.0, "Sheet Aluminum")
            ),
            20,
            "Separating fins from tube is slow, fiddly work — and the math usually says sell the coil whole. " +
                "The whole-coil price already pays for the copper inside."
        ),
        ScrapItem(
            "Microwave Transformer", R.drawable.item_transformer, 8.0,
            "Copper transformer rate, typical", 0.45,
            listOf(
                ItemPart("Copper windings", 2.0, "Copper #2"),
                ItemPart("Steel core", 5.5, "Light Iron / Sheet Iron")
            ),
            15,
            "Cut the core welds and knock the windings out. Safety: the microwave's capacitor can hold a " +
                "dangerous charge long after unplugging — discharge it properly or leave it alone. Many newer " +
                "transformers are aluminum-wound; scratch-test first."
        )
    )

    fun byName(name: String): ScrapItem? = items.firstOrNull { it.name == name }
}
