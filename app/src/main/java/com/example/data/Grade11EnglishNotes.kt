package com.example.data

object Grade11EnglishNotes {

    fun getGrade11EnglishNotes(): List<SubjectNote> {
        val notesList = mutableListOf<SubjectNote>()
        val subId = "euee_nat_english"
        var idx = 1

        fun addNote(unit: String, title: String, content: String) {
            notesList.add(
                SubjectNote(
                    id = "g11_eng_note_${idx}",
                    subjectId = subId,
                    unit = unit,
                    title = title,
                    content = content,
                    gradeLevel = "Grade 11"
                )
            )
            idx++
        }

        // Unit 1
        addNote(
            "Unit 1: Environmental Hazards",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 1A - 1F)",
            """
            • Listening Skills (Section 1A): Focuses on listening to lecture notes and audio texts about environmental hazards, conceptualizing environmental conservation, acid deposition, greenhouse gas emissions, and poor waste management.
            • Speaking Skills (Section 1B): Practicing discussions on familiar environmental hazards, identifying causes, consequences, and solutions, and participating in panel discussions with stakeholders (public, media, environmentalists, government) using appropriate expressions.
            • Reading Skills (Section 1C): Applying text attack strategies such as skimming for gist, scanning for specific information, identifying explicitly and implicitly stated information, and answering comprehension questions about environmental protection.
            • Vocabulary Development (Section 1D): Word attack skills, inferring the meanings of vocabulary words based on contextual clues, and expanding environmental terminology.
            • Grammar Skills (Section 1E): Differentiating noun categories, types of sentences in English, correct punctuation marks usage, and clauses of concession (e.g., although, even though, despite).
            • Writing Skills (Section 1F): Summarizing and retelling stories, paragraph organization, and logical presentation of ideas in essays and debates.
            """.trimIndent()
        )

