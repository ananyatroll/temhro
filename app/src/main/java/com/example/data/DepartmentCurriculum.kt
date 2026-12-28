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
            ),
            "Year 4" to listOf(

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

        // General Fallback
        else -> listOf(
            "Year 2" to listOf(
                ("Semester 1" to "Sem 1") to listOf(s("dept_core_1", "$dept Core Fundamentals I", "computer"), s("dept_methods_1", "Research Methods I", "analytics")),
                ("Semester 2" to "Sem 2") to listOf(s("dept_theory_1", "$dept Core Fundamentals II", "management"), s("dept_ethics_1", "Professional Ethics", "civics"))
            ),
            "Year 3" to listOf(
                ("Semester 1" to "Sem 1") to listOf(s("dept_core_2", "Advanced $dept Studies I", "computer"), s("dept_methods_2", "Statistical Modeling", "analytics")),
                ("Semester 2" to "Sem 2") to listOf(s("dept_project_prep", "Departmental Studio", "management"), s("dept_applied_policy", "Policy Framework", "civics"))
            ),
            "Year 4" to listOf(
                ("Semester 1" to "Sem 1") to listOf(s("dept_seminar_adv", "Senior Academic Seminar", "management"), s("dept_internship_app", "Professional Practicum", "business")),
                ("Semester 2" to "Sem 2") to listOf(s("dept_strategic_mgmt", "Strategic Systems Management", "management"), s("dept_grad_thesis", "Graduation Research Project", "computer"))
            )
        )
    }
}
