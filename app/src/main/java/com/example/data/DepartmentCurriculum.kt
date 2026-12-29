package com.example.data

/** The courses of a department, by year and semester: "Year 2" to ("Semester 1" to "Sem 1") to courses. */
fun departmentCurriculum(department: String): List<Pair<String, List<Pair<Pair<String, String>, List<StudySubject>>>>> {
    val dept = department.ifBlank { "Department" }

    fun s(id: String, name: String, icon: String) = StudySubject(id, name, icon, "department")

    return when {
        // BAIS (Business Administration and Information Systems)
        dept.contains("BAIS", ignoreCase = true) || dept.contains("Business Administration and Information", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("bais_y2_s1_mgmt", "Introduction to Management", "management"),
                    s("bais_y2_s1_is", "Introduction to Information System", "analytics"),
                    s("bais_y2_s1_stats", "Business Statistics I", "analytics"),
                    s("bais_y2_s1_net1", "Computer Networking I", "computer"),
                    s("bais_y2_s1_acc1", "Fundamental of Accounting I", "accounting"),
                    s("bais_y2_s1_micro", "Microeconomics", "economics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("bais_y2_s2_hrm", "Human Resources Management", "management"),
                    s("bais_y2_s2_acc2", "Fundamental of Accounting II", "accounting"),
                    s("bais_y2_s2_comm", "Business Communication", "english"),
                    s("bais_y2_s2_net2", "Computer Networking II", "computer"),
                    s("bais_y2_s2_mkt", "Principle of Marketing", "marketing"),
                    s("bais_y2_s2_stats2", "Business Statistics II", "analytics"),
                    s("bais_y2_s2_ob", "Organizational Behavior (OB)", "management")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("bais_y3_s1_or", "Operations Research", "analytics"),
                    s("bais_y3_s1_mat_mgmt", "Materials Management", "management"),
                    s("bais_y3_s1_prog1", "Programming I", "computer"),
                    s("bais_y3_s1_risk", "Risk Management and Insurance", "business"),
                    s("bais_y3_s1_sad", "Fundamentals of System Analysis and Design", "software"),
                    s("bais_y3_s1_db1", "Database System I", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("bais_y3_s2_cyber_law", "Business and Cyber Law", "civics"),
                    s("bais_y3_s2_brm", "Business Research Methods", "business"),
                    s("bais_y3_s2_db2", "Database System II", "analytics"),
                    s("bais_y3_s2_ecom", "E-Commerce", "computer"),
                    s("bais_y3_s2_oosad", "Object Oriented Systems Analysis & Design", "software"),
                    s("bais_y3_s2_web", "Web Page Development", "computer")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("bais_y4_s1_prog2", "Programming II", "computer"),
                    s("bais_y4_s1_om", "Operation Management", "management"),
                    s("bais_y4_s1_win_prog", "Windows Programming", "computer"),
                    s("bais_y4_s1_bi_dss", "Business Intelligence & Decision Support System", "analytics"),
                    s("bais_y4_s1_sec", "Information System Security & Privacy", "computer"),
                    s("bais_y4_s1_cma", "Cost and Managerial Accounting", "accounting")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("bais_y4_s2_pm", "Project Management", "management"),
                    s("bais_y4_s2_fin", "Financial Management", "business"),
                    s("bais_y4_s2_sm", "Strategic Management", "management"),
                    s("bais_y4_s2_is_retrieval", "Introduction to Info Storage & Retrieval", "analytics"),
                    s("bais_y4_s2_ism", "Information System Management", "computer"),
                    s("bais_y4_s2_adv_entrep", "Advanced Entrepreneurship & Innovation", "business"),
                    s("bais_y4_s2_hist", "History of Ethiopia", "civics"),
                    s("bais_y4_s2_proj", "Senior Project", "software")
                )
            )
        )

        // Management
        dept == "Agriculture and Plant Science" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("agri_y1_s1_plsc1014", "Agricultural Microbiology", "biology"),
                    s("agri_y1_s1_plsc1013", "Plant Biochemistry", "biology"),
                    s("agri_y1_s1_plsc1011", "Plant Morphology and Anatomy", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("agri_y1_s2_plsc1021", "Introductory Soils", "biology"),
                    s("agri_y1_s2_plsc1016", "Plant Ecology", "biology"),
                    s("agri_y1_s2_plsc1015", "Plant Physiology", "biology"),
                    s("agri_y1_s2_plsc1012", "Plant Taxonomy", "biology"),
                    s("agri_y1_s2_plsc1022", "Soil Fertility and Plant Nutrition", "biology"),
                    s("agri_y1_s2_narm1023", "Soil and Water Conservation", "biology")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("agri_y2_s1_plsc2051", "Agricultural Entomology", "biology"),
                    s("agri_y2_s1_agen2041", "Farm Machinery and Implements", "biology"),
                    s("agri_y2_s1_plsc2033", "Introduction to Plant Biotechnology", "biology"),
                    s("agri_y2_s1_plsc2032", "Plant Breeding", "biology"),
                    s("agri_y2_s1_plsc2052", "Plant Pathology", "biology"),
                    s("agri_y2_s1_plsc2024", "Principles and Practices of Irrigation", "biology"),
                    s("agri_y2_s1_plsc2031", "Principles of Genetics", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("agri_y2_s2_plsc2061", "Agroclimatology", "biology"),
                    s("agri_y2_s2_plsc2062", "Field Crops Production and Management", "biology"),
                    s("agri_y2_s2_plsc2063", "Industrial Crops Production", "biology"),
                    s("agri_y2_s2_narm2071", "Introduction to Forestry and Agroforestry", "biology"),
                    s("agri_y2_s2_plsc2034", "Seed Science and Technology", "biology"),
                    s("agri_y2_s2_plsc2054", "Weeds and Their Management", "biology")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("agri_y3_s1_plsc3092", "Floriculture and Landscaping", "biology"),
                    s("agri_y3_s1_plsc3101", "Introduction to Statistics for Plant Science", "biology"),
                    s("agri_y3_s1_plsc3102", "Principles Design and Analysis of Agricultural Experiments", "biology"),
                    s("agri_y3_s1_plsc3103", "Research Methods in Plant Science", "biology")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("agri_y4_s1_plsc3091", "Coffee Tea and Spices Production and Processing", "biology"),
                    s("agri_y4_s1_plsc4916", "Dryland Agriculture and Climate Resilient Cropping", "biology"),
                    s("agri_y4_s1_plsc3094", "Fruit Crops Production and Processing", "biology"),
                    s("agri_y4_s1_plsc3093", "Vegetable Crops Production and Management", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("agri_y4_s2_agec3112", "Farm Management and Agricultural Economics", "biology"),
                    s("agri_y4_s2_plsc2053", "Management of Crop Diseases and Insect Pests of Economic Importance", "biology"),
                    s("agri_y4_s2_plsc3095", "Postharvest Physiology and Handling of Horticultural Crops", "biology"),
                    s("agri_y4_s2_plsc4917", "Senior Research Project and Seminar", "biology")
                )
            )
        )

        dept == "Biology" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("bio_y1_s1_biol1011", "Biological Laboratory and Field Techniques", "biology"),
                    s("bio_y1_s1_biol1022", "Bryophytes and Pteridophytes", "biology"),
                    s("bio_y1_s1_biol1012", "Cell Biology", "biology"),
                    s("bio_y1_s1_biol1021", "Phycology", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("bio_y1_s2_biol1013", "General Biology", "biology"),
                    s("bio_y1_s2_biol1024", "Plant Anatomy and Physiology", "biology"),
                    s("bio_y1_s2_biol1023", "Seed Plants", "biology")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("bio_y2_s1_biol2033", "Applied Entomology", "biology"),
                    s("bio_y2_s1_biol2032", "General Entomology", "biology"),
                    s("bio_y2_s1_biol2041", "General Microbiology", "biology"),
                    s("bio_y2_s1_biol2031", "Invertebrate Zoology", "biology"),
                    s("bio_y2_s1_biol2042", "Mycology", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("bio_y2_s2_biol2043", "Applied Microbiology", "biology"),
                    s("bio_y2_s2_biol2053", "Conservation and Management of Natural Resources", "biology"),
                    s("bio_y2_s2_biol2035", "Mammalian Anatomy and Physiology", "biology"),
                    s("bio_y2_s2_biol2051", "Principles of Ecology", "biology"),
                    s("bio_y2_s2_biol2052", "Soil Science", "biology"),
                    s("bio_y2_s2_biol2034", "Vertebrate Zoology", "biology"),
                    s("bio_y2_s2_biol2054", "Wildlife Ecology and Management", "biology")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("bio_y3_s1_biol3071", "Biochemistry", "biology"),
                    s("bio_y3_s1_biol3055", "Ethnobiology and Research Methods in Biology", "biology"),
                    s("bio_y3_s1_biol3062", "Evolution", "biology"),
                    s("bio_y3_s1_biol3072", "Molecular Biology", "biology"),
                    s("bio_y3_s1_biol3061", "Principles of Genetics", "biology"),
                    s("bio_y3_s1_biol3081", "Principles of Parasitology", "biology"),
                    s("bio_y3_s1_biol3101", "Research Methods and Report Writing in Science", "biology"),
                    s("bio_y3_s1_biol3082", "Virology", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("bio_y3_s2_biol3091", "Aquatic Science and Wetland Management", "biology"),
                    s("bio_y3_s2_biol3092", "Fisheries and Aquaculture", "biology"),
                    s("bio_y3_s2_biol3073", "Fundamentals of Biotechnology", "biology"),
                    s("bio_y3_s2_biol3083", "Introduction to Immunology", "biology"),
                    s("bio_y3_s2_biol3063", "Principles of Taxonomy", "biology"),
                    s("bio_y3_s2_biol3102", "Senior Project", "biology")
                )
            )
        )

        dept == "Chemistry" -> listOf(
            "Year 1" to listOf(
                ("Semester 2" to "Sem 2") to listOf(
                    s("chem_y1_s2_chem1101", "General Chemistry", "chemistry")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("chem_y2_s1_chem2101", "Analytical Chemistry", "chemistry"),
                    s("chem_y2_s1_math2101", "Applied Mathematics I for Chemists", "chemistry"),
                    s("chem_y2_s1_stat2101", "Introductory Statistics for Chemists", "chemistry"),
                    s("chem_y2_s1_phys2101", "Mechanics and Heat for Chemists", "chemistry"),
                    s("chem_y2_s1_chem2103", "Practical Analytical Chemistry", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("chem_y2_s2_math2102", "Applied Mathematics II for Chemists", "chemistry"),
                    s("chem_y2_s2_chem2111", "Chemical Thermodynamics", "chemistry"),
                    s("chem_y2_s2_phys2102", "Electricity and Magnetism for Chemists", "chemistry"),
                    s("chem_y2_s2_chem2105", "Inorganic Chemistry I", "chemistry"),
                    s("chem_y2_s2_chem2107", "Organic Chemistry I", "chemistry"),
                    s("chem_y2_s2_chem2109", "Practical Organic Chemistry I", "chemistry")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("chem_y3_s1_math3101", "Applied Mathematics III for Chemists", "chemistry"),
                    s("chem_y3_s1_chem3113", "Industrial Chemistry I", "chemistry"),
                    s("chem_y3_s1_chem3105", "Inorganic Chemistry II", "chemistry"),
                    s("chem_y3_s1_chem3101", "Instrumental Analysis I", "chemistry"),
                    s("chem_y3_s1_chem3109", "Kinetics and Electrochemistry", "chemistry"),
                    s("chem_y3_s1_chem3107", "Practical Inorganic Chemistry I", "chemistry"),
                    s("chem_y3_s1_chem3103", "Practical Instrumental Analysis I", "chemistry"),
                    s("chem_y3_s1_chem3111", "Practical Physical Chemistry I", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("chem_y3_s2_chem3213", "Industrial Chemistry II", "chemistry"),
                    s("chem_y3_s2_chem3209", "Inorganic Chemistry III", "chemistry"),
                    s("chem_y3_s2_chem3205", "Instrumental Analysis II", "chemistry"),
                    s("chem_y3_s2_chem3201", "Organic Chemistry II", "chemistry"),
                    s("chem_y3_s2_chem3211", "Practical Inorganic Chemistry II", "chemistry"),
                    s("chem_y3_s2_chem3207", "Practical Instrumental Analysis II", "chemistry"),
                    s("chem_y3_s2_chem3203", "Practical Organic Chemistry II", "chemistry"),
                    s("chem_y3_s2_chem3215", "Research Method and Scientific Writing", "chemistry")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("chem_y4_s1_chem4107", "Chemistry of Consumer Products", "chemistry"),
                    s("chem_y4_s1_chem4101", "Physical Organic Chemistry", "chemistry"),
                    s("chem_y4_s1_chem4103", "Practical Organic Chemistry III", "chemistry"),
                    s("chem_y4_s1_chem4105", "Quantum Chemistry", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("chem_y4_s2_chem4207", "Environmental Chemistry and Toxicology", "chemistry"),
                    s("chem_y4_s2_chem4203", "Practical Physical Chemistry II", "chemistry"),
                    s("chem_y4_s2_chem4205", "Real Sample Analysis", "chemistry"),
                    s("chem_y4_s2_chem4201", "Statistical Thermodynamics and Surface Chemistry", "chemistry")
                )
            )
        )

        dept == "Civil Engineering" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("civil_y1_s1_math1051", "Applied Mathematics I", "mechanical"),
                    s("civil_y1_s1_meng1061", "Engineering Drawing", "mechanical"),
                    s("civil_y1_s1_ceng1041", "Engineering Mechanics I Statics", "mechanical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("civil_y1_s2_meng1042", "Engineering Mechanics II Dynamics", "mechanical"),
                    s("civil_y1_s2_ceng1101", "Strength of Materials", "mechanical"),
                    s("civil_y1_s2_ceng1081", "Surveying I", "mechanical")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("civil_y2_s1_ceng2151", "Hydraulics I Fluid Mechanics", "mechanical"),
                    s("civil_y2_s1_stat2071", "Probability and Statistics for Engineers", "mechanical"),
                    s("civil_y2_s1_ceng2082", "Surveying II", "mechanical"),
                    s("civil_y2_s1_ceng2102", "Theory of Structures I", "mechanical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("civil_y2_s2_ceng2091", "Computer Aided Drafting Cad", "mechanical"),
                    s("civil_y2_s2_ceng2092", "Construction Materials", "mechanical"),
                    s("civil_y2_s2_ceng2152", "Hydraulics II", "mechanical"),
                    s("civil_y2_s2_ceng2131", "Soil Mechanics I", "mechanical"),
                    s("civil_y2_s2_ceng2103", "Theory of Structures II", "mechanical")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("civil_y3_s1_ceng3093", "Building Construction", "mechanical"),
                    s("civil_y3_s1_ceng3154", "Engineering Hydrology", "mechanical"),
                    s("civil_y3_s1_ceng3153", "Open Channel Hydraulics", "mechanical"),
                    s("civil_y3_s1_ceng3111", "Reinforced Concrete Structures I", "mechanical"),
                    s("civil_y3_s1_ceng3133", "Soil Mechanics II", "mechanical"),
                    s("civil_y3_s1_ceng3181", "Transport Engineering", "mechanical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("civil_y3_s2_ceng3141", "Foundation Engineering I", "mechanical"),
                    s("civil_y3_s2_ceng3182", "Highway Engineering I", "mechanical"),
                    s("civil_y3_s2_ceng3161", "Hydraulic Structures I", "mechanical"),
                    s("civil_y3_s2_ceng3112", "Reinforced Concrete Structures II", "mechanical"),
                    s("civil_y3_s2_ceng3171", "Water Supply and Urban Drainage", "mechanical")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("civil_y4_s1_ceng4142", "Foundation Engineering II", "mechanical"),
                    s("civil_y4_s1_ceng4183", "Highway Engineering II", "mechanical"),
                    s("civil_y4_s1_ceng4162", "Hydraulic Structures II", "mechanical"),
                    s("civil_y4_s1_ceng4173", "Sewage Treatment and Sanitation", "mechanical"),
                    s("civil_y4_s1_ceng4122", "Steel and Timber Structures", "mechanical"),
                    s("civil_y4_s1_ceng4172", "Water Treatment", "mechanical")
                )
            ),
            "Year 5" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("civil_y5_s1_ceng5202", "Contract Specification and Quantity Surveying", "mechanical"),
                    s("civil_y5_s1_ceng5201", "Engineering Economics", "mechanical"),
                    s("civil_y5_s1_ceng5121", "Fundamentals of Bridge Design", "mechanical"),
                    s("civil_y5_s1_ceng5191", "Integrated Civil Engineering Design", "mechanical"),
                    s("civil_y5_s1_ceng5163", "Irrigation Engineering", "mechanical"),
                    s("civil_y5_s1_ceng5123", "Structural Design", "mechanical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("civil_y5_s2_ceng5281", "Bsc Thesis Final Year Project", "mechanical"),
                    s("civil_y5_s2_ceng5204", "Construction Management", "mechanical")
                )
            )
        )

        dept == "Development Studies" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("devs_y1_s1_dest1012", "Development Economics I Micro Foundations", "groups"),
                    s("devs_y1_s1_dest1041", "Human Geography and Development", "groups"),
                    s("devs_y1_s1_dest1011", "Introduction to Development Studies", "groups"),
                    s("devs_y1_s1_dest1061", "Research Methods I", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("devs_y1_s2_dest1071", "Ethiopian Economy and Society", "groups"),
                    s("devs_y1_s2_dest1031", "Political Economy of Development", "groups"),
                    s("devs_y1_s2_dest1021", "Sociology of Development", "groups"),
                    s("devs_y1_s2_dest1051", "Statistics for Social Sciences", "groups")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("devs_y2_s1_dest2011", "Development Theories and Practices", "groups"),
                    s("devs_y2_s1_dest2071", "Environment and Sustainable Development", "groups"),
                    s("devs_y2_s1_dest2021", "Macroeconomics for Development", "groups"),
                    s("devs_y2_s1_dest2051", "Urban Development and Housing", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("devs_y2_s2_dest2061", "Gender and Development", "groups"),
                    s("devs_y2_s2_dest2081", "Population and Development", "groups"),
                    s("devs_y2_s2_dest2031", "Poverty Inequality and Social Welfare", "groups"),
                    s("devs_y2_s2_dest2041", "Rural Development", "groups")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("devs_y3_s1_dest3071", "Education and Human Capital Development", "groups"),
                    s("devs_y3_s1_dest3051", "Food Security and Livelihoods", "groups"),
                    s("devs_y3_s1_dest3011", "Project Planning and Management", "groups"),
                    s("devs_y3_s1_dest3031", "Public Policy and Development", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("devs_y3_s2_dest3081", "Aid and International Development Cooperation", "groups"),
                    s("devs_y3_s2_dest3041", "Governance Democracy and Development", "groups"),
                    s("devs_y3_s2_dest3061", "Health and Development", "groups"),
                    s("devs_y3_s2_dest3021", "Monitoring and Evaluation", "groups")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("devs_y4_s1_dest4031", "Climate Change Adaptation and Resilience", "groups"),
                    s("devs_y4_s1_dest4051", "Decentralisation and Local Development", "groups"),
                    s("devs_y4_s1_dest4011", "Development Planning in Ethiopia", "groups"),
                    s("devs_y4_s1_dest4071", "Entrepreneurship Smes and Private Sector Development", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("devs_y4_s2_dest4021", "Conflict Peace and Development", "groups"),
                    s("devs_y4_s2_dest4061", "Ngos Civil Society and Community Development", "groups"),
                    s("devs_y4_s2_dest4081", "Senior Research Project in Development Studies", "groups"),
                    s("devs_y4_s2_dest4041", "Social Protection and Welfare Policy", "groups")
                )
            )
        )

        dept == "Education (Educational Planning and Management)" -> listOf(
            "Year 1" to listOf(
                ("Semester 2" to "Sem 2") to listOf(
                    s("educ_y1_s2_psyc1011", "General Psychology", "groups")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("educ_y2_s1_edpm2022", "Educational Organization and Management I", "groups"),
                    s("educ_y2_s1_edpm2023", "Educational Organization and Management II", "groups"),
                    s("educ_y2_s1_psyc2024", "Educational Psychology", "groups"),
                    s("educ_y2_s1_inct2021", "Information and Communication Technology in Education", "groups"),
                    s("educ_y2_s1_edpm2021", "Introduction to Educational Management", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("educ_y2_s2_edpm2033", "Action Research for Educational Managers", "groups"),
                    s("educ_y2_s2_edpm2045", "History and Philosophy of Education", "groups"),
                    s("educ_y2_s2_edpm2031", "Introduction to Educational Research", "groups"),
                    s("educ_y2_s2_edpm2032", "Introduction to Statistical Methods in Education", "groups"),
                    s("educ_y2_s2_edpm2043", "Multicultural Education and Diversity Management", "groups"),
                    s("educ_y2_s2_edpm2041", "School and the Community", "groups"),
                    s("educ_y2_s2_edpm2042", "Sociology of Education", "groups")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("educ_y3_s1_edpm3061", "Education and Development", "groups"),
                    s("educ_y3_s1_edpm3053", "Group Dynamics and Conflict Management in Education", "groups"),
                    s("educ_y3_s1_psyc3054", "Introduction to Guidance and Counseling", "groups"),
                    s("educ_y3_s1_edpm3062", "Management of Adult and Non Formal Education", "groups"),
                    s("educ_y3_s1_edpm3052", "Management of Change and Innovation", "groups"),
                    s("educ_y3_s1_edpm3051", "Models and Theories of Leadership", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("educ_y3_s2_edpm3071", "Economics of Education", "groups"),
                    s("educ_y3_s2_edpm3073", "Education Management Information System", "groups"),
                    s("educ_y3_s2_edpm3072", "Macro Planning in Education", "groups"),
                    s("educ_y3_s2_edpm3075", "Management of Educational Project and Program Evaluation", "groups"),
                    s("educ_y3_s2_edpm3074", "School Mapping and Micro Planning in Education", "groups")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("educ_y4_s1_tecs4084", "Curriculum Studies", "groups"),
                    s("educ_y4_s1_edpm4082", "Education Law and Decentralized Education Management", "groups"),
                    s("educ_y4_s1_edpm4081", "Education Policy Formulation Implementation and Evaluation", "groups"),
                    s("educ_y4_s1_edpm4091", "Educational Supervision", "groups"),
                    s("educ_y4_s1_edpm4092", "Instructional Leadership", "groups"),
                    s("educ_y4_s1_edpm4083", "International and Comparative Education", "groups"),
                    s("educ_y4_s1_edpm4093", "School Improvement and Quality Management in Education", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("educ_y4_s2_psy4107", "Educational Measurement and Evaluation", "groups"),
                    s("educ_y4_s2_edpm4103", "Finance and Property Management in Education", "groups"),
                    s("educ_y4_s2_edpm4101", "Human Resource Management in Education", "groups"),
                    s("educ_y4_s2_edpm4102", "Management of Training and Development", "groups"),
                    s("educ_y4_s2_edpm4111", "Senior Essay", "groups")
                )
            )
        )

        dept == "English Language and Literature" -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("engl_y2_s1_enla209", "Fundamentals of Literature", "english"),
                    s("engl_y2_s1_enla201", "Grammar in Use", "english"),
                    s("engl_y2_s1_enla207", "Language and Linguistics", "english"),
                    s("engl_y2_s1_enla205", "Listening Skills", "english"),
                    s("engl_y2_s1_enla211", "Reading Skills I", "english"),
                    s("engl_y2_s1_enla203", "Spoken English I", "english")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("engl_y2_s2_enla210", "Phonetics and Phonology", "english"),
                    s("engl_y2_s2_enla206", "Reading Skills II", "english"),
                    s("engl_y2_s2_enla208", "Selected World Literature in English", "english"),
                    s("engl_y2_s2_enla202", "Sophomore English", "english"),
                    s("engl_y2_s2_enla204", "Spoken English II", "english"),
                    s("engl_y2_s2_enla212", "Theory of Communication", "english")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("engl_y3_s1_enla307", "Advanced Speech", "english"),
                    s("engl_y3_s1_enla301", "Advanced Writing I", "english"),
                    s("engl_y3_s1_enla303", "Morphology and Syntax", "english"),
                    s("engl_y3_s1_enla309", "Principles and Practices in Journalism", "english"),
                    s("engl_y3_s1_enla311", "Research and Report Writing", "english"),
                    s("engl_y3_s1_enla305", "Short Story", "english")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("engl_y3_s2_enla304", "Advanced Writing II", "english"),
                    s("engl_y3_s2_enla310", "Ethiopian Literature in English", "english"),
                    s("engl_y3_s2_enla306", "Introduction to Poetry", "english"),
                    s("engl_y3_s2_enla312", "Literary Theory and Criticism", "english"),
                    s("engl_y3_s2_enla308", "Semantics and Pragmatics", "english"),
                    s("engl_y3_s2_enla302", "The Novel", "english")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("engl_y4_s1_enla401", "African Literature in English", "english"),
                    s("engl_y4_s1_enla413", "Editing", "english"),
                    s("engl_y4_s1_enla405", "English in Public Relations", "english"),
                    s("engl_y4_s1_enla403", "Poetry", "english"),
                    s("engl_y4_s1_enla411", "Seminar On Selected Topics", "english"),
                    s("engl_y4_s1_enla407", "Sociolinguistics", "english")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("engl_y4_s2_enla404", "Creative Writing", "english"),
                    s("engl_y4_s2_enla408", "Discourse Analysis", "english"),
                    s("engl_y4_s2_enla406", "Media English", "english"),
                    s("engl_y4_s2_enla410", "Senior Essay", "english"),
                    s("engl_y4_s2_enla402", "Translation and Interpretation", "english")
                )
            )
        )

        dept == "Geography and Environmental Studies" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("geog_y1_s1_gees1011", "Geography of Ethiopia and the Horn", "geography")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("geog_y2_s1_gees2015", "Economic Geography", "geography"),
                    s("geog_y2_s1_gees2014", "Geomorphology", "geography"),
                    s("geog_y2_s1_gees2013", "Introduction to Climate", "geography"),
                    s("geog_y2_s1_gees2012", "Introduction to Computer Applications in Gees", "geography"),
                    s("geog_y2_s1_gees2011", "Introduction to Geographic Thought", "geography")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("geog_y2_s2_gees2025", "Agroecology and Farming System", "geography"),
                    s("geog_y2_s2_gees2023", "Applied Climatology", "geography"),
                    s("geog_y2_s2_gees2022", "Cartography and Map Reading", "geography"),
                    s("geog_y2_s2_gees2026", "Cultural and Social Geography", "geography"),
                    s("geog_y2_s2_gees2024", "Environmental Hydrology", "geography"),
                    s("geog_y2_s2_gees2021", "Quantitative Techniques and Spatial Analysis", "geography")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("geog_y3_s1_gees3011", "Development Geography", "geography"),
                    s("geog_y3_s1_gees3015", "Geography of Natural Resources Analysis and Management", "geography"),
                    s("geog_y3_s1_gees3012", "Geography of Population and Settlement", "geography"),
                    s("geog_y3_s1_gees3014", "Introduction to Gis", "geography"),
                    s("geog_y3_s1_gees3013", "Introduction to Surveying", "geography"),
                    s("geog_y3_s1_gees3016", "Soil Geography", "geography")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("geog_y3_s2_gees3022", "Applied Gis", "geography"),
                    s("geog_y3_s2_gees3023", "Fundamentals of Remote Sensing", "geography"),
                    s("geog_y3_s2_gees3024", "Geography of Transport and Development", "geography"),
                    s("geog_y3_s2_gees3026", "Research Methods in Geography and Environmental Studies", "geography"),
                    s("geog_y3_s2_gees3021", "Terrain Analysis and Land Use Planning", "geography"),
                    s("geog_y3_s2_gees3025", "Urban Geography", "geography")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("geog_y4_s1_gees4015", "Biogeography", "geography"),
                    s("geog_y4_s1_gees4014", "Environmental Policy Ethics and Governance", "geography"),
                    s("geog_y4_s1_gees4012", "Geography of Tourism and Development", "geography"),
                    s("geog_y4_s1_gees4013", "Land Administration and Registration", "geography"),
                    s("geog_y4_s1_gees4016", "Project Design and Management in Gees", "geography"),
                    s("geog_y4_s1_gees4011", "Urban and Regional Planning", "geography")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("geog_y4_s2_gees4024", "Environmental Hazard and Risk Management", "geography"),
                    s("geog_y4_s2_gees4025", "Environmental Impact Assessment", "geography"),
                    s("geog_y4_s2_gees4023", "Livelihood and Food Security", "geography"),
                    s("geog_y4_s2_gees4022", "Political Geography", "geography"),
                    s("geog_y4_s2_gees4021", "Seminar On Contemporary Geographical Issues", "geography"),
                    s("geog_y4_s2_gees4026", "Senior Essay", "geography")
                )
            )
        )

        dept == "History and Heritage Management" -> listOf(
            "Year 1" to listOf(
                ("Semester 2" to "Sem 2") to listOf(
                    s("hist_y1_s2_hist1012", "History of Ethiopia and the Horn", "history")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("hist_y2_s1_hihm2041", "Ancient and Medieval World to 1500", "history"),
                    s("hist_y2_s1_hihm2031", "Early History of Africa to 1500", "history"),
                    s("hist_y2_s1_hihm2111", "Ethiopia and the Horn to 1270", "history"),
                    s("hist_y2_s1_hihm1011", "Introduction to History and Historiography", "history")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("hist_y2_s2_hihm2112", "Ethiopia and the Horn 1270 1527", "history"),
                    s("hist_y2_s2_hihm1021", "Peoples Polities and Cultures in Ethiopia and the Horn", "history"),
                    s("hist_y2_s2_hihm2551", "Philosophy of History and Historiography", "history"),
                    s("hist_y2_s2_hihm2046", "Survey of the Islamic World to 1918", "history")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("hist_y3_s1_hihm2222", "Africa 1500 1884", "history"),
                    s("hist_y3_s1_hihm3111", "Ethiopia and the Horn 1527 1896", "history"),
                    s("hist_y3_s1_hihm2044", "Survey of Americas History 1800 1945", "history"),
                    s("hist_y3_s1_hihm2045", "Survey of Asian History 1850 1945", "history"),
                    s("hist_y3_s1_hihm2042", "Survey of European History 1500 1850S", "history")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("hist_y3_s2_hihm2033", "Africa From Colonialism to Independence 1850S 1960S", "history"),
                    s("hist_y3_s2_hihm3112", "Ethiopia and the Horn 1896 1941", "history"),
                    s("hist_y3_s2_hihm2662", "Historical Research Methods II", "history"),
                    s("hist_y3_s2_hihm2047", "The Middle East Since 1918", "history"),
                    s("hist_y3_s2_hihm3332", "The Modern World 1848 1945", "history")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("hist_y4_s1_hihm2034", "Change and Continuity in History of Africa Since 1960S", "history"),
                    s("hist_y4_s1_hihm3771", "Cultural Heritage Management", "history"),
                    s("hist_y4_s1_hihm4111", "Ethiopia and the Horn 1941 1974", "history"),
                    s("hist_y4_s1_hihm2048", "Global Developments Since 1945", "history"),
                    s("hist_y4_s1_hihm1023", "History of Ethiopian Women", "history"),
                    s("hist_y4_s1_hihm3881", "History of Hydro Politics in the Nile Basin to 1959", "history"),
                    s("hist_y4_s1_hihm3051", "Introduction to Archaeology", "history"),
                    s("hist_y4_s1_hihm3055", "Introduction to Museology", "history"),
                    s("hist_y4_s1_hihm3056", "Records and Archival Management", "history")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("hist_y4_s2_hihm3052", "Archaeology of Ethiopia and the Horn", "history"),
                    s("hist_y4_s2_hihm1027", "Ethiopia and Its Neighbours Since 1820S", "history"),
                    s("hist_y4_s2_hihm4112", "Ethiopia and the Horn 1974 1995", "history"),
                    s("hist_y4_s2_hihm4771", "Heritage Conservation and Management in Ethiopia", "history"),
                    s("hist_y4_s2_hihm3059", "Introduction to Ethiopian Arts and Visual Culture", "history"),
                    s("hist_y4_s2_hihm2036", "Major Issues in Contemporary Africa", "history"),
                    s("hist_y4_s2_hihm4772", "Tourism Resources and Tourism Management in Ethiopia", "history")
                )
            )
        )

        dept == "Hotel Management (Hospitality)" -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("hotel_y2_s1_tohm2031", "Hotel French I Foreign Language I", "business"),
                    s("hotel_y2_s1_tohm2051", "Introduction to Food and Nutrition", "business"),
                    s("hotel_y2_s1_tohm2012", "Introduction to Hotel Operations", "business"),
                    s("hotel_y2_s1_mgmt2091", "Introduction to Management", "business"),
                    s("hotel_y2_s1_tohm2011", "Introduction to Travel and Tourism", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("hotel_y2_s2_tohm2061", "Front Office Management I", "business"),
                    s("hotel_y2_s2_tohm2071", "Fundamentals of Accounting for Tourism and Hotel", "business"),
                    s("hotel_y2_s2_tohm2032", "Hotel French II Foreign Language II", "business"),
                    s("hotel_y2_s2_tohm2062", "Housekeeping Management I", "business"),
                    s("hotel_y2_s2_tohm2033", "Tourism and Hotel Information System", "business")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("hotel_y3_s1_stat3111", "Business Statistics", "business"),
                    s("hotel_y3_s1_tohm3035", "Customer Care", "business"),
                    s("hotel_y3_s1_tohm3063", "Front Office Management II", "business"),
                    s("hotel_y3_s1_tohm3064", "Housekeeping Management II", "business"),
                    s("hotel_y3_s1_mgmt3092", "Human Resource Management", "business"),
                    s("hotel_y3_s1_tohm3034", "Marketing for Tourism and Hospitality", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("hotel_y3_s2_tohm3054", "Food Hygiene and Sanitation", "business"),
                    s("hotel_y3_s2_tohm3052", "Food and Beverage Preparation Management I", "business"),
                    s("hotel_y3_s2_tohm3053", "Food and Beverage Service Management I", "business"),
                    s("hotel_y3_s2_tohm3081", "Research Method in Tourism and Hotel", "business")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("hotel_y4_s1_llm4121", "Business Law", "business"),
                    s("hotel_y4_s1_tohm4036", "Event Management", "business"),
                    s("hotel_y4_s1_tohm4055", "Food and Beverage Preparation Management II", "business"),
                    s("hotel_y4_s1_tohm4056", "Food and Beverage Service Management II", "business"),
                    s("hotel_y4_s1_tohm4082", "Internship for Tourism and Hotel", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("hotel_y4_s2_mgmt3171", "Entrepreneurship and Enterprise Development", "business"),
                    s("hotel_y4_s2_tohm4057", "Food and Beverage Control", "business"),
                    s("hotel_y4_s2_tohm4040", "Hospitality Management and Strategy", "business"),
                    s("hotel_y4_s2_tohm4065", "Hotel Maintenance and Engineering", "business"),
                    s("hotel_y4_s2_tohm4026", "Sustainable Tourism Management Green Hotel", "business"),
                    s("hotel_y4_s2_tohm4072", "Tourism Economics", "business")
                )
            )
        )

        dept == "Journalism and Communication" -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("journ_y2_s1_joco2013", "Development Journalism", "english"),
                    s("journ_y2_s1_joco2031", "English for Journalists", "english"),
                    s("journ_y2_s1_joco2021", "Introduction to Communication", "english"),
                    s("journ_y2_s1_joco2011", "Introduction to Journalism", "english"),
                    s("journ_y2_s1_joco2041", "Introduction to Public Relations", "english"),
                    s("journ_y2_s1_joco2012", "Survey of Ethiopian Mass Media", "english")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("journ_y2_s2_joco2081", "Broadcast News Writing and Reporting", "english"),
                    s("journ_y2_s2_joco2024", "Development Communication", "english"),
                    s("journ_y2_s2_joco2022", "Intercultural Communication", "english"),
                    s("journ_y2_s2_joco2032", "Media Translation", "english"),
                    s("journ_y2_s2_joco2014", "Media and Information Literacy", "english"),
                    s("journ_y2_s2_joco2061", "News Writing and Reporting for Print", "english")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("journ_y3_s1_joco2043", "Advertising and Social Marketing", "english"),
                    s("journ_y3_s1_joco3023", "Communication Theories", "english"),
                    s("journ_y3_s1_joco3066", "Feature Writing", "english"),
                    s("journ_y3_s1_joco3064", "Online Journalism and Social Media", "english"),
                    s("journ_y3_s1_joco3062", "Photo Journalism", "english"),
                    s("journ_y3_s1_joco3042", "Public Relations Theories and Practices", "english"),
                    s("journ_y3_s1_joco3067", "Specialized Reporting", "english")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("journ_y3_s2_joco4082", "Broadcast News Production", "english"),
                    s("journ_y3_s2_joco3072", "Data Journalism", "english"),
                    s("journ_y3_s2_joco3065", "Investigative Journalism", "english"),
                    s("journ_y3_s2_joco3051", "Media Law and Ethics", "english"),
                    s("journ_y3_s2_joco3071", "Media and Communication Research Methods", "english"),
                    s("journ_y3_s2_joco3063", "Publication Layout and Design", "english")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("journ_y4_s1_joco4083", "Broadcast Program Production", "english"),
                    s("journ_y4_s1_joco4070", "Global Journalism", "english"),
                    s("journ_y4_s1_joco4027", "Health Communication", "english"),
                    s("journ_y4_s1_joco4052", "Media Management", "english"),
                    s("journ_y4_s1_joco4067", "Newspaper Production", "english")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("journ_y4_s2_joco4084", "Broadcast Documentary Production", "english"),
                    s("journ_y4_s2_joco4026", "Communication and Conflict Management", "english"),
                    s("journ_y4_s2_joco4015", "Digital Journalism Production", "english"),
                    s("journ_y4_s2_joco4025", "International Communication", "english"),
                    s("journ_y4_s2_joco4068", "Magazine Production", "english")
                )
            )
        )

        dept == "Mathematics" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("math_y1_s1_math1011", "Mathematics for Natural Sciences", "maths")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("math_y2_s1_math2011", "Calculus I", "maths"),
                    s("math_y2_s1_math1012", "Fundamental Concepts of Algebra", "maths"),
                    s("math_y2_s1_comp2011", "Introduction to Computer Science", "maths"),
                    s("math_y2_s1_stat2011", "Introduction to Statistics", "maths")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("math_y2_s2_math2013", "Calculus II", "maths"),
                    s("math_y2_s2_math2015", "Fundamental Concepts of Geometry", "maths"),
                    s("math_y2_s2_comp2012", "Fundamentals of Programming", "maths"),
                    s("math_y2_s2_math2012", "Introduction to Combinatorics and Graph Theory", "maths"),
                    s("math_y2_s2_math2014", "Linear Algebra I", "maths"),
                    s("math_y2_s2_stat2012", "Statistics and Probability", "maths")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("math_y3_s1_math3013", "Calculus of Functions of Several Variables", "maths"),
                    s("math_y3_s1_math3014", "Linear Algebra II", "maths"),
                    s("math_y3_s1_math3015", "Logic and Set Theory", "maths"),
                    s("math_y3_s1_math3012", "Number Theory", "maths"),
                    s("math_y3_s1_math3011", "Transformation Geometry", "maths")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("math_y3_s2_math3023", "Computational and Typesetting Software", "maths"),
                    s("math_y3_s2_math3024", "Financial Mathematics I", "maths"),
                    s("math_y3_s2_math3022", "Linear Optimization", "maths"),
                    s("math_y3_s2_math3025", "Modern Algebra I", "maths"),
                    s("math_y3_s2_math3021", "Numerical Analysis I", "maths"),
                    s("math_y3_s2_math3026", "Ordinary Differential Equations", "maths")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("math_y4_s1_math4013", "Advanced Calculus of One Variable", "maths"),
                    s("math_y4_s1_math4011", "Calculus of Functions of Complex Variables", "maths"),
                    s("math_y4_s1_math4016", "Introduction to Real Analysis", "maths"),
                    s("math_y4_s1_math4014", "Introduction to Research Methods in Mathematics", "maths"),
                    s("math_y4_s1_math4015", "Modern Algebra II", "maths"),
                    s("math_y4_s1_math4012", "Partial Differential Equations", "maths")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("math_y4_s2_math4023", "Fundamentals of Database Systems", "maths"),
                    s("math_y4_s2_math4022", "Fundamentals of Machine Learning", "maths"),
                    s("math_y4_s2_math4026", "Introduction to Cryptography", "maths"),
                    s("math_y4_s2_math4024", "Introduction to Topology", "maths"),
                    s("math_y4_s2_math4021", "Mathematical Modeling", "maths"),
                    s("math_y4_s2_math4025", "Operations Research", "maths"),
                    s("math_y4_s2_math4027", "Undergraduate Mathematics Research Project", "maths")
                )
            )
        )

        dept == "Nursing (BSc Comprehensive Nursing)" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("nurs_y1_s1_psyc1032", "General Psychology and Sociology for Nurses", "biology"),
                    s("nurs_y1_s1_anat1051", "Human Anatomy", "biology"),
                    s("nurs_y1_s1_phys1052", "Human Physiology", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("nurs_y1_s2_bioc1053", "Biochemistry", "biology"),
                    s("nurs_y1_s2_nurs2071", "Foundation of Nursing I", "biology"),
                    s("nurs_y1_s2_mbio1061", "Medical Microbiology Immunology and Parasitology", "biology"),
                    s("nurs_y1_s2_nurs1064", "Pathophysiology", "biology")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("nurs_y2_s1_nurs2073", "First Aid and Emergency Nursing", "biology"),
                    s("nurs_y2_s1_nurs2074", "Foundation of Nursing II", "biology"),
                    s("nurs_y2_s1_nurs2072", "Nursing Health Assessment", "biology"),
                    s("nurs_y2_s1_phar2081", "Pharmacology for Nurses", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("nurs_y2_s2_comh2101", "Biostatistics and Measurement of Health and Disease", "biology"),
                    s("nurs_y2_s2_nurs2094", "Communicable Disease Control", "biology"),
                    s("nurs_y2_s2_nurs2091", "Community Health Nursing", "biology"),
                    s("nurs_y2_s2_enva2092", "Environmental Health", "biology"),
                    s("nurs_y2_s2_comh2102", "Epidemiology", "biology"),
                    s("nurs_y2_s2_comh2093", "Health Promotion and Disease Prevention", "biology"),
                    s("nurs_y2_s2_nurs3122", "Medical Surgical Nursing I", "biology")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("nurs_y3_s1_nurs4191", "Community Based Training Program and Team Training Program", "biology"),
                    s("nurs_y3_s1_nurs3131", "Maternity and Reproductive Health Nursing", "biology"),
                    s("nurs_y3_s1_nurs3123", "Medical Surgical Nursing II", "biology"),
                    s("nurs_y3_s1_nurs3121", "Nutrition in Health and Illness", "biology"),
                    s("nurs_y3_s1_nurs3172", "Professional Nursing Ethics", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("nurs_y3_s2_nurs3151", "Mental Health Nursing", "biology"),
                    s("nurs_y3_s2_nurs2111", "Nursing Education and Curriculum Development", "biology"),
                    s("nurs_y3_s2_nurs3171", "Nursing Leadership and Management", "biology"),
                    s("nurs_y3_s2_nurs3161", "Operating Room and Perioperative Nursing", "biology"),
                    s("nurs_y3_s2_nurs3141", "Pediatric and Child Health Nursing", "biology")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("nurs_y4_s1_nurs4211", "Geriatric Oncology and Palliative Nursing", "biology"),
                    s("nurs_y4_s1_nurs4182", "Health Service Management and Health Economics", "biology"),
                    s("nurs_y4_s1_nurs4201", "Medical Nursing Internship", "biology"),
                    s("nurs_y4_s1_nurs4181", "Nursing Research Methods", "biology"),
                    s("nurs_y4_s1_nurs4202", "Surgical Nursing Internship", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("nurs_y4_s2_nurs4203", "Maternity Nursing Internship", "biology"),
                    s("nurs_y4_s2_nurs4204", "Pediatric Nursing Internship", "biology"),
                    s("nurs_y4_s2_nurs4183", "Student Research Project", "biology")
                )
            )
        )

        dept == "Pharmacy (BPharm)" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("pharm_y1_s1_chem1054", "General and Organic Chemistry for Pharmacy", "chemistry"),
                    s("pharm_y1_s1_anat1051", "Human Anatomy and Histology", "chemistry"),
                    s("pharm_y1_s1_phys1052", "Human Physiology", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("pharm_y1_s2_bioc1053", "Biochemistry", "chemistry"),
                    s("pharm_y1_s2_mbio1053", "Microbiology Immunology and Parasitology", "chemistry")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("pharm_y2_s1_comh2061", "Biostatistics", "chemistry"),
                    s("pharm_y2_s1_phar2081", "Chemistry of Natural Products", "chemistry"),
                    s("pharm_y2_s1_path2054", "General Pathology and Pathophysiology", "chemistry"),
                    s("pharm_y2_s1_phar2091", "Integrated Physical Pharmacy and Pharmaceutics I", "chemistry"),
                    s("pharm_y2_s1_phar2071", "Introduction to Pharmacy", "chemistry"),
                    s("pharm_y2_s1_phar2072", "Pharmaceutical Calculations", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("pharm_y2_s2_comh2062", "Epidemiology and Pharmacoepidemiology", "chemistry"),
                    s("pharm_y2_s2_phar2092", "Integrated Physical Pharmacy and Pharmaceutics II", "chemistry"),
                    s("pharm_y2_s2_phar2111", "Medicinal Chemistry I", "chemistry"),
                    s("pharm_y2_s2_phar2082", "Pharmacognosy and Alternative Medicine", "chemistry"),
                    s("pharm_y2_s2_phar2101", "Pharmacology I", "chemistry")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("pharm_y3_s1_phar3103", "Applied Toxicology", "chemistry"),
                    s("pharm_y3_s1_phar3121", "Pharmaceutical Analysis I", "chemistry"),
                    s("pharm_y3_s1_phar3102", "Pharmacology II", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("pharm_y3_s2_phar3151", "Biopharmaceutics and Clinical Pharmacokinetics", "chemistry"),
                    s("pharm_y3_s2_phar3144", "Drug Supply Management and Medical Supplies", "chemistry"),
                    s("pharm_y3_s2_phar3131", "Industrial Pharmacy and Biological Products", "chemistry"),
                    s("pharm_y3_s2_phar3112", "Medicinal Chemistry II", "chemistry"),
                    s("pharm_y3_s2_phar3122", "Pharmaceutical Analysis II", "chemistry"),
                    s("pharm_y3_s2_phar3142", "Pharmacoeconomics and Social Pharmacy", "chemistry")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("pharm_y4_s1_phar4161", "Integrated Pharmacotherapeutics I", "chemistry"),
                    s("pharm_y4_s1_phar4162", "Integrated Pharmacotherapeutics II", "chemistry"),
                    s("pharm_y4_s1_phar4174", "Pharmacy Practice and Communication Skills", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("pharm_y4_s2_phar4171", "Drug Informatics and Drug Information Services", "chemistry"),
                    s("pharm_y4_s2_phar4181", "Health Research Methods and Student Research Project", "chemistry"),
                    s("pharm_y4_s2_phar4163", "Integrated Pharmacotherapeutics III", "chemistry"),
                    s("pharm_y4_s2_phar4164", "Integrated Pharmacotherapeutics IV", "chemistry"),
                    s("pharm_y4_s2_phar4172", "Pharmacy Law and Professional Ethics", "chemistry")
                )
            ),
            "Year 5" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("pharm_y5_s1_phar5171", "Internal Medicine Clerkship", "chemistry"),
                    s("pharm_y5_s1_phar5172", "Pediatrics Clerkship", "chemistry")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("pharm_y5_s2_phar5173", "Ambulatory Care Clerkship", "chemistry"),
                    s("pharm_y5_s2_phar5174", "Hospital and Community Pharmacy Clerkship", "chemistry")
                )
            )
        )

        dept == "Philosophy" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("phil_y1_s1_phil1051", "Epistemology I Knowledge and Belief", "psychology"),
                    s("phil_y1_s1_phil1071", "Ethiopian Philosophy", "psychology"),
                    s("phil_y1_s1_phil1011", "Introduction to Philosophy", "psychology"),
                    s("phil_y1_s1_phil1021", "Logic and Critical Thinking", "psychology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("phil_y1_s2_phil1061", "African Philosophy", "psychology"),
                    s("phil_y1_s2_phil1031", "Ancient Greek Philosophy", "psychology"),
                    s("phil_y1_s2_phil1041", "Moral Philosophy Ethics I", "psychology"),
                    s("phil_y1_s2_phil1081", "Philosophy of Religion", "psychology")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("phil_y2_s1_phil2011", "Medieval Philosophy", "psychology"),
                    s("phil_y2_s1_phil2021", "Modern Philosophy Descartes to Kant", "psychology"),
                    s("phil_y2_s1_phil2051", "Philosophy of Mind", "psychology"),
                    s("phil_y2_s1_phil2071", "Philosophy of Science", "psychology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("phil_y2_s2_phil2061", "Aesthetics and Philosophy of Art", "psychology"),
                    s("phil_y2_s2_phil2041", "Metaphysics", "psychology"),
                    s("phil_y2_s2_phil2031", "Political Philosophy", "psychology"),
                    s("phil_y2_s2_phil2081", "Symbolic Logic", "psychology")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("phil_y3_s1_phil3031", "Analytic Philosophy", "psychology"),
                    s("phil_y3_s1_phil3011", "Existentialism and Philosophy of Existence", "psychology"),
                    s("phil_y3_s1_phil3071", "Philosophy of Education", "psychology"),
                    s("phil_y3_s1_phil3051", "Philosophy of Language", "psychology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("phil_y3_s2_phil3081", "Comparative and Eastern Philosophy", "psychology"),
                    s("phil_y3_s2_phil3041", "Continental Philosophy", "psychology"),
                    s("phil_y3_s2_phil3021", "Phenomenology", "psychology"),
                    s("phil_y3_s2_phil3061", "Social Philosophy", "psychology")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("phil_y4_s1_phil4011", "Contemporary Ethics and Bioethics", "psychology"),
                    s("phil_y4_s1_phil4031", "Environmental Ethics", "psychology"),
                    s("phil_y4_s1_phil4051", "Postcolonial and Decolonial Philosophy", "psychology"),
                    s("phil_y4_s1_phil4071", "Research Methods and Philosophical Writing", "psychology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("phil_y4_s2_phil4041", "Feminist Philosophy", "psychology"),
                    s("phil_y4_s2_phil4061", "Philosophy of Development and Global Ethics", "psychology"),
                    s("phil_y4_s2_phil4021", "Philosophy of Law", "psychology"),
                    s("phil_y4_s2_phil4081", "Senior Thesis in Philosophy", "psychology")
                )
            )
        )

        dept == "Public Health" -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("pubh_y2_s1_bioc2054", "Biochemistry", "biology"),
                    s("pubh_y2_s1_anat2051", "Embryology and Histology", "biology"),
                    s("pubh_y2_s1_pubh2071", "Health Ethics and Legal Medicine", "biology"),
                    s("pubh_y2_s1_anat2052", "Human Anatomy", "biology"),
                    s("pubh_y2_s1_phys2053", "Human Physiology", "biology"),
                    s("pubh_y2_s1_pubh2081", "Introduction to Public Health", "biology"),
                    s("pubh_y2_s1_mbio2055", "Medical Microbiology", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("pubh_y2_s2_pubh2083", "Disaster Prevention and Preparedness", "biology"),
                    s("pubh_y2_s2_pubh2082", "Environmental Health and Ecology", "biology"),
                    s("pubh_y2_s2_pubh2073", "Health Economics", "biology"),
                    s("pubh_y2_s2_pubh2072", "Health Service Management", "biology"),
                    s("pubh_y2_s2_pubh2062", "Human Nutrition", "biology"),
                    s("pubh_y2_s2_path2056", "Human Pathology", "biology"),
                    s("pubh_y2_s2_para2057", "Medical Parasitology", "biology"),
                    s("pubh_y2_s2_phar2058", "Pharmacology", "biology"),
                    s("pubh_y2_s2_pubh2063", "Population and Development", "biology"),
                    s("pubh_y2_s2_phnu2061", "Reproductive Health", "biology")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("pubh_y3_s1_pubh3101", "Biostatistics", "biology"),
                    s("pubh_y3_s1_clab3111", "Clinical Laboratory Methods", "biology"),
                    s("pubh_y3_s1_pubh3102", "Epidemiology", "biology"),
                    s("pubh_y3_s1_pubh3084", "Health Education", "biology"),
                    s("pubh_y3_s1_pubh3103", "Health Informatics", "biology"),
                    s("pubh_y3_s1_phyd3113", "Physical Diagnosis and Nursing Art", "biology"),
                    s("pubh_y3_s1_pubh3104", "Research Methods", "biology")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("pubh_y3_s2_pubh3091", "Community Based Training Program", "biology"),
                    s("pubh_y3_s2_imed3121", "Internal Medicine I", "biology"),
                    s("pubh_y3_s2_obgy3124", "Obstetrics and Gynaecology I", "biology"),
                    s("pubh_y3_s2_paed3123", "Pediatrics I", "biology"),
                    s("pubh_y3_s2_surg3122", "Surgery I", "biology")
                )
            ),
            "Year 4" to listOf(
                ("Semester 2" to "Sem 2") to listOf(
                    s("pubh_y4_s2_pubh4092", "Community Health Attachment and Team Training", "biology"),
                    s("pubh_y4_s2_pubh4105", "Student Research Project", "biology")
                )
            )
        )

        dept == "Social Work" -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("socw_y2_s1_gcbsw2061", "Diversity and Social Work", "groups"),
                    s("socw_y2_s1_gcbsw2041", "Field Education I", "groups"),
                    s("socw_y2_s1_gcbsw2011", "Introduction to Social Work", "groups"),
                    s("socw_y2_s1_gcbsw2021", "Methods of Social Work Practice I", "groups"),
                    s("socw_y2_s1_gcbsw2071", "Quantitative Research Methods", "groups"),
                    s("socw_y2_s1_gcbsw2051", "Statistics for Social Workers", "groups"),
                    s("socw_y2_s1_gcbsw2031", "Theories of Human Behavior and the Social Environment", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("socw_y2_s2_gcbsw2062", "Communication and Writing Skills in Social Work", "groups"),
                    s("socw_y2_s2_gcbsw2052", "Contemporary Social Issues and Social Work", "groups"),
                    s("socw_y2_s2_gcbsw2032", "Gender and Social Work", "groups"),
                    s("socw_y2_s2_gcbsw2012", "Methods of Social Work Practice II", "groups"),
                    s("socw_y2_s2_gcbsw2022", "Qualitative Research Methods", "groups"),
                    s("socw_y2_s2_gcbsw2042", "Social Policy Practice", "groups")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("socw_y3_s1_gcbsw3021", "Field Education II", "groups"),
                    s("socw_y3_s1_gcbsw3051", "Health Social Work", "groups"),
                    s("socw_y3_s1_gcbsw3031", "Organizational Management and Leadership", "groups"),
                    s("socw_y3_s1_gcbsw3041", "Project Designing and Management", "groups"),
                    s("socw_y3_s1_gcbsw3061", "Psychiatric Social Work", "groups"),
                    s("socw_y3_s1_gcbsw3011", "Social Welfare Services", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("socw_y3_s2_gcbsw3032", "Case Management", "groups"),
                    s("socw_y3_s2_gcbsw3062", "Community Health", "groups"),
                    s("socw_y3_s2_gcbsw3012", "Community Mobilization and Organization", "groups"),
                    s("socw_y3_s2_gcbsw3042", "Counselling in Social Work", "groups"),
                    s("socw_y3_s2_gcbsw3052", "Forensic Social Work", "groups"),
                    s("socw_y3_s2_gcbsw3022", "Social Change and Social Development", "groups")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("socw_y4_s1_gcbsw4011", "Field Education III", "groups"),
                    s("socw_y4_s1_gcbsw4061", "Law in Social Work", "groups"),
                    s("socw_y4_s1_gcbsw4031", "Migration and Refugee Studies", "groups"),
                    s("socw_y4_s1_gcbsw4041", "Population Studies", "groups"),
                    s("socw_y4_s1_gcbsw4051", "Rehabilitation Services and Disability", "groups"),
                    s("socw_y4_s1_gcbsw4021", "Working With Children and Families", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("socw_y4_s2_gcbsw4012", "Criminal Justice and Correctional Administration", "groups"),
                    s("socw_y4_s2_gcbsw4032", "Field Education IV", "groups"),
                    s("socw_y4_s2_gcbsw4042", "Gerontology", "groups"),
                    s("socw_y4_s2_gcbsw4022", "School Social Work", "groups"),
                    s("socw_y4_s2_gcbsw4052", "Senior Paper", "groups")
                )
            )
        )

        dept == "Sociology" -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("soci_y2_s1_soci2011", "Introduction to Sociology", "groups"),
                    s("soci_y2_s1_soci2031", "Social Institutions I Sociology of Family Education and Religion", "groups"),
                    s("soci_y2_s1_soci2041", "Sociology of Ethiopian Societies", "groups"),
                    s("soci_y2_s1_soci2021", "Sociology of Peace and Conflict", "groups"),
                    s("soci_y2_s1_soci2071", "Sociology of Social Change", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("soci_y2_s2_soci2061", "Media Communications and Culture", "groups"),
                    s("soci_y2_s2_soci2032", "Social Institutions II Political Sociology and Sociology of Law", "groups"),
                    s("soci_y2_s2_soci2051", "Sociological Theories I Classical Perspectives", "groups"),
                    s("soci_y2_s2_soci2091", "Sociology of Modernization and Development", "groups"),
                    s("soci_y2_s2_soci2081", "Sociology of Population", "groups")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("soci_y3_s1_soci3031", "Economic Sociology", "groups"),
                    s("soci_y3_s1_soci2082", "Population Movement Migration and Resettlement", "groups"),
                    s("soci_y3_s1_soci3021", "Social Research Methods I Qualitative Research Methods", "groups"),
                    s("soci_y3_s1_soci2052", "Sociological Theories II Contemporary Perspectives", "groups"),
                    s("soci_y3_s1_soci2062", "Sociology of Tourism", "groups"),
                    s("soci_y3_s1_soci3011", "Statistics for Sociologists I Introduction Basic Statistics", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("soci_y3_s2_soci3041", "Medical Sociology", "groups"),
                    s("soci_y3_s2_soci3051", "Rural Sociology and Rural Development", "groups"),
                    s("soci_y3_s2_soci3022", "Social Research Methods II Quantitative Research Methods", "groups"),
                    s("soci_y3_s2_soci3032", "Sociology of Work Industry and Organizations", "groups"),
                    s("soci_y3_s2_soci3012", "Statistics for Sociologists II Statistical Application in Sociology", "groups"),
                    s("soci_y3_s2_soci3052", "Urban Sociology", "groups")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("soci_y4_s1_soci4041", "Environmental Sociology", "groups"),
                    s("soci_y4_s1_soci4031", "Globalization Social Movements and Civil Society", "groups"),
                    s("soci_y4_s1_soci4061", "Senior Essay Research Proposal Writing", "groups"),
                    s("soci_y4_s1_soci4021", "Social Policy and Planning", "groups"),
                    s("soci_y4_s1_soci4051", "Social Problems and Methods of Intervention I", "groups"),
                    s("soci_y4_s1_soci4011", "Sociology of Deviance", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("soci_y4_s2_soci4012", "Criminology and Correctional Administration", "groups"),
                    s("soci_y4_s2_soci4022", "Project Design and Management", "groups"),
                    s("soci_y4_s2_soci4062", "Senior Essay Field Work and Write Up", "groups"),
                    s("soci_y4_s2_soci4032", "Social Identities Class Ethnicity and Nationalism", "groups"),
                    s("soci_y4_s2_soci4052", "Social Problems and Methods of Interventions II Application of Sociological Knowledge", "groups"),
                    s("soci_y4_s2_soci4071", "Sociology of Gender", "groups")
                )
            )
        )

        dept == "Statistics" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("stat_y1_s1_stat1011", "Basic Statistics", "analytics"),
                    s("stat_y1_s1_math1011", "Calculus for Statistics I", "analytics"),
                    s("stat_y1_s1_comp1031", "Introduction to Computing and Data Handling", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("stat_y1_s2_stat1012", "Introduction to Probability Theory", "analytics"),
                    s("stat_y1_s2_math1012", "Linear Algebra for Statistics", "analytics"),
                    s("stat_y1_s2_stat1013", "Statistical Methods", "analytics")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("stat_y2_s1_stat2901", "Regression Analysis", "analytics"),
                    s("stat_y2_s1_stat2091", "Sampling Theory", "analytics"),
                    s("stat_y2_s1_stat2081", "Statistical Computing I Spss", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("stat_y2_s2_stat2903", "Nonparametric Statistics", "analytics"),
                    s("stat_y2_s2_stat2904", "Numerical Methods for Statistics", "analytics"),
                    s("stat_y2_s2_stat2082", "Statistical Computing II R and Sas", "analytics"),
                    s("stat_y2_s2_stat2902", "Survey Sampling Practice and Research Methods", "analytics"),
                    s("stat_y2_s2_stat2102", "Time Series Analysis", "analytics")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("stat_y3_s1_stat3101", "Biostatistics and Epidemiology", "analytics"),
                    s("stat_y3_s1_stat3905", "Design and Analysis of Experiments", "analytics"),
                    s("stat_y3_s1_stat3131", "Econometrics", "analytics"),
                    s("stat_y3_s1_stat3133", "Introduction to Multivariate Methods", "analytics"),
                    s("stat_y3_s1_stat3914", "Official Statistics and Survey Practice", "analytics"),
                    s("stat_y3_s1_stat3908", "Operations Research", "analytics"),
                    s("stat_y3_s1_stat3121", "Statistical Theory of Distributions", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("stat_y3_s2_stat3909", "Actuarial Statistics", "analytics"),
                    s("stat_y3_s2_stat3911", "Applied Spatial Statistics", "analytics"),
                    s("stat_y3_s2_stat3910", "Bayesian Statistics", "analytics"),
                    s("stat_y3_s2_stat3906", "Categorical Data Analysis", "analytics"),
                    s("stat_y3_s2_stat3142", "Demography", "analytics"),
                    s("stat_y3_s2_stat3915", "Research Project in Statistics", "analytics"),
                    s("stat_y3_s2_stat3172", "Social and Economic Statistics", "analytics"),
                    s("stat_y3_s2_stat3122", "Statistical Inference", "analytics"),
                    s("stat_y3_s2_stat3913", "Statistical Learning and Data Mining", "analytics"),
                    s("stat_y3_s2_stat3907", "Statistical Quality Control", "analytics"),
                    s("stat_y3_s2_stat3912", "Survival Analysis", "analytics")
                )
            )
        )

        dept == "Tourism Management" -> listOf(
            "Year 1" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("tour_y1_s1_tmgt1031", "Introduction to Hotel Operations", "business"),
                    s("tour_y1_s1_mgmt1101", "Introduction to Management", "business"),
                    s("tour_y1_s1_tmgt1032", "Introduction to Travel and Tourism", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("tour_y1_s2_tmgt1042", "Cultural Tourism Resources of Ethiopia", "business"),
                    s("tour_y1_s2_tmgt1041", "Natural Tourism Resources of Ethiopia", "business"),
                    s("tour_y1_s2_tmgt1043", "Tourism Geography", "business")
                )
            ),
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("tour_y2_s1_tmgt2055", "Cultural Heritage Management", "business"),
                    s("tour_y2_s1_tmgt2054", "Ecotourism and Biodiversity Conservation", "business"),
                    s("tour_y2_s1_mgmt2151", "Human Resource Management", "business"),
                    s("tour_y2_s1_tmgt2053", "Sustainable Tourism Management", "business"),
                    s("tour_y2_s1_tmgt2052", "Tourism Destination Development and Management", "business"),
                    s("tour_y2_s1_tmgt2051", "Tourism Development Policy and Planning", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("tour_y2_s2_tmgt2056", "Case Studies of Selected Tourism Destinations", "business"),
                    s("tour_y2_s2_tmgt2063", "Computer Reservation System", "business"),
                    s("tour_y2_s2_tmgt2064", "Front Office Management", "business"),
                    s("tour_y2_s2_tmgt2062", "Fundamentals of Transportation", "business"),
                    s("tour_y2_s2_stat2131", "Introduction to Statistics", "business"),
                    s("tour_y2_s2_tmgt2065", "Principles and Practices of Tour Guiding", "business"),
                    s("tour_y2_s2_tmgt2066", "Tourism Legislation and Professional Ethics", "business"),
                    s("tour_y2_s2_tmgt2061", "Travel Agency and Tour Operation Management", "business")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("tour_y3_s1_tmgt3091", "Internship", "business"),
                    s("tour_y3_s1_tmgt3075", "Mice Tourism and Event Management", "business"),
                    s("tour_y3_s1_tmgt3092", "Research Methods in Tourism", "business"),
                    s("tour_y3_s1_tmgt3071", "Tourism Marketing", "business"),
                    s("tour_y3_s1_tmgt3073", "Tourism Promotion", "business"),
                    s("tour_y3_s1_tmgt3072", "Tourist Behavior", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("tour_y3_s2_tmgt3074", "Customer Care and Service", "business"),
                    s("tour_y3_s2_tmgt3076", "English for Travel and Tourism", "business"),
                    s("tour_y3_s2_mgmt3171", "Entrepreneurship and Enterprise Development", "business"),
                    s("tour_y3_s2_tmgt3081", "Principles of Tourism Accounting", "business"),
                    s("tour_y3_s2_tmgt3082", "Tourism Economics", "business")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("tour_y4_s1_tohm2033", "Tourism and Hotel Information System", "business")
                )
            )
        )

        dept.contains("Management", ignoreCase = true) && !dept.contains("Public Administration", ignoreCase = true) && !dept.contains("Marketing", ignoreCase = true) && !dept.contains("Logistics", ignoreCase = true) && !dept.contains("BAIS", ignoreCase = true) && !dept.contains("Supply", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("mgmt_y2_s1_app", "Computer Applications in Management", "computer"),
                    s("mgmt_y2_s1_writing", "Basic Writing Skills", "english"),
                    s("mgmt_y2_s1_micro", "Microeconomics", "economics"),
                    s("mgmt_y2_s1_intro", "Introduction to Management", "management"),
                    s("mgmt_y2_s1_org_theory", "Organization Theory", "management"),
                    s("mgmt_y2_s1_admin_comm", "Administrative & Business Communication", "english"),
                    s("mgmt_y2_s1_stats1", "Statistics for Management I", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("mgmt_y2_s2_math", "Mathematics for Management", "maths"),
                    s("mgmt_y2_s2_mkt", "Principle of Marketing", "marketing"),
                    s("mgmt_y2_s2_acc1", "Fundamentals of Accounting I", "accounting"),
                    s("mgmt_y2_s2_stats2", "Statistics for Management II", "analytics"),
                    s("mgmt_y2_s2_macro", "Macroeconomics", "economics"),
                    s("mgmt_y2_s2_ob", "Organizational Behavior", "management")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("mgmt_y3_s1_mat_mgmt", "Materials Management", "management"),
                    s("mgmt_y3_s1_hrm", "Human Resource Management", "management"),
                    s("mgmt_y3_s1_intl_mkt", "International Marketing", "marketing"),
                    s("mgmt_y3_s1_acc2", "Fundamentals of Accounting II", "accounting"),
                    s("mgmt_y3_s1_mis", "Management Information System", "analytics"),
                    s("mgmt_y3_s1_econ_mgmt", "Econometrics for Management", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("mgmt_y3_s2_lead_change", "Leadership & Change Management", "management"),
                    s("mgmt_y3_s2_cma1", "Cost and Management Accounting I", "accounting"),
                    s("mgmt_y3_s2_brm", "Business Research Methods", "business"),
                    s("mgmt_y3_s2_sad", "System Analysis and Design", "software"),
                    s("mgmt_y3_s2_law", "Business Law", "civics"),
                    s("mgmt_y3_s2_mgr_econ", "Managerial Economics", "economics")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("mgmt_y4_s1_intern", "Internship in Management", "business"),
                    s("mgmt_y4_s1_csr", "Business Ethics & CSR", "civics"),
                    s("mgmt_y4_s1_cma2", "Cost and Management Accounting II", "accounting"),
                    s("mgmt_y4_s1_or", "Operations Research", "analytics"),
                    s("mgmt_y4_s1_fin_mgmt", "Financial Management", "business"),
                    s("mgmt_y4_s1_risk", "Risk Management and Insurance", "business"),
                    s("mgmt_y4_s1_res1", "Research in Management I", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("mgmt_y4_s2_om", "Operations Management", "management"),
                    s("mgmt_y4_s2_fin_inst", "Management of Financial Institutions", "business"),
                    s("mgmt_y4_s2_innov_entrep", "Innovation Management & Entrepreneurship", "business"),
                    s("mgmt_y4_s2_pm", "Project Management", "management"),
                    s("mgmt_y4_s2_sm", "Strategic Management", "management"),
                    s("mgmt_y4_s2_res2", "Research in Management II", "business")
                )
            )
        )

        // Logistics and Supply Chain Management (LSCM)
        dept.contains("Logistics", ignoreCase = true) || dept.contains("Supply Chain", ignoreCase = true) || dept.contains("LSCM", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("lscm_y2_s1_acc1", "Fundamental Accounting Principle One", "accounting"),
                    s("lscm_y2_s1_scm", "Essential Supply Chain Management", "logistics"),
                    s("lscm_y2_s1_stats1", "Basic Statistics One", "analytics"),
                    s("lscm_y2_s1_log_mgmt", "Fundamentals Of Logistics Management", "logistics"),
                    s("lscm_y2_s1_comp_app", "Computer Application In Management", "computer"),
                    s("lscm_y2_s1_mkt", "Principles Of Marketing", "marketing"),
                    s("lscm_y2_s1_intro_mgmt", "Introduction To Management", "management")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("lscm_y2_s2_ob", "Organizational Behavior", "management"),
                    s("lscm_y2_s2_proc_mgmt", "Basics Of Procurement Management", "logistics"),
                    s("lscm_y2_s2_mgr_stats", "Managerial Statistics", "analytics"),
                    s("lscm_y2_s2_comm", "Business Communication", "english"),
                    s("lscm_y2_s2_neg_contract", "Negotiations And Contract Management", "civics"),
                    s("lscm_y2_s2_acc2", "Fundamental Accounting 2", "accounting"),
                    s("lscm_y2_s2_micro", "Micro Economics", "economics")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("lscm_y3_s1_gov_proc", "Government Procurement", "logistics"),
                    s("lscm_y3_s1_wh_mgmt", "Warehouse Management", "logistics"),
                    s("lscm_y3_s1_law", "Business Law", "civics"),
                    s("lscm_y3_s1_inv_mgmt", "Inventory Management", "logistics"),
                    s("lscm_y3_s1_trans_mgmt", "Transportation Management", "logistics"),
                    s("lscm_y3_s1_cma1", "Cost and Management Accounting 1", "accounting"),
                    s("lscm_y3_s1_math", "Business Mathematics", "maths")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("lscm_y3_s2_econometrics", "Introduction to Econometrics", "analytics"),
                    s("lscm_y3_s2_risk", "Supply Chain Risk & Insurance Management", "business"),
                    s("lscm_y3_s2_fin1", "Financial Management I", "business"),
                    s("lscm_y3_s2_foreign_proc", "Foreign Procurement", "logistics"),
                    s("lscm_y3_s2_res_methods", "Research Methods in SCM", "business"),
                    s("lscm_y3_s2_strat_sourcing", "Strategic Sourcing & Supplier Relationship", "logistics"),
                    s("lscm_y3_s2_ecom_scis", "E-Commerce & Supply Chain Info System", "computer")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("lscm_y4_s1_or", "Operation Research", "analytics"),
                    s("lscm_y4_s1_custom_freight", "Custom Clearance & Freight Forwarding", "logistics"),
                    s("lscm_y4_s1_port_terminal", "Port And Terminal Operation Management", "logistics"),
                    s("lscm_y4_s1_pm", "Project Management", "management"),
                    s("lscm_y4_s1_hist", "History of Ethiopia", "civics"),
                    s("lscm_y4_s1_sust_scm", "Sustainable Supply Chain Management", "logistics"),
                    s("lscm_y4_s1_attachment", "Practical Attachment & Seminar of LSCM", "business")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("lscm_y4_s2_om", "Operation Management", "management"),
                    s("lscm_y4_s2_strat_scm", "Strategic Supply Chain Management", "logistics"),
                    s("lscm_y4_s2_humanitarian", "Humanitarian Logistics Management", "logistics"),
                    s("lscm_y4_s2_global_scm", "Global Supply Chain Management", "logistics"),
                    s("lscm_y4_s2_research", "Final Research Project", "business"),
                    s("lscm_y4_s2_dist_log", "Distribution Logistics Management", "logistics")
                )
            )
        )

        // Economics
        dept.contains("Economics", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("econ_y2_s1_acc1", "Principle Of Accounting I", "accounting"),
                    s("econ_y2_s1_comp", "Basic Computer Skills", "computer"),
                    s("econ_y2_s1_calc", "Calculus For Economists", "maths"),
                    s("econ_y2_s1_stats", "Introduction To Statistics", "analytics"),
                    s("econ_y2_s1_macro1", "Macroeconomics I", "economics"),
                    s("econ_y2_s1_micro1", "Microeconomics I", "economics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("econ_y2_s2_acc2", "Accounting II", "accounting"),
                    s("econ_y2_s2_writing", "Basic Writing Skills", "english"),
                    s("econ_y2_s2_linalg", "Linear Algebra", "maths"),
                    s("econ_y2_s2_macro2", "Macroeconomics II", "economics"),
                    s("econ_y2_s2_micro2", "Microeconomics II", "economics"),
                    s("econ_y2_s2_stats_econ", "Statistics for Economics", "analytics")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("econ_y3_s1_dev1", "Developmental Economics I", "economics"),
                    s("econ_y3_s1_metrics1", "Econometrics I", "analytics"),
                    s("econ_y3_s1_fin_econ", "Financial Economics", "business"),
                    s("econ_y3_s1_intl1", "International Economics I", "economics"),
                    s("econ_y3_s1_intro_mgmt", "Introduction To Management", "management"),
                    s("econ_y3_s1_labor", "Labor Economics", "economics"),
                    s("econ_y3_s1_math_econ", "Mathematical Economics", "maths")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("econ_y3_s2_dev2", "Development Economics II", "economics"),
                    s("econ_y3_s2_metrics2", "Econometrics II", "analytics"),
                    s("econ_y3_s2_ind_econ", "Industrial Economics", "economics"),
                    s("econ_y3_s2_env_econ", "Environmental Economics", "economics"),
                    s("econ_y3_s2_intl2", "International Economics II", "economics"),
                    s("econ_y3_s2_res_methods", "Research Methods", "business")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("econ_y4_s1_agri", "Agricultural Economics", "economics"),
                    s("econ_y4_s1_behav", "Behavioral Economics", "economics"),
                    s("econ_y4_s1_monetary", "Monetary Economics", "business"),
                    s("econ_y4_s1_planning", "Economic Planning", "economics"),
                    s("econ_y4_s1_stata", "STATA & Applied Statistics", "analytics"),
                    s("econ_y4_s1_thought1", "History of Economic Thought", "economics"),
                    s("econ_y4_s1_thesis1", "Undergraduate Thesis I", "economics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("econ_y4_s2_proj", "Senior Project", "business"),
                    s("econ_y4_s2_thought2", "History of Economic Thought II", "economics"),
                    s("econ_y4_s2_thesis2", "Final Thesis Defense", "economics"),
                    s("econ_y4_s2_pub_fin", "Public Finance", "business"),
                    s("econ_y4_s2_urban", "Urban Economics", "economics"),
                    s("econ_y4_s2_rural", "Rural Economics", "economics")
                )
            )
        )

        // Accounting & Finance
        dept.contains("Accounting", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("acc_y2_s1_macro", "Macro Economics", "economics"),
                    s("acc_y2_s1_math", "Business Maths", "maths"),
                    s("acc_y2_s1_is", "Fundamental Of Information System", "analytics"),
                    s("acc_y2_s1_acc1", "Fundamental Of Accounting 1", "accounting"),
                    s("acc_y2_s1_stats", "Basic Statistics", "analytics"),
                    s("acc_y2_s1_mgmt", "Introduction Of Management", "management")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("acc_y2_s2_acc2", "Fundamental Of Accounting 2", "accounting"),
                    s("acc_y2_s2_or", "Operation Research", "analytics"),
                    s("acc_y2_s2_mkt", "Principle Of Marketing", "marketing"),
                    s("acc_y2_s2_stats", "Business Statistics", "analytics"),
                    s("acc_y2_s2_risk", "Risk Management And Insurance", "business"),
                    s("acc_y2_s2_law", "Business Law", "civics")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("acc_y3_s1_fin_mgmt1", "Financial Management 1", "business"),
                    s("acc_y3_s1_res_methods", "Research Methods For Accounting", "business"),
                    s("acc_y3_s1_fin_inst", "Financial Institution And Markets", "business"),
                    s("acc_y3_s1_inter_acc1", "Intermediate Financial Accounting 1", "accounting"),
                    s("acc_y3_s1_cma1", "Cost And Management Accounting 1", "accounting"),
                    s("acc_y3_s1_pub_sector", "Accounting For Public Sector & NGO", "accounting")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("acc_y3_s2_inter_acc2", "Intermediate Financial Accounting 2", "accounting"),
                    s("acc_y3_s2_om", "Operation Management", "management"),
                    s("acc_y3_s2_hist", "History of Ethiopia", "civics"),
                    s("acc_y3_s2_modeling", "Financial Modeling", "analytics"),
                    s("acc_y3_s2_econometrics", "Econometrics For Finance", "analytics"),
                    s("acc_y3_s2_cost_acc2", "Cost Accounting 2", "accounting"),
                    s("acc_y3_s2_fin_mgmt2", "Financial Management 2", "business")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("acc_y4_s1_res1", "Senior Research Project 1", "business"),
                    s("acc_y4_s1_invest", "Investment Analysis & Portfolio Mgmt", "business"),
                    s("acc_y4_s1_tax", "Public Finance & Taxation", "accounting"),
                    s("acc_y4_s1_adv_acc1", "Advanced Financial Accounting 1", "accounting"),
                    s("acc_y4_s1_ais", "Accounting Information System", "analytics"),
                    s("acc_y4_s1_intern", "Internship Report", "business"),
                    s("acc_y4_s1_audit1", "Auditing Principles And Practices I", "accounting")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("acc_y4_s2_software", "Accounting Software Application", "computer"),
                    s("acc_y4_s2_audit2", "Auditing Principles And Practice II", "accounting"),
                    s("acc_y4_s2_proj_eval", "Project Analysis And Evaluation", "business"),
                    s("acc_y4_s2_sm", "Strategic Management", "management"),
                    s("acc_y4_s2_adv_acc2", "Advanced Financial Accounting 2", "accounting"),
                    s("acc_y4_s2_res2", "Senior Research Project 2", "business"),
                    s("acc_y4_s2_comm", "Contemporary Business Communication", "english")
                )
            )
        )

        // Marketing Management
        dept.contains("Marketing", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("mkt_y2_s1_mkt", "Principle Of Marketing", "marketing"),
                    s("mkt_y2_s1_cb", "Consumer Behavior", "marketing"),
                    s("mkt_y2_s1_ict", "Introduction To ICT", "computer"),
                    s("mkt_y2_s1_mgmt", "Introduction To Management", "management"),
                    s("mkt_y2_s1_micro", "Microeconomics", "economics"),
                    s("mkt_y2_s1_law", "Business Law", "civics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("mkt_y2_s2_retail", "Retail Management", "marketing"),
                    s("mkt_y2_s2_sales", "Sales Management", "marketing"),
                    s("mkt_y2_s2_imc", "Integrated Marketing Communication", "marketing"),
                    s("mkt_y2_s2_comm", "Business Communication", "english"),
                    s("mkt_y2_s2_risk", "Risk Management And Insurance", "business"),
                    s("mkt_y2_s2_ob", "Organizational Behavior", "management")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("mkt_y3_s1_math", "Business Mathematics", "maths"),
                    s("mkt_y3_s1_acc1", "Fundamentals Of Accounting 1", "accounting"),
                    s("mkt_y3_s1_social_mkt", "Social Marketing", "marketing"),
                    s("mkt_y3_s1_emarketing", "E-Marketing", "marketing"),
                    s("mkt_y3_s1_services", "Services Marketing", "marketing"),
                    s("mkt_y3_s1_mgr_mkt", "Managerial Marketing", "marketing")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("mkt_y3_s2_pm", "Project Management", "management"),
                    s("mkt_y3_s2_mis", "Marketing Information System", "analytics"),
                    s("mkt_y3_s2_acc2", "Fundamentals Of Accounting 2", "accounting"),
                    s("mkt_y3_s2_research", "Marketing Research", "marketing"),
                    s("mkt_y3_s2_event", "Event Management", "marketing"),
                    s("mkt_y3_s2_tourism", "Tourism & Hospitality Marketing", "marketing")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("mkt_y4_s1_apprentice", "Apprenticeship In Marketing", "marketing"),
                    s("mkt_y4_s1_b2b", "Business Marketing", "marketing"),
                    s("mkt_y4_s1_fin", "Financial Management", "business"),
                    s("mkt_y4_s1_channels", "Marketing Channel & Logistics Mgmt", "logistics"),
                    s("mkt_y4_s1_intl_mkt", "International Marketing", "marketing"),
                    s("mkt_y4_s1_hist", "History of Ethiopia and the Horn", "civics"),
                    s("mkt_y4_s1_brand", "Product & Brand Management", "marketing")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("mkt_y4_s2_import_export", "Import/Export Policy & Procedure", "business"),
                    s("mkt_y4_s2_agri_mkt", "Agricultural & Commodity Marketing", "marketing"),
                    s("mkt_y4_s2_strat_mkt", "Strategic Marketing Management", "marketing"),
                    s("mkt_y4_s2_essay2", "Senior Essay II", "business"),
                    s("mkt_y4_s2_negotiation", "Negotiation Management", "management"),
                    s("mkt_y4_s2_om", "Operations Management", "management")
                )
            )
        )

        // The year and semester of the courses of these departments are a common order; universities differ
        dept.contains("Computer Science", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("cs_y2_s1_prog", "Computer Programming", "computer"),
                    s("cs_y2_s1_db", "Fundamentals of Database Systems", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("cs_y2_s2_dsa", "Data Structures and Algorithms", "computer"),
                    s("cs_y2_s2_oop", "Object Oriented Programming", "software"),
                    s("cs_y2_s2_coa", "Computer Organization and Architecture", "computer")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("cs_y3_s1_os", "Operating Systems", "computer"),
                    s("cs_y3_s1_net", "Data Communication and Computer Networking", "computer"),
                    s("cs_y3_s1_adb", "Advanced Database Systems", "analytics"),
                    s("cs_y3_s1_web", "Web Programming", "computer")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("cs_y3_s2_algo", "Design and Analysis of Algorithms", "computer"),
                    s("cs_y3_s2_automata", "Automata and Complexity Theory", "maths"),
                    s("cs_y3_s2_se", "Software Engineering", "software"),
                    s("cs_y3_s2_ai", "Introduction to Artificial Intelligence", "computer")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("cs_y4_s1_sec", "Computer Security", "computer"),
                    s("cs_y4_s1_compiler", "Compiler Design", "software"),
                    s("cs_y4_s1_admin", "Network and System Administration", "computer")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("cs_y4_s2_distributed", "Distributed Systems", "computer"),
                    s("cs_y4_s2_capstone", "Senior Capstone Project", "software")
                )
            )
        )

        dept.contains("Software", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("se_y2_s1_prog", "Computer Programming", "computer"),
                    s("se_y2_s1_db", "Fundamentals of Database", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("se_y2_s2_dsa", "Fundamentals of Data Structures and Analysis", "computer"),
                    s("se_y2_s2_oop", "Object Oriented Programming", "software"),
                    s("se_y2_s2_intro", "Fundamentals of Software Engineering", "software")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("se_y3_s1_os", "Operating Systems and System Programming", "computer"),
                    s("se_y3_s1_net", "Fundamentals of Networking", "computer"),
                    s("se_y3_s1_web", "Web Design and Programming", "computer")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("se_y3_s2_req", "Requirements Engineering, Architecture and Design", "software"),
                    s("se_y3_s2_mobile", "Mobile Application Development", "computer"),
                    s("se_y3_s2_ai", "Artificial Intelligence", "computer")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("se_y4_s1_test", "Software Testing, Verification and Quality Assurance", "software"),
                    s("se_y4_s1_pm", "Software Project Management", "management"),
                    s("se_y4_s1_sec", "Software and Information Security", "computer")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("se_y4_s2_bigdata", "Big Data Modeling", "analytics"),
                    s("se_y4_s2_capstone", "Senior Capstone Project", "software")
                )
            )
        )

        dept.contains("Information Science", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("is_y2_s1_intro", "Introduction to Information Science", "info_sci"),
                    s("is_y2_s1_prog1", "Fundamentals of Programming I", "computer"),
                    s("is_y2_s1_kom", "Knowledge Organization and Management", "info_sci")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("is_y2_s2_prog2", "Fundamentals of Programming II", "computer"),
                    s("is_y2_s2_db", "Fundamentals of Database", "analytics"),
                    s("is_y2_s2_net", "Data Communication and Networking", "computer")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("is_y3_s1_isr", "Information Storage and Retrieval System", "info_sci"),
                    s("is_y3_s1_web", "Internet Programming", "computer"),
                    s("is_y3_s1_vb", "Visual Basic Programming", "software")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("is_y3_s2_auto", "Automation of Library and Information Systems", "info_sci"),
                    s("is_y3_s2_media", "Multimedia System", "computer")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("is_y4_s1_scholar", "Scholarly Communication", "info_sci")
                )
            )
        )

        dept.contains("Electrical Engineering", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("ee_y2_s1_circuits", "Circuits and Network Analysis", "electrical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("ee_y2_s2_emag", "Electromagnetics", "physics"),
                    s("ee_y2_s2_digital", "Digital Logic and Computing", "computer")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("ee_y3_s1_analog", "Applied and Analog Electronics", "electrical"),
                    s("ee_y3_s1_signals", "Signals, Systems and Control", "analytics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("ee_y3_s2_machines", "Electrical Machines", "electrical"),
                    s("ee_y3_s2_measure", "Embedded Systems, Measurement and Instrumentation", "electrical")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("ee_y4_s1_comm", "Communication Systems", "electrical"),
                    s("ee_y4_s1_drives", "Power Electronics, Drives and Installation", "electrical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("ee_y4_s2_power", "Power Systems and Protection", "electrical")
                )
            )
        )

        dept.contains("Mechanical Engineering", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("me_y2_s1_statics", "Statics, Dynamics and Vibrations", "mechanical"),
                    s("me_y2_s1_materials", "Engineering Materials and Strength of Materials", "mechanical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("me_y2_s2_thermo", "Engineering Thermodynamics", "physics"),
                    s("me_y2_s2_manuf", "Manufacturing Engineering", "mechanical")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("me_y3_s1_fluid", "Fluid Mechanics and Fluid Power", "physics"),
                    s("me_y3_s1_design", "Mechanisms, Machine Elements and Design", "mechanical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("me_y3_s2_heat", "Heat Transfer, Refrigeration and Air Conditioning", "physics")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("me_y4_s1_control", "Control, Mechatronics and Instrumentation", "mechanical"),
                    s("me_y4_s1_energy", "Energy Conversion, Turbomachinery and IC Engines", "mechanical")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("me_y4_s2_industrial", "Industrial Management, Maintenance, Quality and Economy", "management")
                )
            )
        )

        dept.contains("Psychology", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("psy_y2_s1_essence", "Essence of Psychology", "psychology"),
                    s("psy_y2_s1_perception", "Sensation and Perception", "psychology"),
                    s("psy_y2_s1_academic", "Academic Skills", "english")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("psy_y2_s2_learning", "Learning and Theories of Learning", "psychology"),
                    s("psy_y2_s2_memory", "Memory and Forgetting", "psychology"),
                    s("psy_y2_s2_life", "Introduction to Life Skills", "groups")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("psy_y3_s1_motivation", "Motivation and Emotions", "psychology"),
                    s("psy_y3_s1_personality", "Personality", "psychology"),
                    s("psy_y3_s1_personal", "Intra-personal and Interpersonal Skills", "groups")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("psy_y3_s2_disorders", "Psychological Disorders and Treatment", "psychology"),
                    s("psy_y3_s2_social", "Social Skills", "groups")
                )
            )
        )

        dept.contains("PSIR", ignoreCase = true) || dept.contains("Political Science", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("psir_y2_s1_politics", "Introduction to Politics and Government", "psir"),
                    s("psir_y2_s1_ir", "Introduction to International Relations", "psir"),
                    s("psir_y2_s1_state", "Theories of State and Society", "psir")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("psir_y2_s2_compare", "Introduction to Comparative Politics", "psir"),
                    s("psir_y2_s2_thought", "Modern Political Thought", "psir"),
                    s("psir_y2_s2_devpol", "Introduction to Politics of Development", "psir")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("psir_y3_s1_ethgov", "Politics and Government in Ethiopia", "civics"),
                    s("psir_y3_s1_intorg", "International Organizations", "psir"),
                    s("psir_y3_s1_foreign", "Foreign Policy and Diplomacy", "psir")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("psir_y3_s2_law", "International Law for Political Science Students", "civics"),
                    s("psir_y3_s2_local", "Theories and Practices of Local Government", "psir"),
                    s("psir_y3_s2_ethforeign", "Ethiopian Foreign Policy and Diplomacy", "psir")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("psir_y4_s1_horn", "Politics and Interstate Relations in the Horn of Africa", "geography"),
                    s("psir_y4_s1_media", "Media, Politics and Political Communication", "psir")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("psir_y4_s2_movements", "Social Movements and Revolutions", "groups")
                )
            )
        )

        dept.contains("PADM", ignoreCase = true) || dept.contains("Public Administration", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("padm_y2_s1_intro", "Introduction to Public Administration", "padm"),
                    s("padm_y2_s1_orgbeh", "Organization Theory and Behavior", "management")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("padm_y2_s2_dev", "Introduction to Development Management", "padm"),
                    s("padm_y2_s2_hrm", "Human Resource Management", "management"),
                    s("padm_y2_s2_ethics", "Ethics in Public Administration", "civics")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("padm_y3_s1_finance", "Public Financial Administration and Budgeting", "accounting"),
                    s("padm_y3_s1_policy", "Public Policy Analysis and Implementation", "padm"),
                    s("padm_y3_s1_devtheory", "Theories and Politics of Development", "padm")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("padm_y3_s2_project", "Project Planning and Management", "management"),
                    s("padm_y3_s2_urban", "Urban Governance and Administration", "padm"),
                    s("padm_y3_s2_enterprise", "Governance and Management of Public Enterprises", "business")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("padm_y4_s1_strategy", "Strategic Planning and Management", "management"),
                    s("padm_y4_s1_service", "Public Service Delivery and E-Governance", "computer")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("padm_y4_s2_ngo", "Governance and Management of NGOs", "groups")
                )
            )
        )

        dept.contains("Law", ignoreCase = true) -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("law_y2_s1_constitution", "Constitutional Law", "civics"),
                    s("law_y2_s1_contracts", "Law of Contracts", "civics"),
                    s("law_y2_s1_criminal", "Criminal Law", "civics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("law_y2_s2_family", "Family Law", "civics"),
                    s("law_y2_s2_tort", "Law of Extra-Contractual Liabilities", "civics"),
                    s("law_y2_s2_succession", "Law of Successions", "civics")
                )
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("law_y3_s1_property", "General Property Law", "civics"),
                    s("law_y3_s1_traders", "Law of Traders and Business Organizations", "business"),
                    s("law_y3_s1_crimproc", "Law of Criminal Procedure", "civics")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("law_y3_s2_civproc", "Law of Civil Procedure", "civics"),
                    s("law_y3_s2_evidence", "Law of Evidence", "civics"),
                    s("law_y3_s2_rights", "Human Rights Law", "civics")
                )
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(
                    s("law_y4_s1_employ", "Employment Law", "civics"),
                    s("law_y4_s1_intlaw", "Public International Law", "civics"),
                    s("law_y4_s1_tax", "Tax Law", "accounting")
                ),
                ("Semester 2" to "Sem 2") to listOf(
                    s("law_y4_s2_juris", "Jurisprudence", "civics"),
                    s("law_y4_s2_ethics", "Legal Ethics", "civics")
                )
            )
        )

        else -> emptyList()
    }
}
