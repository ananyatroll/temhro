package com.example.data

object Grade9GeographyNotes {

    fun getGrade9GeographyNotes(): List<SubjectNote> {
        val notesList = mutableListOf<SubjectNote>()
        val subId = "euee_soc_geography"
        var idx = 1

        fun addNote(unit: String, title: String, content: String) {
            notesList.add(
                SubjectNote(
                    id = "g9_geog_note_${idx}",
                    subjectId = subId,
                    unit = unit,
                    title = title,
                    content = content,
                    gradeLevel = "Grade 9"
                )
            )
            idx++
        }

        addNote(
            "Unit 1 - Geological History and Topography of Ethiopia",
            "Meaning, Scope, and Branches of Geography (Section 1.1)",
            """
            • Geography is defined as the scientific study of the Earth's surface, its physical features, climate, resources, and human interactions, originating from the Greek word "geographia" (geo = Earth, graphien = to write).
            • Scope: Encompasses both physical environment (landforms, climate, vegetation, water bodies) and human environment (population, economic activities, settlements, cultural landscapes).
            • Branches: Physical Geography (geomorphology, climatology, hydrology, biogeography) and Human Geography (population geography, economic geography, urban geography, political geography).
            """.trimIndent()
        )

        addNote(
            "Unit 1 - Geological History and Topography of Ethiopia",
            "Location, Size, and Shape of Ethiopia (Section 1.2)",
            """
            • Absolute Location: Extends between 3°N to 15°N latitude and 33°E to 48°E longitude.
            • Relative Location: Bounded by Eritrea to N/NE, Djibouti & Somalia to E/SE, Kenya to S, Sudan & South Sudan to W/NW.
            • Size & Shape: Area approx. 1,100,000 km², 10th largest in Africa. Compact shape with peripheral projections.
            """.trimIndent()
        )

        addNote(
            "Unit 1 - Geological History and Topography of Ethiopia",
            "Geological History of Ethiopia (Section 1.3)",
            """
            • Precambrian Era: Formation of basement complex (earliest crystalline rocks, gneisses, schists).
            • Mesozoic Era: Ingress and regression of the sea leading to sedimentary layers (Adigrat sandstone, limestone, gypsum).
            • Cenozoic Era: Massive volcanic activity (trap series lava flows), Rift Valley faulting, and quaternary depositions.
            """.trimIndent()
        )

        addNote(
            "Unit 2 - Climate of Ethiopia",
            "Weather, Climate, and Controls (Section 2.1)",
            """
            • Weather is short-term atmospheric state; Climate is long-term average over 30+ years.
            • Controls in Ethiopia: Latitude, altitude (creating Dega, Weyna Dega, Kolla, Wurch zones), distance from sea, and ITCZ migration.
            
            • Topics covered: Weather, Climate, and Controls (Section 2.1) • Seasons and Rainfall Regions (Section 2.2)
            • Weather is the state of the air for a short time, such as this afternoon in Hawassa. It includes temperature, rainfall, wind, cloud, and humidity.
            • Climate is the average weather pattern of a place over a long time, usually 30 years or more. Saying Addis Ababa has a mild highland climate is a climate statement.
            """.trimIndent()
        )

        addNote(
            "Unit 2 - Climate of Ethiopia",
            "Seasons and Rainfall Regions (Section 2.2)",
            """
            • Kiremt (June–August): Main summer rainy season.
            • Belg (February–May): Small spring rainy season.
            • Bega (October–January): Dry winter season.
            
            • Topics covered: Weather, Climate, and Controls (Section 2.1) • Seasons and Rainfall Regions (Section 2.2)
            • Weather is the state of the air for a short time, such as this afternoon in Hawassa. It includes temperature, rainfall, wind, cloud, and humidity.
            • Climate is the average weather pattern of a place over a long time, usually 30 years or more. Saying Addis Ababa has a mild highland climate is a climate statement.
            """.trimIndent()
        )

        addNote(
            "Unit 3 - Natural Resource Base of Ethiopia",
            "Water Resources, Soils, and Vegetation (Sections 3.1 - 3.3)",
            """
            • "Water Tower of East Africa": Abay (Blue Nile), Baro-Akobo, Omo-Gibe, Awash, Wabi-Shebelle, Genale, plus Rift Valley lakes (Tana, Abaya, Chamo, Ziway).
            • Soils: Nitosols, Vertisols (black clay), Cambisols, Regosols.
            • Vegetation & Wildlife: Endemic species like Gelada baboon, Ethiopian wolf, Mountain Nyala.
            """.trimIndent()
        )

        addNote(
            "Unit 4 - Population and Demographic Characteristics of Ethiopia",
            "Population Dynamics and Distribution (Sections 4.1 - 4.3)",
            """
            • Rapid growth with high birth rates and young demographic structure.
            • Uneven distribution: Dense in central/western highlands; sparse in lowlands.
            
            • Topics covered: Population Dynamics and Distribution (Sections 4.1 - 4.3)
            • Population means the number of people living in an area. Ethiopia has well over 120 million people and is the second most populous country in Africa after Nigeria.
            • Population grows when births are more than deaths, and when more people move in than move out.
            """.trimIndent()
        )

        addNote(
            "Unit 5 - Major Economic and Cultural Activities in Ethiopia",
            "Agriculture, Industry, Trade, and Transport (Sections 5.1 - 5.5)",
            """
            • Agriculture: Backbone of economy, subsistence crop cultivation, pastoralism, and cash crops (coffee, oilseeds, khat).
            • Infrastructure: Road networks, Ethiopian railway, Ethiopian Airlines as regional hub.
            
            • Topics covered: Agriculture, Industry, Trade, and Transport (Sections 5.1 - 5.5)
            • Economic activities are the ways people earn a living and produce goods and services. Primary activities take things from nature, such as farming, herding, fishing, and mining. Secondary activities make goods in factories. Tertiary activities provide services, such as trade, transport, teaching, and health care.
            • Agriculture is the backbone of the Ethiopian economy. It employs most workers and earns much of the export income.
            """.trimIndent()
        )

        
        addNote(
            "Unit 6 - Human - Natural Environment Interactions in Ethiopia",
            "Human Environment Relationship, Population and Resources (Sections 6.1 to 6.5)",
            """
            - People depend on the environment and also change it. Optimum population uses resources best; over population strains resources and services; under population leaves resources unused.
            - Rapid population growth pressures land, food, water, housing, schools, jobs and the environment. Carrying capacity and sustainable resource use protect future generations.
            - Highland and lowland areas exchange grain, livestock, labour and services. Deforestation, erosion and urban waste need soil and water conservation.
            """.trimIndent()
        )

        addNote(
            "Unit 7 - Contemporary Geographic Issues and Public Concerns in Ethiopia",
            "Natural Resource Degradation and the Green Legacy (Sections 7.1 and 7.2)",
            """
            - Degradation is decline of land, water, forest and soil from overgrazing, deforestation, poor farming and erosion; effects include lower yields, water shortage, flooding and poverty. Desertification threatens dry lands.
            - Conservation: terraces, bunds, agroforestry, afforestation, reforestation, watershed management and protected areas.
            - The Ethiopian Green Legacy movement plants billions of seedlings; survival needs watering, fencing and community care.
            """.trimIndent()
        )

        addNote(
            "Unit 8 - Geographic Inquiry Skills and Techniques",
            "Maps, Scale, Position, Sketching and Interpretation (Sections 8.1 to 8.5)",
            """
            - Map components: title, scale, legend, north arrow, frame and source. Scale converts map distance to ground distance (1 cm at 1:50,000 = 0.5 km); linear scales measure directly.
            - Position uses latitude, longitude, grid and compass direction. Symbols and contour lines show features and relief.
            - Sketch maps simplify main features. Interpret maps and graphs for patterns and trends. Geographic inquiry: ask, collect field data, analyse, conclude, present.
            """.trimIndent()
        )

        return notesList
    }
}