        // Unit 2
        addNote(
            "Unit 2: Civilization",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 2A - 2F)",
            """
            • Listening: Listen for main ideas about how societies developed; note dates, places and inventions in order.
            • Speaking: Express preferences and give reasons: *I prefer ... because ...* Discuss what makes a society civilized.
            • Reading: Summarize texts on civilization and cultural development; separate main points from examples.
            • Vocabulary: civilization, culture, heritage, ancient, empire, dynasty, archaeology, artifact, monument, writing system, settlement, urbanization, trade route, philosophy, literature, architecture, invention, custom, tradition.
            • Grammar — Relative clauses, reported speech, perfect tenses: *who/which/that* describe nouns. Reported speech shifts tense back: *"I am busy" → She said she was busy.* Present perfect: *have/has + past participle*. Past perfect: *had + past participle* for the earlier of two past actions. Watch punctuation in lists and clauses.
            • Writing: Write a narrative about an ancient society or a summary of a civilization text: main points first, examples after.
            """.trimIndent()
        )
        // Unit 3
        addNote(
            "Unit 3: Causes of Road Traffic Accidents",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 3A - 3F)",
            """
            • Listening & Speaking (Sections 4A - 4B): Listening to safety campaigns, traffic police reports, and discussions on road safety, causes of traffic accidents, and preventive measures.
            • Reading Skills (Section 4C): Comprehending statistical reports, news articles, and safety manuals regarding traffic accident analysis.
            • Vocabulary Development (Section 4D): Technical and everyday vocabulary associated with transportation, driving rules, and accident prevention.
            • Grammar Skills (Section 4E): Modal verbs of necessity, prohibition, and advice (must, should, have to, ought to) applied to road safety regulations.
            • Writing Skills (Section 4F): Writing accident reports, safety awareness leaflets, and argumentative essays on enforcing traffic laws.
            """.trimIndent()
        )

        // Unit 4
        addNote(
            "Unit 4: People and Natural Resources",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 4A - 4F)",
            """
            • Listening: Identify main points in talks on resources and conservation; note problems and proposed solutions.
            • Speaking: Give a short presentation on protecting a local resource; discuss conservation in groups.
            • Reading: Summarize expository texts on people and natural resources; find cause and effect links.
            • Vocabulary: natural resource, renewable, non-renewable, conservation, deforestation, overgrazing, soil erosion, water scarcity, biodiversity, habitat, ecosystem, sustainable, consumption, population pressure, fuelwood, charcoal, watershed, wetland, mineral, fossil fuel.
            • Grammar — Purpose clauses, phrasal verbs, prefixes and suffixes: *so that / in order to* show purpose: *We plant trees so that soil is protected.* Phrasal verbs: *run out* (finish), *cut down* (fell), *use up* (consume all). Prefixes: *re-* again (reuse), *over-* too much (overgraze). Suffixes: *-tion* makes nouns (conservation).
            • Writing: Write an expository paragraph: topic sentence, explanation, example, concluding advice.
            """.trimIndent()
        )
        // Unit 5
        addNote(
            "Unit 5: Irrigation",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 5A - 5F)",
            """
            • Listening: Listen for detail in texts on irrigation systems, benefits and problems; note numbers and places.
            • Speaking: Retell a text on an irrigation scheme and predict what will happen next in a story.
            • Reading: Synthesize information from two short texts on irrigation; compare methods and results.
            • Vocabulary: irrigation, canal, dam, reservoir, drip irrigation, sprinkler, furrow, drainage, salinity, waterlogging, crop yield, groundwater, pump, channel, embankment, diversion, scheme, arid, semi-arid.
            • Grammar — Cause and purpose, gerunds, infinitives, participles, articles: *because / since* show cause; *so that* shows purpose. Gerund as subject: *Irrigating crops takes time.* Infinitive after verbs: *want to irrigate*. Participle as adjective: *flowing water*. Articles: *a canal* (first mention), *the canal* (known one).
            • Writing: Write a paragraph explaining an irrigation method: how it works, benefits, problems, conclusion.
            """.trimIndent()
        )
        // Unit 6
        addNote(
            "Unit 6: Global Warming",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 6A - 6F)",
            """
            • Listening & Speaking (Sections 6A - 6B): Listening to scientific lectures on climate change, carbon footprints, melting ice caps, and discussing mitigation strategies.
            • Reading Skills (Section 6C): Reading scientific articles and reports discussing the causes and global consequences of rising atmospheric temperatures.
            • Vocabulary Development (Section 6D): Environmental science and meteorological terminology.
            • Grammar Skills (Section 6E): Future tenses, conditionals, and expressing cause and effect in scientific discourse.
            • Writing Skills (Section 6F): Writing cause-and-effect essays, persuasive letters to policymakers, and summaries of environmental reports.
            """.trimIndent()
        )

        // Unit 7
        addNote(
            "Unit 7: Patriotism",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 7A - 7F)",
            """
            • Listening & Speaking (Sections 7A - 7B): Listening to historical accounts of national heroes, patriotic poems, and discussions on national unity and loyalty.
            • Reading Skills (Section 7C): Reading historical narratives, biographical sketches, and essays on patriotism and nation-building.
            • Vocabulary Development (Section 7D): Sociopolitical vocabulary associated with loyalty, sacrifice, and community service.
            • Grammar Skills (Section 7E): Reported speech (direct and indirect speech) and narrative integration.
            • Writing Skills (Section 7F): Writing biographical profiles, reflective essays on patriotism, and editorial commentaries.
            """.trimIndent()
        )

        // Unit 8
        addNote(
            "Unit 8: Efficiency of Health Services",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 8A - 8F)",
            """
            • Listening & Speaking (Sections 8A - 8B): Listening to health sector reports, patient-doctor consultations, and discussions on healthcare accessibility and quality.
            • Reading Skills (Section 8C): Reading public health articles, medical reports, and policy briefs on healthcare delivery.
            • Vocabulary Development (Section 8D): Medical and healthcare administrative terminology.
            • Grammar Skills (Section 8E): Complex sentence structures, gerunds, and infinitives in professional contexts.
            • Writing Skills (Section 8F): Writing formal letters of complaint, health service evaluation reports, and proposal summaries.
            """.trimIndent()
        )

        // Unit 9
        addNote(
            "Unit 9: Indigenous Conflict Resolution",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 9A - 9F)",
            """
            • Listening & Speaking (Sections 9A - 9B): Listening to discussions on traditional customary legal systems (e.g., Gadaa, Shimgilina, customary arbitration) and peace-building mechanisms.
            • Reading Skills (Section 9C): Analyzing sociological texts on customary laws, reconciliation processes, and community harmony.
            • Vocabulary Development (Section 9D): Legal, anthropological, and mediation terminology.
            • Grammar Skills (Section 9E): Advanced conditional clauses and subjunctive structures in legal/formal discourse.
            • Writing Skills (Section 9F): Writing case studies of customary arbitration, comparative essays on legal systems, and meeting minutes.
            """.trimIndent()
        )

        // Unit 10
        addNote(
            "Unit 10: Artificial Intelligence",
            "Listening, Speaking, Reading, Vocabulary, Grammar, and Writing (Sections 10A - 10F)",
            """
            • Listening & Speaking (Sections 10A - 10B): Listening to technological podcasts, AI applications in education and industry, and discussing ethical implications of automation.
            • Reading Skills (Section 10C): Reading tech articles on machine learning, robotics, algorithms, and future workforce impacts.
            • Vocabulary Development (Section 10D): Computer science, digital, and AI-specific terminology.
            • Grammar Skills (Section 10E): Advanced passive voice, causative verbs, and complex relative clauses in technical writing.
            • Writing Skills (Section 10F): Writing argumentative essays on artificial intelligence ethics, research summaries, and technology reviews.
            """.trimIndent()
        )

        return notesList + notesList.map { it.copy(id = it.id + "_soc", subjectId = "euee_soc_english") }
    }
}