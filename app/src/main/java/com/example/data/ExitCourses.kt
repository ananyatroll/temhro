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
        )
    )
}
