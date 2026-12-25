package com.example.data

// Generated from Temhro Grade 10 English materials aligned to the official Ministry of Education textbook.
object Grade10EnglishNotes {

    fun getGrade10EnglishNotes(): List<SubjectNote> {
        val notesList = mutableListOf<SubjectNote>()
        val subId = "euee_nat_english"
        var idx = 1

        fun addNote(unit: String, title: String, content: String) {
            notesList.add(
                SubjectNote(
                    id = "g10_eng_note_${idx}",
                    subjectId = subId,
                    unit = unit,
                    title = title,
                    content = content,
                    gradeLevel = "Grade 10"
                )
            )
            idx++
        }

        addNote(
            "Unit 1: Population Growth — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 1: Population Growth — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "**Key vocabulary**\n- **population** — all the people living in a place\n- **density** — how many people live in one area; high density means many people in a small space\n- **urbanisation** — more and more people moving to live in towns and cities\n- **birth rate** — the number of babies born in a place in one year\n- **migration** — moving from one place to another to live or work\n- **resource** — something useful, like water, land, food, or money\n- **overcrowded** — having too many people in a small space\n- **census** — an official count of all the people in a country\n\n**Grammar: quantifiers and comparisons**\nUse **many** and **few** with countable nouns: *many people, few jobs*. Use **much** and **little** with uncountable nouns: *much water, little land*. Use **more ... than** to compare two things, and **the most** for the highest in a group.\n\nExamples:\n- Addis Ababa has **many** people, but it has **little** empty land.\n- There are **more** students in this class **than** in that class.\n- This is **the most** crowded market in the town.\n\n**Listening, reading, and writing tip**\nIn listening, listen for numbers first: years, percentages, and totals. In reading, find the topic sentence of each paragraph. In writing, state one main idea per paragraph and support it with a number or example."
        )

        addNote(
            "Unit 2: Travel Behaviors — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 2: Travel Behaviors — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "**Key vocabulary**\n- **travelogue** — a written or spoken account of a journey\n- **itinerary** — a plan of where you will go and when\n- **destination** — the place you are travelling to\n- **accommodation** — a place to stay, like a hotel or guest house\n- **souvenir** — a small object you buy to remember a place\n- **depart** — to leave a place\n- **luggage** — bags and suitcases you carry when travelling\n- **journey** — travelling from one place to another, especially a long trip\n\n**Grammar: narrative tenses**\nUse the **past simple** for finished actions in a story: *We arrived at noon.* Use the **past continuous** (was/were + verb-ing) for a longer action in progress: *The sun was shining.* Use the **past perfect** (had + past participle) for an action that happened before another past action: *We had eaten before the bus left.*\n\nExamples:\n- While we **were walking** to the church, it **started** to rain.\n- By the time we reached Lalibela, the guide **had already booked** our rooms.\n\n**Reading and writing tip**\nA good travelogue moves in time order and uses the senses: what you saw, heard, smelled, and felt. Use linking words such as *first, then, after that,* and *finally*."
        )

        addNote(
            "Unit 3: Punctuality — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 3: Punctuality — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "**Key vocabulary**\n- **punctual** — arriving or doing something at the agreed time\n- **deadline** — the last time by which something must be finished\n- **schedule** — a plan of times for activities\n- **delay** — a period when something is late\n- **priority** — the most important thing to do first\n- **procrastinate** — to delay doing something you should do now\n- **appointment** — an arranged meeting at a fixed time\n- **efficient** — working well without wasting time or energy\n\n**Grammar: modals of obligation**\nUse **must** and **have to** for strong obligation: *You must submit the work today.* Use **should** and **ought to** for advice: *You should plan your week.* Use **mustn't** for prohibition: *You mustn't be late for the exam.* Use **don't have to** when something is not necessary: *You don't have to come early; ten o'clock is fine.*\n\nExamples:\n- Students **must** arrive before the bell.\n- You **should** write your priorities in a notebook.\n- We **don't have to** finish everything tonight.\n\n**Reading and writing tip**\nWhen you write about time management, give a real example from your own day. A plan with times is stronger than general advice like \"work hard.\""
        )

        addNote(
            "Unit 4: Tourist Attractions — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 4: Tourist Attractions — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "- Ethiopia has historic, cultural and natural attractions: Lalibela rock hewn churches, Axum stelae, Gondar castles, Harar old town, Simien and Bale Mountains, Danakil Depression and Lake Tana.\n- Key language: describing places, giving directions and recommendations, and using adjectives for scenery, heritage and hospitality.\n- Grammar focus: present simple for facts, comparatives and superlatives for comparing attractions, and modal verbs for advice to visitors.\n- Writing focus: a descriptive paragraph or brochure text about a tourist destination, with a clear topic sentence and supporting details.\n- Responsible tourism protects heritage and wildlife, respects local culture, and supports local guides, craft makers and accommodation providers."
        )

        addNote(
            "Unit 5: Honey Processing — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 5: Honey Processing — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "- Beekeeping produces honey, beeswax and income. A colony has one queen, many worker bees and some drones. Workers collect nectar and pollen from flowers.\n- Processing steps: harvest combs, calm bees with smoke, extract honey, filter it, let it settle, then package and label jars with weight, date and producer.\n- Pure honey should not be adulterated with sugar syrup or water. Clean equipment, dry containers and proper storage protect quality.\n- Key language: sequence words (first, then, next, finally), passive voice for processes, and vocabulary of quality, markets and cooperatives.\n- Writing focus: instructions or a process description explaining how honey is processed and sold."
        )

        addNote(
            "Unit 6: Migration — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 6: Migration — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "- **Migration** is movement of people to live in another place. Push factors include unemployment, drought and conflict; pull factors include jobs, education and safety.\n- Internal migration is within a country, often rural to urban. International migration crosses borders; immigrants enter a country and emigrants leave it.\n- Refugees flee danger and may seek asylum. Migrants may send remittances home, but countries can lose skilled people through brain drain.\n- Key language: causes and effects (because, therefore, as a result), present perfect for experiences, and vocabulary of visas, passports and citizenship.\n- Writing focus: an essay or letter discussing advantages and disadvantages of migration and how newcomers integrate."
        )

        addNote(
            "Unit 7: Branding Ethiopia and National Identity — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 7: Branding Ethiopia and National Identity — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "- **National identity** is the shared sense of belonging built from history, languages, cultures, flag, anthem and values such as unity in diversity.\n- **Branding** a country means presenting a clear, positive image, for example Ethiopia as the origin of coffee and a land of ancient heritage.\n- Promotion uses slogans, logos, media campaigns, festivals and quality exports. A good reputation must match real quality and hospitality.\n- Key language: persuasive language, slogans, adjectives of pride and uniqueness, and present simple for general truths.\n- Writing focus: a slogan, poster text or persuasive paragraph promoting Ethiopia to visitors or buyers."
        )

        addNote(
            "Unit 8: The Healing Power of Plants — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 8: The Healing Power of Plants — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "- Many plants have medicinal uses. Moringa leaves are nutritious, aloe gel soothes skin, ginger helps digestion, and garlic is used in food and traditional remedies.\n- Traditional healers use leaves, roots, bark and seeds. Dosage matters: a helpful plant can have side effects if used wrongly or in excess.\n- Scientific evidence should test traditional claims for safety and effectiveness before a remedy is promoted as medicine.\n- Key language: vocabulary of illness, treatment and evidence; modal verbs for advice and warning; reported speech for what healers say.\n- Writing focus: an informative text about a medicinal plant, its uses, preparation, benefits and cautions. Medicinal plants must be conserved."
        )

        addNote(
            "Unit 9: Multilingualism — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 9: Multilingualism — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "- Ethiopia is multilingual, with many mother tongues and languages used in education, media and government. A bilingual person speaks two languages; a multilingual person speaks several.\n- Mother tongue learning supports early education and cultural identity, while additional languages open opportunities for study, work and global communication.\n- Endangered languages need documentation, teaching materials and media use so they are not lost. Sign language is also a full language.\n- Key language: vocabulary of fluency, translation, dialect, script and literacy; comparatives for discussing language learning.\n- Writing focus: an opinion essay on advantages of multilingualism and protecting minority languages."
        )

        addNote(
            "Unit 10: Digital Vs Satellite Television — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "Unit 10: Digital Vs Satellite Television — Listening, Speaking, Reading, Vocabulary, Grammar and Writing",
            "- Digital television sends pictures and sound as coded electronic signals, giving clearer quality and more channels than analogue.\n- Satellite television uses a dish and decoder to receive signals relayed by a satellite, reaching rural areas without cable, but usually needs subscription payment.\n- Digital terrestrial television uses ground transmitters and an antenna. Choice depends on cost, coverage, channel choice and picture quality.\n- Key language: comparing and contrasting (whereas, on the other hand, similarly), technology vocabulary, and future forms for predictions.\n- Writing focus: a comparison essay on digital and satellite television, ending with a justified opinion."
        )

        return notesList
    }
}
