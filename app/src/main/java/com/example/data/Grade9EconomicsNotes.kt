package com.example.data

object Grade9EconomicsNotes {

    fun getGrade9EconomicsNotes(): List<SubjectNote> {
        val notesList = mutableListOf<SubjectNote>()
        val subId = "euee_soc_economics"
        var idx = 1

        fun addNote(unit: String, title: String, content: String) {
            notesList.add(
                SubjectNote(
                    id = "g9_econ_note_${idx}",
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
            "Unit 1 - Introducing Economics",
            "Meaning, Nature, and Branches of Economics (Sections 1.1 - 1.2)",
            """
            • Etymology: Derived from Greek *oikonomia* (management of household).
            • Definition: Social science studying efficient allocation of scarce resources to maximize fulfillment of unlimited human wants.
            • Major Branches:
              - Microeconomics: Focuses on individual decision-making units (households, firms, individual markets).
              - Macroeconomics: Studies economy-wide aggregates (GDP, inflation, unemployment, fiscal/monetary policies).
            • Methodology: Positive (facts, 'what is') vs. Normative (value judgments, 'what ought to be').
            """.trimIndent()
        )

        addNote(
            "Unit 2 - The Basic Economic Problems and Economic Systems",
            "Scarcity, Choice, Opportunity Cost, and Systems (Sections 2.1 - 2.3)",
            """
            • Fundamental Problem: Unlimited wants vs. limited resources (land, labor, capital, entrepreneurship).
            • Opportunity Cost: Value of the next best alternative foregone when a choice is made.
            • Central Questions: What to produce? How to produce? For whom to produce?
            • Economic Systems: Traditional, Command (centrally planned), Market (capitalism), and Mixed economies.
            """.trimIndent()
        )

        addNote(
            "Unit 3 - Economic Resources and Markets",
            "Factors of Production and Market Structures (Sections 3.1 - 3.2)",
            """
            • Factors of Production: Land (rent), Labor (wages), Capital (interest), Entrepreneurship (profit).
            • Market Structures: Perfect Competition, Monopoly, Monopolistic Competition, Oligopoly.
            
            • Factors of production are resources used to produce goods and services. There are four main factors.
            • 1. Land: All natural resources, such as soil, water, forests, minerals, and climate. Its reward is rent.
            • 2. Labour: Human physical and mental effort used in production. Teachers, farmers, drivers, and engineers provide labour. Its reward is wages or salary.
            """.trimIndent()
        )

        addNote(
            "Unit 4 - Introduction to Demand and Supply",
            "Demand, Supply, and Price Determination (Sections 4.1 - 4.3)",
            """
            • Law of Demand: Price and quantity demanded inversely related (downward-sloping curve), ceteris paribus.
            • Law of Supply: Price and quantity supplied directly related (upward-sloping curve), ceteris paribus.
            • Equilibrium: Price where Qd = Qs, eliminating surpluses and shortages.
            """.trimIndent()
        )

        addNote(
            "Unit 5 - Introduction to Production and Cost",
            "Production Function and Costs (Sections 5.1 - 5.2)",
            """
            • Short-Run vs Long-Run: Short-run has at least one fixed input (Law of Diminishing Marginal Returns); Long-run all inputs variable.
            • Costs: Fixed Costs (FC), Variable Costs (VC), Total Cost (TC = FC + VC), Average Cost (AC = TC/Q), Marginal Cost (MC = ΔTC/ΔQ).
            
            • Production is creating goods or services, or adding value to them. A farmer produces wheat. A mill turns wheat into flour. A bakery turns flour into bread. Each step adds value.
            • A production function shows the relationship between inputs and output. Inputs are resources such as labour, land, and machines. Output is the quantity produced.
            • Short run: At least one input is fixed. A bakery may have one oven but can hire more workers.
            """.trimIndent()
        )

        addNote(
            "Unit 6 - Introduction to Money",
            "Definition, Evolution and Functions of Money (Sections 6.1 - 6.3)",
            """
            • Functions of Money: Medium of exchange, unit of account, store of value, standard of deferred payment.
            • Banking: Commercial banks and Central Bank (National Bank of Ethiopia) managing monetary policy and currency regulation.
            
            • Money is anything generally accepted as payment for goods and services and for settling debts. In Ethiopia, the birr is money. Coins, notes, bank deposits, and mobile money can serve as money when people accept them.
            • Barter is direct exchange of goods for goods, such as exchanging maize for salt. Barter has problems:
            • Double coincidence of wants: Each person must want what the other offers.
            """.trimIndent()
        )

        addNote(
            "Unit 7 - Introduction to Macroeconomics",
            "GDP and Macroeconomic Indicators (Sections 7.1 - 7.3)",
            """
            • GDP: Total market value of all final goods and services produced within a country's borders in a given year.
            • Macroeconomic Goals & Problems: Growth, price stability (inflation control), full employment, balance of payments.
            
            • Macroeconomics studies the whole economy. It looks at total output, total employment, general price level, government budget, money supply, and trade with other countries.
            • GDP is the total market value of all final goods and services produced within a country's borders in a given period, usually one year.
            • Final goods: Goods bought by final users. Flour sold to a bakery is intermediate; bread sold to a consumer is final. Counting both would double count.
            """.trimIndent()
        )

        addNote(
            "Unit 8 - Basic Entrepreneurship",
            "Entrepreneurship, Innovation, and Business Creation (Sections 8.1 - 8.6)",
            """
            • Entrepreneur: An innovator who organizes resources, takes risks, and creates new commercial enterprises.
            • Key Traits: Risk tolerance, creativity, leadership, persistence, and financial planning.
            
            • An entrepreneur is a person who identifies a business opportunity, organises resources, takes risk, and creates or runs a business to make profit and serve customers. Example: A young person starts a phone repair shop, buys tools, rents a small place, and serves customers.
            • Entrepreneurship is the process of starting and managing a business, bringing new ideas, and taking calculated risk. It is more than owning a shop. It includes seeing problems and creating solutions people will pay for.
            • Innovation means introducing something new or improving an existing product, service, or method. Examples: A farmer uses drip irrigation to save water. A shop accepts mobile payment. A baker creates a new healthy bread. Innovation helps business compete.
            """.trimIndent()
        )

        
        addNote(
            "Unit 1 - Introducing Economics",
            "Methods of Studying Economics and Decision Making Units (Sections 1.3 and 1.4)",
            """
            - Methods: deduction (general principle to particular case), induction (observed facts to general conclusion), statistics, models and observation.
            - Decision making units are households (consume and supply labour/resources), firms (produce and pay factor incomes) and government (taxes, spends, regulates).
            """.trimIndent()
        )

        addNote(
            "Unit 3 - Economic Resources and Markets",
            "Renewable Resources, Circular Flow and Land in Ethiopia (Sections 3.2, 3.4 and 3.5)",
            """
            - Renewable resources (solar, wind, planted trees) can be replaced; non renewable resources (oil, many minerals) cannot once used.
            - Circular flow: households supply resources to firms, firms pay rent, wages, interest and profit, and households buy goods and services from firms.
            - Land in Ethiopia supports farming (teff, coffee), grazing, housing, industry and conservation; careful land use protects future production.
            - Market types include perfect competition, monopolistic competition, oligopoly and monopoly.
            """.trimIndent()
        )

        addNote(
            "Unit 5 - Introduction to Production and Cost",
            "Periods of Production (Section 5.2)",
            """
            - Short run: at least one input (for example a building) is fixed. Long run: all inputs can be changed.
            """.trimIndent()
        )

        addNote(
            "Unit 6 - Introduction to Money",
            "Evolution of Money and Electronic Money (Sections 6.1 to 6.3)",
            """
            - Money evolved from barter to commodity money (salt, cattle), metal coins, paper money and electronic money such as mobile money (for example Telebirr).
            - Functions of money: medium of exchange, measure of value, store of value and standard of deferred payment. Banking detail beyond this is enrichment, not a separate official unit.
            """.trimIndent()
        )

        return notesList
    }
}
