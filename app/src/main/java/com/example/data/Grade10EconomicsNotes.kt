package com.example.data

// Generated from Temhro Grade 10 Economics materials aligned to the official Ministry of Education textbook.
object Grade10EconomicsNotes {

    fun getGrade10EconomicsNotes(): List<SubjectNote> {
        val notesList = mutableListOf<SubjectNote>()
        val subId = "euee_soc_economics"
        var idx = 1

        fun addNote(unit: String, title: String, content: String) {
            notesList.add(
                SubjectNote(
                    id = "g10_econ_note_${idx}",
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
            "Unit 1: Theory of Consumer Behaviour — Utility, Cardinal, and Ordinal Utility Theory",
            "Unit 1: Theory of Consumer Behaviour — Utility, Cardinal, and Ordinal Utility Theory",
            "- A consumer buys goods to get satisfaction. Economists call this satisfaction **utility**.\n- **Total utility (TU)** is all the satisfaction from consuming a quantity of a good, e.g. eating 3 mangoes in Merkato.\n- **Marginal utility (MU)** is the extra satisfaction from one more unit: `MU = change in TU / change in quantity`.\n- **Law of diminishing marginal utility:** each extra unit gives less extra satisfaction than the one before. The first glass of water when thirsty is great; the fifth is not.\n- TU rises while MU is positive, reaches maximum when MU = 0, and falls when MU becomes negative.\n- **Cardinal utility theory** says utility can be measured in numbers called utils, like 10 utils for coffee, 20 utils for injera with shiro.\n- A cardinal consumer is in equilibrium when the last birr spent on each good gives equal MU per birr: `MUx / Px = MUy / Py`.\n- **Ordinal utility theory** says utility cannot be measured exactly; consumers can only rank bundles: prefer A to B, or B to A, or be indifferent.\n- An **indifference curve** joins bundles of two goods that give the same satisfaction, e.g. combinations of teff and wheat flour.\n- Indifference curves slope down, do not cross, are convex to the origin, and higher curves mean more satisfaction.\n- The **budget line** shows all bundles a consumer can buy with given income and prices: `Px x X + Py x Y = income`.\n- Consumer equilibrium is where the budget line just touches the highest reachable indifference curve."
        )

        addNote(
            "Unit 2: Theories of Demand and Supply — Demand, Supply, Market Equilibrium and Elasticity",
            "Unit 2: Theories of Demand and Supply — Demand, Supply, Market Equilibrium and Elasticity",
            "- **Demand** is quantity consumers are willing and able to buy at each price in a period.\n- **Law of demand:** price up, quantity demanded down; price down, quantity demanded up, other things equal.\n- A change in own price moves along the demand curve; income, taste, price of substitutes/complements, and expectations shift the whole curve.\n- **Supply** is quantity producers are willing and able to sell at each price.\n- **Law of supply:** price up, quantity supplied up, because higher price covers higher cost and raises profit.\n- Supply shifts with input prices, technology, taxes/subsidies, weather for farm goods, and number of sellers.\n- **Market equilibrium** is where quantity demanded equals quantity supplied; that price clears the market.\n- Price above equilibrium creates surplus; price below creates shortage. Competition pushes price back to equilibrium.\n- **Price elasticity of demand:** `PED = % change in quantity demanded / % change in price`. It is usually negative; compare absolute value.\n- PED greater than 1 is elastic, less than 1 is inelastic, equal to 1 is unit elastic. Salt is inelastic; restaurant meals are elastic.\n- **Income elasticity:** `% change in quantity / % change in income`. Positive for normal goods, negative for inferior goods.\n- **Cross elasticity:** `% change in demand for X / % change in price of Y`. Positive for substitutes (tea/coffee), negative for complements (car/fuel)."
        )

        addNote(
            "Unit 3: Theories of Production and Cost — Production Function and Short/Long Run Costs",
            "Unit 3: Theories of Production and Cost — Production Function and Short/Long Run Costs",
            "- **Production** turns inputs (land, labour, capital, enterprise) into output, e.g. wheat, labour, and a mill into flour.\n- A **production function** shows maximum output from given inputs: `Q = f(L, K)` for labour and capital.\n- **Short run:** at least one input is fixed, usually capital/land. **Long run:** all inputs can change.\n- **Total product (TP)** is total output; **average product** `AP = TP / L`; **marginal product** `MP = change in TP / change in L`.\n- **Law of diminishing returns:** adding more variable input to a fixed input eventually adds less extra output. More workers on a small farm plot eventually crowd each other.\n- TP rises while MP positive, is maximum when MP = 0, falls when MP negative.\n- **Fixed cost (FC)** does not change with output, e.g. shop rent in Piassa. **Variable cost (VC)** changes with output, e.g. flour and packaging.\n- **Total cost:** `TC = FC + VC`. **Average cost:** `AC = TC / Q`. **Marginal cost:** `MC = change in TC / change in Q`.\n- Average fixed cost falls as output rises because rent is spread over more units: `AFC = FC / Q`.\n- MC curve is U-shaped and cuts AVC and AC at their minimum points.\n- In the long run there are no fixed costs; firms choose plant size. Long-run AC falls with **economies of scale**, then may rise with diseconomies.\n- Economies of scale come from bulk buying, specialization, and better machines; diseconomies from poor coordination in very large firms."
        )

        addNote(
            "Unit 4: Market Structure — Market Structures Comparison",
            "Unit 4: Market Structure — Market Structures Comparison",
            "- Market structure describes number of sellers, product type, entry barriers, and power over price.\n- **Perfect competition:** many sellers, identical product, free entry, perfect information. Farmers selling same-grade wheat are close to this.\n- Perfect competitors are **price takers**; demand for one firm is perfectly elastic at market price.\n- **Monopoly:** one seller, unique product, strong barriers (legal, patent, control of resource). Firm is price maker.\n- Monopoly output is lower and price higher than competition, causing deadweight loss to society.\n- **Monopolistic competition:** many sellers, differentiated products, free entry. Cafes and clothing shops in Addis Ababa fit well.\n- Differentiated products give some price power through branding, location, and quality.\n- **Oligopoly:** few large sellers dominate, e.g. cement or telecom-type markets; firms watch each other's moves.\n- Oligopoly features interdependence, possible price rigidity, advertising, and sometimes collusion, which harms consumers.\n- Barriers to entry include high start-up cost, licences, patents, economies of scale, and control of inputs.\n- Compare: sellers many to one, product identical to unique, price power none to strong, entry free to blocked.\n- In all structures profit is maximized where **marginal revenue equals marginal cost**: `MR = MC`."
        )

        addNote(
            "Unit 5: Banking and Finance — Financial Intermediaries, Ethiopian Banking, and Equb/Eddir",
            "Unit 5: Banking and Finance — Financial Intermediaries, Ethiopian Banking, and Equb/Eddir",
            "- **Financial intermediaries** link savers with borrowers: banks, microfinance institutions, insurance companies, pension funds.\n- Banks accept deposits, give loans, transfer money, provide payment services like mobile banking and cards.\n- Banks earn profit mainly from interest spread: lending rate higher than deposit rate.\n- The **National Bank of Ethiopia (NBE)** is the central bank: issues birr, controls money supply, supervises banks, manages reserves.\n- Commercial banks in Ethiopia include state-owned Commercial Bank of Ethiopia and private banks; they serve households and businesses.\n- **Microfinance institutions** give small loans and savings services to low-income people and small traders who may lack collateral.\n- Insurance spreads risk: many people pay premiums, few who suffer loss get compensation.\n- Saving in a bank is safer than cash at home and can earn interest; borrowing costs interest and must be repaid.\n- **Equb** is a rotating savings group: members contribute fixed amount regularly, one member takes the whole pot each round until all receive.\n- Equb helps members save discipline and get a lump sum for business, school fees, or house items, based on trust.\n- **Eddir** is a community association mainly for funeral and emergency support: members contribute, and help is given at death or hardship.\n- Equb is mainly rotating credit/saving; eddir is mainly social insurance and mutual support. Both build social capital."
        )

        addNote(
            "Unit 6: Economic Growth — Macroeconomic Variables, Measurement, and Business Cycles",
            "Unit 6: Economic Growth — Macroeconomic Variables, Measurement, and Business Cycles",
            "- **Macroeconomics** studies whole economy: GDP, inflation, unemployment, growth, trade balance.\n- **Economic growth** is increase in real GDP over time, meaning more goods and services produced.\n- Growth rate: `[(Real GDP this year - Real GDP last year) / Real GDP last year] x 100`.\n- **Inflation** is general rise in prices; it reduces purchasing power of birr. Deflation is general fall.\n- **Unemployment** means people willing and able to work cannot find jobs; rate = unemployed / labour force x 100.\n- Labour force is employed plus unemployed actively seeking work; students and retirees not seeking work are outside it.\n- **GDP** measures value of final goods and services produced within a country in a year.\n- Real GDP adjusts for inflation; nominal GDP uses current prices. Growth should use real GDP.\n- **Business cycle** phases: expansion (growth, jobs up), peak, contraction/recession (output/jobs down), trough, then recovery.\n- Recession is commonly two quarters of falling real GDP; depression is severe long contraction.\n- Growth sources: more labour/capital, better technology, education, infrastructure, stable institutions.\n- Growth does not guarantee fairness; income distribution, jobs, and environment also matter."
        )

        addNote(
            "Unit 7: The Ethiopian Economy — GDP Components, Real vs Nominal, and Sectoral Analysis",
            "Unit 7: The Ethiopian Economy — GDP Components, Real vs Nominal, and Sectoral Analysis",
            "- Ethiopia's economy includes agriculture, industry, and services; services and agriculture are large, industry is growing.\n- **Agriculture:** crops like teff, coffee, wheat, maize; livestock. It employs many people, especially rural areas, and faces rain dependence.\n- Coffee is a major export earner; exports also include oilseeds, pulses, gold, flowers, and livestock products.\n- **Industry:** manufacturing, construction, mining, electricity. Construction and manufacturing create urban jobs but need capital and skills.\n- **Services:** trade, transport, banking, telecom, tourism, education, health. Addis Ababa is a major service and trade centre.\n- GDP by expenditure: `GDP = C + I + G + (X - M)` consumption, investment, government spending, net exports.\n- Consumption is household spending on food, transport, housing; investment is machinery, buildings, infrastructure.\n- Government spending includes schools, roads, health; transfers like pensions are not counted as G because no new production.\n- Net exports = exports minus imports. If imports exceed exports, trade deficit reduces GDP in expenditure formula.\n- **Nominal GDP** uses current birr prices; **real GDP** uses base-year prices to remove inflation effect.\n- GDP deflator: `(Nominal GDP / Real GDP) x 100`; it measures overall price change of domestic output.\n- Sectoral analysis compares each sector share of GDP and employment to see structural change, e.g. workers moving from farming to services/industry."
        )

        addNote(
            "Unit 8: Business Startups and Innovation — Startups, Feasibility, and Business Organizations",
            "Unit 8: Business Startups and Innovation — Startups, Feasibility, and Business Organizations",
            "- A **startup** is a new business built to grow, often using innovation to solve a problem, e.g. delivery app for local shops.\n- **Innovation** is a new or improved product, process, or business model that creates value, not just an idea.\n- Entrepreneur qualities: risk-taking, creativity, persistence, planning, and learning from customers.\n- **Feasibility study** checks if idea can work: market demand, technical ability, cost, finance, legal rules, and profit potential.\n- Market feasibility asks: who are customers, how many, what price, who are competitors in the area?\n- Financial feasibility estimates start-up cost, running cost, expected revenue, break-even point: `Break-even quantity = Fixed cost / (Price - Variable cost per unit)`.\n- A business plan covers product, market, marketing, operations, team, finance, and risks.\n- **Sole proprietorship:** one owner, easy to start, full control, unlimited liability for debts.\n- **Partnership:** two or more owners share capital, skills, profit, and risk; agreement should be written.\n- **Company/corporation:** separate legal entity, shareholders have limited liability, can raise more capital, more formal rules.\n- **Cooperative:** owned by members for mutual benefit, e.g. farmers' cooperative selling coffee together for better price.\n- Choose form by capital needed, risk, control wanted, tax/legal duties, and plans to grow."
        )

        return notesList
    }
}
