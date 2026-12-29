package com.example.data

/** One unit of the questions of an exit exam, and the courses it is made of. */
class ExitUnit(val name: String, val courses: List<String>)

/**
 * The courses of every exit exam, as the Ministry of Education lists them. The questions are sorted by unit, not by course,
 * so courses of one unit open the same questions.
 */
object ExitCourses {
    private fun unit(name: String, vararg courses: String) = ExitUnit(name, courses.toList())

    fun of(subjectId: String): List<ExitUnit> = exams[subjectId].orEmpty()

    val exams: Map<String, List<ExitUnit>> = mapOf(
        "exit_accounting" to listOf(
            unit("Unit 1: Financial Accounting and Reporting", "Fundamentals of Accounting I", "Fundamentals of Accounting II", "Intermediate Financial Accounting I", "Intermediate Financial Accounting II", "Advanced Financial Accounting I", "Advanced Financial Accounting II"),
            unit("Unit 2: Cost and Managerial Accounting", "Cost and Management Accounting I", "Cost and Management Accounting II"),
            unit("Unit 3: Corporate Finance and Financial Institutions", "Financial Management I", "Financial Management II", "Financial Markets and Institutions"),
            unit("Unit 4: Auditing and Assurance Services", "Auditing I", "Auditing II"),
            unit("Unit 5: Taxation and Public Sector Accounting", "Public Finance and Taxation", "Accounting for Public Sector and Civil Society")
        ),
        "exit_bais" to listOf(
            unit("Unit 1: Operations, Organisational Behaviour and Human Resources", "Operations Management", "Organizational Behavior", "Human Resource Management"),
            unit("Unit 2: Marketing and Strategic Management", "Principles of Marketing", "Strategic Management"),
            unit("Unit 3: Accounting and Financial Management", "Cost and Managerial Accounting", "Financial Management"),
            unit("Unit 4: Business Statistics and Operations Research", "Business Statistics", "Operations Research"),
            unit("Unit 5: Information Systems Management, E-Commerce and Business Intelligence", "Information Systems Management", "E-commerce", "Business Intelligence and Decision Support System"),
            unit("Unit 6: Systems Analysis, Design and Project Management", "Fundamentals of System Analysis and Design", "Project Management"),
            unit("Unit 7: Database Systems and Web Development", "Database Systems and SQL", "Web Page Development"),
            unit("Unit 8: Risk Management and Insurance", "Risk Management and Insurance")
        ),
        "exit_cs" to listOf(
            unit("Unit 1: System Development", "Software Engineering", "Web Programming", "Fundamentals of Database Systems", "Advanced Database Systems"),
            unit("Unit 2: Programming and Algorithms", "Computer Programming", "Object Oriented Programming", "Data Structures and Algorithms", "Design and Analysis of Algorithms"),
            unit("Unit 3: Computer Networking and Security", "Data Communication and Computer Networking", "Computer Security", "Network and System Administration"),
            unit("Unit 4: Computer Architecture and Operating Systems", "Operating System", "Computer Organization and Architecture"),
            unit("Unit 5: Compiler and Complexity", "Automata and Complexity Theory", "Compiler Design"),
            unit("Unit 6: Intelligent Systems", "Introduction to Artificial Intelligence")
        ),
        "exit_economics" to listOf(
            unit("Unit 1: Basic Microeconomics I Consumer Producer and Cost Theory", "Microeconomics I"),
            unit("Unit 2: Basic Microeconomics II Market Structures Welfare and Project Analysis", "Microeconomics II", "Development Planning and Project Analysis II"),
            unit("Unit 3: Basic Macroeconomics National Income IS-LM and AD-AS", "Macroeconomics I", "Macroeconomics II"),
            unit("Unit 4: Development Economics", "Development Economics I", "Development Economics II"),
            unit("Unit 5: International Economics", "International Economics I", "International Economics II"),
            unit("Unit 6: Monetary Economics", "Monetary Economics"),
            unit("Unit 7: Quantitative Methods Mathematical Economics and Econometrics", "Mathematical Economics", "Econometrics I", "Econometrics II")
        ),
        // Six courses are for everyone (units 1 to 4). The rest is for the streams, and a student sits six of those
        "exit_electrical" to listOf(
            unit("Unit 1: Circuits and Network Analysis", "Fundamental of Electrical Engineering", "Network Analysis and Synthesis"),
            unit("Unit 2: Applied Electronics", "Applied Electronics I"),
            unit("Unit 3: Digital Logic Programming and Computing", "Computer Programming", "Digital Logic Design"),
            unit("Unit 4: Signals Systems and Control", "Signals and System Analysis", "Introduction to Control Engineering"),
            unit("Unit 5: Electrical Machines", "Electrical Machines"),
            unit("Unit 6: Power Systems and Protection", "Introduction to Power Systems", "Power System Analysis", "Power System Protection and Control", "Energy Conversion and Rural Electrification"),
            unit("Unit 7: Power Electronics Drives and Installation", "Power Electronics and Drives", "Electrical Installation"),
            unit("Unit 8: Communication Embedded Systems and Measurement", "Microcomputers and Interfacing", "Embedded Systems", "Data Communication and Computer Networks", "Introduction to Instrumentation")
        ),
        "exit_info_sci" to listOf(
            unit("Unit 1: Programming", "Fundamentals of Programming I", "Fundamentals of Programming II", "Visual Basic Programming", "Internet Programming"),
            unit("Unit 2: Knowledge Management", "Knowledge Organization and Management", "Automation of Library and Information Systems", "Multimedia Systems"),
            unit("Unit 3: Foundation of Information Science", "Introduction to Information Science", "Information Storage and Retrieval System"),
            unit("Unit 4: Data Management and Networking", "Fundamentals of Database", "Data Communication and Networking"),
            unit("Unit 5: Scientific Studies and Communication", "Scholarly Communication")
        ),
        "exit_law" to listOf(
            unit("Unit 1: Private Law", "Law of Successions", "Family Law", "Law of Contracts", "Law of Extra-Contractual Liabilities", "General Property Law", "Law of Traders and Business Organizations"),
            unit("Unit 2: Public Law", "Constitutional Law", "Criminal Law", "Tax Law", "Public International Law", "Human Rights Law"),
            unit("Unit 3: Laws of Procedure and Skills", "Law of Civil Procedure", "Law of Criminal Procedure", "Law of Evidence"),
            unit("Unit 4: Miscellaneous Laws and Courses", "Employment Law", "Legal Ethics", "Jurisprudence")
        ),
        "exit_lscm" to listOf(
            unit("Unit 1: Fundamentals of Logistics Management", "Fundamentals of Logistics Management"),
            unit("Unit 2: Supply Chain Essentials and Strategy", "Essentials of Supply Chain Management", "Strategic Supply Chain Management"),
            unit("Unit 3: Procurement, Sourcing, Negotiation and Contracts", "Negotiation and Contract Management", "Government Procurement", "Foreign Procurement"),
            unit("Unit 4: Inventory, Warehousing and Materials Handling", "Inventory Management"),
            unit("Unit 5: Transportation, Distribution, Customs and Freight Forwarding", "Transportation Management", "Customs Clearing and Freight Forwarding Management"),
            unit("Unit 6: Operations Management and Quality", "Operations Management"),
            unit("Unit 7: E-Commerce, Supply Chain Information Systems, Sustainability and Risk", "E-Commerce and Supply Chain Information System", "Sustainable Supply Chain Management"),
            unit("Unit 8: Management, Organisational Behaviour and Research Methods", "Introduction to Management", "Organizational Behavior", "Research Methods in Logistics and Supply Chain Management")
        ),
        "exit_management" to listOf(
            unit("Unit 1: Fundamentals of Management and Marketing", "Introduction to Management", "Principles of Marketing", "International Marketing"),
            unit("Unit 2: Human Resource and Organizational Behaviour", "Human Resource Management", "Organizational Behaviour", "Leadership and Change Management"),
            unit("Unit 3: Innovation Strategy and Project Management", "Entrepreneurship", "Management Information Systems", "Strategic Management", "Project Management"),
            unit("Unit 4: Managerial Statistics and Business Research", "Business Research Methods", "Statistics for Management I", "Statistics for Management II"),
            unit("Unit 5: Management Science and Financial Management", "Operations Management", "Financial Management", "Operations Research")
        ),
        "exit_marketing" to listOf(
            unit("Unit 1: Principles of Marketing, Environment and STP", "Principles of Marketing"),
            unit("Unit 2: Consumer Behaviour", "Consumer Behaviour"),
            unit("Unit 3: Marketing Research and Analytics", "Marketing Research"),
            unit("Unit 4: Product and Brand Management", "Product and Brand Management"),
            unit("Unit 5: Integrated Marketing Communication and Pricing", "Integrated Marketing Communication"),
            unit("Unit 6: Services Marketing and E-Marketing", "Services Marketing", "E-Marketing"),
            unit("Unit 7: Sales Management and Marketing Channels", "Marketing Channel and Logistics Management", "Sales Management"),
            unit("Unit 8: Strategic, International, Business and Agricultural Marketing", "Strategic Marketing Management", "International Marketing", "Business Marketing", "Agricultural and Commodity Marketing")
        ),
        "exit_mechanical" to listOf(
            unit("Unit 1: Engineering Mechanics and Materials", "Engineering Materials I and II", "Strength of Materials I and II"),
            unit("Unit 2: Engineering Thermo-Fluid System", "Fluid Mechanics", "Heat Transfer", "Refrigeration and Air Conditioning", "Engineering Thermodynamics I and II"),
            unit("Unit 3: Control Engineering", "Instrumentation and Measurement", "Introduction to Mechatronics"),
            unit("Unit 4: Machinery Design and Energy Conversion", "IC Engine and Reciprocating Machines", "Machine Elements I and II", "Turbomachinery", "Mechanism of Machinery", "Materials Handling Equipment"),
            unit("Unit 5: Manufacturing, Maintenance and Industrial Management", "Manufacturing Engineering I and II", "Maintenance of Machinery", "Industrial Management and Engineering Economy")
        ),
        "exit_padm" to listOf(
            unit("Unit 1: Fundamentals of Public Administration and Development Management", "Introduction to Public Administration", "Introduction to Development Management", "Project Planning and Management", "Theories and Politics of Development"),
            unit("Unit 2: Administrative Policy Formulation and Legal Framework", "Ethics in Public Administration", "Public Financial Administration and Budgeting", "Public Policy Analysis and Implementation"),
            unit("Unit 3: Public Service Operations and Administration", "Public Service Delivery and E-Governance", "Human Resource Management", "Governance and Management of NGOs", "Governance and Management of Public Enterprises", "Strategic Planning and Management", "Urban Governance and Administration"),
            unit("Unit 4: Behavioral Management Skill", "Organization Theory and Behavior")
        ),
        "exit_psir" to listOf(
            unit("Unit 1: State and Society", "Theories of State and Society", "Modern Political Theory", "Comparative Federalism"),
            unit("Unit 2: Politics and Government", "Introduction to Politics and Government", "Introduction to Governance and Leadership", "Introduction to Comparative Politics", "Politics and Government in Ethiopia", "Media Politics and Political Communication", "Theories and Practices of Local Government"),
            unit("Unit 3: International Relations", "Introduction to International Relations", "Politics and Interstate Relations in the Horn of Africa", "International Law for Political Science Students", "Geopolitics and National Security"),
            unit("Unit 4: Foreign Policy and Diplomacy", "Foreign Policy and Diplomacy", "Ethiopian Foreign Policy and Diplomacy")
        ),
        "exit_psychology" to listOf(
            unit("Unit 1: Fundamentals of Psychology and Personality", "General Psychology", "Personality Psychology"),
            unit("Unit 2: Lifespan Human Development", "Psychology of Childhood and Adolescence"),
            unit("Unit 3: Psychology of Education and Psychological Assessment", "Educational Psychology", "Educational Assessment and Evaluation"),
            unit("Unit 4: Research and Statistical Methods", "Statistical and Research Methods"),
            unit("Unit 5: Social and Industrial Organisational Psychology", "Social and Industrial Organisational Psychology"),
            unit("Unit 6: Counselling Psychology", "Guidance and Counselling", "Theories and Techniques of Counseling"),
            unit("Unit 7: Health and Clinical Psychology", "Psychopathology")
        ),
        "exit_software" to listOf(
            unit("Unit 1: Problem Analysis and Programming", "Computer Programming", "Fundamentals of Data Structures and Analysis", "Object Oriented Programming", "Web Design and Programming", "Mobile Application Development", "Fundamentals of Database"),
            unit("Unit 2: Networking and Software Security", "Fundamentals of Networking", "Software and Information Security"),
            unit("Unit 3: Software Requirement, Design and Construction", "Fundamentals of Software Engineering", "Requirement Engineering, Architecture and Design"),
            unit("Unit 4: Software Project Management and Quality Assurance", "Software Project Management", "Software Testing, Verification and Quality Assurance"),
            unit("Unit 5: Operating Systems and Computer Organization", "Operating System and System Programming"),
            unit("Unit 6: Miscellaneous: AI and Big Data", "Artificial Intelligence", "Big Data Modeling")
        ),
        "exit_agri" to listOf(
            unit("Unit 1: Plant Breeding", "Plant Breeding", "Seed Science and Technology", "Introduction to Plant Biotechnology", "Plant Physiology"),
            unit("Unit 2: Soil Fertility and Plant Nutrition", "Soil Fertility and Plant Nutrition", "Field Crops Production and Management", "Principles and Practices of Irrigation", "Agricultural Entomology"),
            unit("Unit 3: Weeds and Their Management", "Weeds and Their Management", "Plant Pathology", "Fruit Crops Production and Processing"),
            unit("Unit 4: Vegetable Crops Production and Management", "Vegetable Crops Production and Management", "Research Methods in Plant Sciences", "Principles, Design and Analysis of Agricultural Experiments")
        ),
        "exit_bio" to listOf(
            unit("Unit 1: Cell Biology", "Cell Biology", "Genetics", "Seed Plants", "Plant Anatomy and Physiology"),
            unit("Unit 2: Vertebrate Zoology", "Vertebrate Zoology", "Mammalian Anatomy & Physiology", "Applied Entomology", "Fisheries and Aquaculture"),
            unit("Unit 3: General Microbiology", "General Microbiology", "Mycology", "Parasitology", "Principles of Ecology"),
            unit("Unit 4: Conservation and Management of Natural Resources", "Conservation and Management of Natural Resources", "Biological Laboratory & Field Techniques (Biological Laboratory and Field Techniques)", "Research Methods and Report Writing in Science")
        ),
        "exit_chem" to listOf(
            unit("Unit 1: Analytical Chemistry", "Analytical Chemistry", "Instrumental Analysis I", "Instrumental Analysis II", "Practical Instrumental Analysis I", "Practical Instrumental Analysis II", "Real Sample Analysis"),
            unit("Unit 2: Inorganic Chemistry I", "Inorganic Chemistry I", "Inorganic Chemistry II", "Practical Inorganic Chemistry I", "Practical Inorganic Chemistry II", "Organic Chemistry I"),
            unit("Unit 3: Organic Chemistry II", "Organic Chemistry II", "Practical Organic Chemistry I", "Practical Organic Chemistry II", "Chemical Thermodynamics", "Kinetics and Electrochemistry"),
            unit("Unit 4: Practical Physical Chemistry I", "Practical Physical Chemistry I", "Practical Physical Chemistry II", "Industrial Chemistry I", "Industrial Chemistry II", "Environmental Chemistry and Toxicology")
        ),
        "exit_civil" to listOf(
            unit("Unit 1: Construction Materials", "Construction Materials", "Building Construction", "Contract, Specification and Quantity Surveying", "Construction Management", "Reinforced Concrete Structures I"),
            unit("Unit 2: Reinforced Concrete Structures II", "Reinforced Concrete Structures II", "Steel & Timber Structures", "Fundamentals of Bridge Design", "Structural Design"),
            unit("Unit 3: Soil Mechanics I", "Soil Mechanics I", "Soil Mechanics II", "Foundation Engineering I", "Foundation Engineering II"),
            unit("Unit 4: Transport Engineering", "Transport Engineering", "Highway Engineering I", "Highway Engineering II", "Hydraulic Structures I")
        ),
        "exit_devs" to listOf(
            unit("Unit 1: Development Theories and Practices", "Development Theories and Practices", "Rural Development", "Gender and Development", "Environment and Sustainable Development"),
            unit("Unit 2: Project Planning and Management", "Project Planning and Management", "Monitoring and Evaluation", "Poverty, Inequality and Social Welfare", "Governance, Democracy and Development"),
            unit("Unit 3: Food Security and Livelihoods", "Food Security and Livelihoods", "Development Planning in Ethiopia", "Public Policy and Development", "Population and Development"),
            unit("Unit 4: Urban Development and Housing", "Urban Development and Housing", "Aid and International Development Cooperation", "Social Protection and Welfare Policy")
        ),
        "exit_educ" to listOf(
            unit("Unit 1: Macro Planning in Education (EdPM3072)", "Macro Planning in Education (EdPM3072)", "School Mapping and Micro Planning in Education (EdPM3074)", "Management of Educational Project and Program Evaluation (EdPM3075)", "Economics of Education (EdPM3071)"),
            unit("Unit 2: Education Policy Formulation, Implementation and Evaluation (EdPM4081)", "Education Policy Formulation, Implementation and Evaluation (EdPM4081)", "Human Resources Management in Education (EdPM4101)", "Finance and Property Management in Education (EdPM4103)", "Educational Organization and Management I (EdPM2022)"),
            unit("Unit 3: Introduction to Educational Management (EdPM2021, listed in blueprint table as Educational Organization and Management II content)", "Introduction to Educational Management (EdPM2021, listed in blueprint table as Educational Organization and Management II content)", "Introduction to Educational Leadership / Models and Theories of Leadership (EdPM3051)", "Management of Change and Innovation (EdPM3052)", "Instructional Leadership (EdPM4083 in blueprint; Edpm4092 in BDU curriculum)"),
            unit("Unit 4: Educational Supervision and Inspection (EdPM4091)", "Educational Supervision and Inspection (EdPM4091)", "Introduction to Educational Research (EdPM2031)", "Introduction to Statistical Methods in Education (EdPM2033 in blueprint; Edpm2032 in BDU curriculum)")
        ),
        "exit_engl" to listOf(
            unit("Unit 1: Listening Skills (EnLa2021)", "Listening Skills (EnLa2021)", "Spoken English II (EnLa2023)", "Advanced Speech (EnLa3024)", "Reading Skills (EnLa2042)"),
            unit("Unit 2: Sophomore English (EnLa2043)", "Sophomore English (EnLa2043)", "Advanced Writing II (EnLa3046)", "English Grammar in Use (EnLa2041)", "Introduction to Language and Linguistics (EnLa2031)"),
            unit("Unit 3: Translation and Interpretation (EnLa4054)", "Translation and Interpretation (EnLa4054)", "Discourse Analysis (EnLa4052)", "Fundamentals of Literature (EnLa2061)", "Literary Theory and Criticism (EnLa3081)"),
            unit("Unit 4: Editing and Proofreading (EnLa4047)", "Editing and Proofreading (EnLa4047)", "Public Relations (EnLa4093)", "Fundamentals of Research and Report Writing (EnLa3111)")
        ),
        "exit_geog" to listOf(
            unit("Unit 1: Climatology (Basic and Applied) - Introduction to Climate + Applied Climatology", "Climatology (Basic and Applied) - Introduction to Climate + Applied Climatology", "Geomorphology", "Terrain Analysis, Land Use Planning and Administration", "Geography of Natural Resources Analysis and Management"),
            unit("Unit 2: Geography of Transport and Development", "Geography of Transport and Development", "Environmental Policy, Ethics and Governance", "Geography of Population and Settlement", "Cultural and Social Geography"),
            unit("Unit 3: Urban and Regional Planning", "Urban and Regional Planning", "Livelihood and Economic Geography (Livelihood and Food Security + Economic Geography)", "Quantitative Techniques and Spatial Analysis", "Cartography and Map Reading"),
            unit("Unit 4: Applied GIS and Surveying", "Applied GIS and Surveying", "Research Methods in Geography and Environmental Studies", "Project Design and Impact Assessment (Project Design and Management + Environmental Impact Assessment)")
        ),
        "exit_hist" to listOf(
            unit("Unit 1: Philosophy of History and Historiography (HiHm 2551)", "Philosophy of History and Historiography (HiHm 2551)", "Ethiopia and the Horn, 1270-1527 (HiHm 2112)", "Ethiopia and the Horn, 1527-1896 (HiHm 3111)"),
            unit("Unit 2: Ethiopia and the Horn, 1896-1941 (HiHm 3112)", "Ethiopia and the Horn, 1896-1941 (HiHm 3112)", "Ethiopia and the Horn, 1941-1974 (HiHm 4111)", "Ethiopia and the Horn, 1974-1995 (HiHm 4112)"),
            unit("Unit 3: History of Hydro Politics in the Nile Basin to 1959 (HiHm 3881)", "History of Hydro Politics in the Nile Basin to 1959 (HiHm 3881)", "Africa, 1500-1884 (HiHm 2222)", "Africa, 1884-1960"),
            unit("Unit 4: The Modern World, 1848-1945 (HiHm 3332)", "The Modern World, 1848-1945 (HiHm 3332)", "Cultural Heritage Management (HiHm 3771)", "Tourism Resources and Tourism Management in Ethiopia (HiHm 4772)")
        ),
        "exit_hotel" to listOf(
            unit("Unit 1: Introduction to Travel and Tourism", "Introduction to Travel and Tourism", "Introduction to Hotel Operation", "Front Office Management", "Housekeeping Management"),
            unit("Unit 2: Tourism Resources of Ethiopia", "Tourism Resources of Ethiopia", "Sustainable Tourism Management", "Tourism Destination Development and Management", "Tourism Development Policy and Planning"),
            unit("Unit 3: Food and Beverage Service", "Food and Beverage Service", "Principles and Practice of Tour Guiding", "Travel Agency and Tour Operation Management", "Food and Beverage Control"),
            unit("Unit 4: Event Management for Tourism and Hotel", "Event Management for Tourism and Hotel", "Marketing for Tourism and Hospitality", "Customer Behavior and Care")
        ),
        "exit_journ" to listOf(
            unit("Unit 1: Communication Theories (JoCo3023)", "Communication Theories (JoCo3023)", "Communication and Conflict Management (JoCo4026)", "Media Translation (JoCo2032)", "Introduction to Public Relations (JoCo2041)"),
            unit("Unit 2: Media Law and Ethics (JoCo3051)", "Media Law and Ethics (JoCo3051)", "Media Management (JoCo4052)", "News Writing and Reporting for Print (JoCo2061)", "Photo Journalism (JoCo3062)"),
            unit("Unit 3: Online Journalism and Social Media (JoCo3064)", "Online Journalism and Social Media (JoCo3064)", "Investigative Journalism (JoCo3065)", "Feature Writing (JoCo3066)"),
            unit("Unit 4: Newspaper Production (JoCo4067)", "Newspaper Production (JoCo4067)", "Broadcast News Writing and Reporting (JoCo2081)", "Broadcast News Production (JoCo4082)")
        ),
        "exit_math" to listOf(
            unit("Unit 1: Fundamental Concepts of Algebra", "Fundamental Concepts of Algebra", "Calculus I", "Calculus II", "Linear Algebra I"),
            unit("Unit 2: Calculus of Functions of Several Variables", "Calculus of Functions of Several Variables", "Calculus of Functions of Complex Variables", "Advanced Calculus of One Variable", "Modern Algebra I"),
            unit("Unit 3: Number Theory", "Number Theory", "Numerical Analysis I", "Linear Optimization"),
            unit("Unit 4: Ordinary Differential Equations", "Ordinary Differential Equations", "Partial Differential Equations", "Mathematical Modeling")
        ),
        "exit_nurs" to listOf(
            unit("Unit 1: Foundation of Nursing I", "Foundation of Nursing I", "Foundation of Nursing II", "Medical-Surgical Nursing I", "Medical-Surgical Nursing II"),
            unit("Unit 2: Pediatric and Child Health Nursing", "Pediatric and Child Health Nursing", "Maternity and Reproductive Health Nursing", "Mental Health Nursing"),
            unit("Unit 3: Nursing Professional Ethics", "Nursing Professional Ethics", "Nursing Education and Curriculum Development", "Nursing Research Methods"),
            unit("Unit 4: Measurement of Health and Disease", "Measurement of Health and Disease", "Nursing Leadership and Management", "Health Promotion and Disease Prevention")
        ),
        "exit_pharm" to listOf(
            unit("Unit 1: Integrated Pharmacotherapeutics I-IV", "Integrated Pharmacotherapeutics I-IV", "Internal Medicine Clerkship", "Pediatrics Clerkship", "Ambulatory Clerkship"),
            unit("Unit 2: Pharmacology I and II", "Pharmacology I and II", "Pharmaceutical Analysis I and II", "Integrated Physical Pharmacy and Pharmaceutics I and II", "Pharmacognosy"),
            unit("Unit 3: Industrial Pharmacy", "Industrial Pharmacy", "Drug Supply Management", "Medical Supplies, Equipment and Reagents", "Pharmacy Law and Ethics"),
            unit("Unit 4: Drug Informatics", "Drug Informatics", "Pharmacy Practice", "Communication Skills for Pharmacists")
        ),
        "exit_phil" to listOf(
            unit("Unit 1: Introduction to Philosophy", "Introduction to Philosophy", "Logic and Critical Thinking", "Ancient Greek Philosophy", "Moral Philosophy: Ethics I", "Epistemology I: Knowledge and Belief", "African Philosophy", "Ethiopian Philosophy", "Philosophy of Religion"),
            unit("Unit 2: Medieval Philosophy", "Medieval Philosophy", "Modern Philosophy: Descartes to Kant", "Political Philosophy", "Metaphysics", "Philosophy of Mind", "Aesthetics and Philosophy of Art", "Philosophy of Science", "Symbolic Logic"),
            unit("Unit 3: Existentialism and Philosophy of Existence", "Existentialism and Philosophy of Existence", "Phenomenology", "Analytic Philosophy", "Continental Philosophy", "Philosophy of Language", "Social Philosophy", "Philosophy of Education", "Comparative and Eastern Philosophy"),
            unit("Unit 4: Contemporary Ethics and Bioethics", "Contemporary Ethics and Bioethics", "Philosophy of Law", "Environmental Ethics", "Feminist Philosophy", "Postcolonial and Decolonial Philosophy", "Philosophy of Development and Global Ethics", "Research Methods and Philosophical Writing", "Senior Thesis in Philosophy")
        ),
        "exit_pubh" to listOf(
            unit("Unit 1: Internal Medicine", "Internal Medicine", "Surgery", "Pediatrics", "Obstetrics and Gynaecology"),
            unit("Unit 2: Health Service Management", "Health Service Management", "Health Economics", "Human Nutrition", "Environmental Health and Ecology"),
            unit("Unit 3: Introduction to Public Health", "Introduction to Public Health", "Reproductive Health", "Biostatistics"),
            unit("Unit 4: Epidemiology", "Epidemiology", "Research Methods", "Health Education")
        ),
        "exit_socw" to listOf(
            unit("Unit 1: Introduction to Social Work", "Introduction to Social Work", "Methods of Social Work Practice I", "Theories of Human Behavior and the Social Environment", "Field Education I", "Statistics for Social Workers", "Diversity and Social Work", "Quantitative Research Methods", "Methods of Social Work Practice II", "Qualitative Research Methods"),
            unit("Unit 2: Gender and Social Work", "Gender and Social Work", "Social Policy Practice", "Contemporary Social Issues and Social Work", "Communication and Writing Skills in Social Work", "Social Welfare Services", "Field Education II", "Organizational Management and Leadership", "Project Designing and Management", "Health Social Work"),
            unit("Unit 3: Psychiatric Social Work", "Psychiatric Social Work", "Community Mobilization and Organization", "Social Change and Social Development", "Case Management", "Counselling in Social Work", "Forensic Social Work", "Community Health", "Field Education III", "Working with Children and Families"),
            unit("Unit 4: Migration and Refugee Studies", "Migration and Refugee Studies", "Population Studies", "Rehabilitation Services and Disability", "Law in Social Work", "Criminal Justice and Correctional Administration", "School Social Work", "Field Education IV", "Gerontology", "Senior Paper")
        ),
        "exit_soci" to listOf(
            unit("Unit 1: Social Institutions I: Sociology of Family, Education and Religion", "Social Institutions I: Sociology of Family, Education and Religion", "Social institutions II: Political Sociology and Sociology of Law", "Sociology of Work, Industry and Organizations", "Sociological Theories I: Classical Perspectives"),
            unit("Unit 2: Sociological Theories II: Contemporary perspectives", "Sociological Theories II: Contemporary perspectives", "Social Research Methods I: Qualitative Research Methods", "Social Research Methods II: Quantitative Research Methods", "Social Policy and Planning"),
            unit("Unit 3: Project Design and Management", "Project Design and Management", "Social Problems and Methods of Intervention I", "Social Identities: Class, Ethnicity and Nationalism", "Criminology and Correctional Administration"),
            unit("Unit 4: Sociology of Modernization and Development", "Sociology of Modernization and Development", "Rural Sociology and Rural Development", "Urban Sociology")
        ),
        "exit_stat" to listOf(
            unit("Unit 1: Basic Statistics", "Basic Statistics", "Statistical Methods", "Statistical Computing I", "Statistical Computing II"),
            unit("Unit 2: Research Method and Sample Survey Practice", "Research Method and Sample Survey Practice", "Regression Analysis", "Time Series Analysis", "Design and Analysis of Experiments"),
            unit("Unit 3: Categorical Data Analysis", "Categorical Data Analysis", "Statistical Quality Control", "Statistical Theory of Distribution"),
            unit("Unit 4: Statistical Inference", "Statistical Inference", "Demography", "Social and Economic Statistics")
        ),
        "exit_tour" to listOf(
            unit("Unit 1: Introduction to Travel and Tourism", "Introduction to Travel and Tourism", "Introduction to Hotel Management", "Natural Tourism Resources of Ethiopia", "Cultural Tourism Resources of Ethiopia"),
            unit("Unit 2: Sustainable Tourism Management", "Sustainable Tourism Management", "Tourism Destination Development and Management", "Tourism Development Policy and Planning", "Travel Agency and Tour Operation Management"),
            unit("Unit 3: Event Management", "Event Management", "Tourism Legislation", "Principles and Practices of Tour Guiding"),
            unit("Unit 4: Tourism Marketing", "Tourism Marketing", "Front Office Management", "Customer Care and Services")
        )
    )
}
