<!-- chapter 1: Problem Analysis and Programming -->
<!-- page lesson_ExitSoftwareEngineering_1: Problem Analysis and Programming -->
Blueprint weight: 36 of 87 ECTS (41.38 percent), by far the heaviest theme. Courses: Computer Programming, Data Structures and Analysis and Web Design and Programming at 7 ECTS each; Object Oriented Programming, Mobile Application Development and Fundamentals of Database at 5 ECTS each.
Courses in this theme: Computer Programming, Fundamentals of Data Structures and Algorithms, Object-Oriented Programming, Web Design and Programming, Mobile Application Development, Fundamentals of Database.

- Analyse inputs, outputs and constraints before coding; trace loops, arrays and recursion with a value table.
- Stack LIFO, queue FIFO, linked list relinks, BST compares down a path, heap serves priority, hashing is average O(1).
- Big-O growth: O(1), O(log n), O(n), O(n log n), O(n^2). Binary search needs sorted data.
- OOP pillars: encapsulation, inheritance, polymorphism, abstraction. Patterns such as Singleton, Factory and Observer reuse proven designs.
- Web and mobile: HTML structure, CSS presentation, JavaScript behaviour, responsive layout for screen sizes.
- Databases: primary and foreign keys, normalisation against redundancy, SQL for definition and queries.
- Model paper emphasis (Software model paper): OOP/Java/Android facts dominate (abstract classes, overriding/overloading, access modifiers, Activity/Fragment/layouts/APK), with web basics (CSS opacity/rounded borders, JSON, form action, JS keywords), data structures (queue uses, binary tree, hash probing) and SQL DISTINCT/cascade.
- Many items are NOT/which-is-different with one odd option; check each option against the category, not the first plausible one.

<!-- chapter 2: Networking and Software Security -->
<!-- page lesson_ExitSoftwareEngineering_2: Networking and Software Security -->
Blueprint weight: 10 of 87 ECTS (11.49 percent). Courses: Fundamentals of Networking 5 ECTS, Software and Information Security 5 ECTS.
Courses in this theme: Fundamentals of Networking, Software and Information Security.

- TCP reliable and ordered, UDP connectionless; DNS names, DHCP configuration, subnetting usable hosts = 2^(host bits) - 2.
- Security triad: confidentiality, integrity, availability. Authentication proves identity, authorisation grants permission.
- Validate all input against SQL injection and cross-site scripting; apply least privilege and secure coding.
- Hashing is one-way, encryption is reversible with a key, signatures prove origin and integrity.
- Threat modelling finds assets, threats and mitigations before attackers do; penetration testing is authorised simulated attack.
- Model paper emphasis: application/data-link layer functions, switch forwarding, unique/private IPv4, SSH port, ACL packet matching, spam and disclosure/confidentiality.
- Layer questions reward knowing what each layer does not do.

<!-- chapter 3: Software Requirement, Design and Construction -->
<!-- page lesson_ExitSoftwareEngineering_3: Software Requirement, Design and Construction -->
Blueprint weight: 14 of 87 ECTS (16.09 percent), the second heaviest theme. Courses: Fundamentals of Software Engineering 7 ECTS, Requirement Engineering, Architecture and Design 7 ECTS, so treat them as equal despite the blueprint table's inconsistent 0.42 and 0.58 within-theme shares.
Courses in this theme: Fundamentals of Software Engineering, Requirement Engineering, Software Architecture and Design.

- Process models: waterfall sequential, incremental in functional slices, spiral risk-driven, agile iterative with feedback; Scrum uses sprints and backlogs.
- Requirements: elicit, analyse, specify, validate; keep traceability from requirement to design, code and test.
- UML: use case for actor goals, class for structure, sequence for message order, activity for workflow.
- Architecture choices: layered, client-server, model-view-controller, microservices. Judge by cohesion, coupling and quality attributes.
- Construction discipline: modular design, information hiding, refactoring, code review, version control, continuous integration; watch technical debt.
- Model paper emphasis: UML dynamic versus static diagrams, generalisation, architectural styles and decisions, requirement change cost, requirement clarity to reduce disputes, agile method identification and CASE/IDE tools.
- Scenario items ask which model or tactic fits a stated constraint; name the constraint first.

<!-- chapter 4: Software Project Management and Quality Assurance -->
<!-- page lesson_ExitSoftwareEngineering_4: Software Project Management and Quality Assurance -->
Blueprint weight: 12 of 87 ECTS (13.79 percent). Courses: Software Project Management 5 ECTS, Software Testing, Verification and Quality Assurance 7 ECTS in the course list, so testing carries more weight than project management. Software Evolution and Maintenance below is supplementary secondary-summary material with no separate blueprint weight.
Courses in this theme: Software Project Management, Software Testing Verification and Quality Assurance, Software Evolution and Maintenance in the revised blueprint.

- Plan with scope, work breakdown structure and Gantt charts; the critical path sets minimum duration.
- PERT expected time = (optimistic + 4 x most likely + pessimistic) / 6. Risk exposure = probability x impact.
- Earned value: CPI = EV/AC, SPI = EV/PV; below 1 means over cost or behind schedule respectively.
- Testing levels: unit, integration, system, acceptance. Black-box tests specification, white-box tests structure.
- Equivalence partitioning tests class representatives; boundary value analysis tests range edges; regression testing rechecks after change.
- Cyclomatic complexity V(G) = E - N + 2 counts independent paths. Defect density = defects per KLOC.
- Maintenance: corrective fixes faults, adaptive follows environment change, perfective improves quality.
- Model paper emphasis: testing is the densest area (decision coverage count, integration testing, early testing principle, defect density, test work products, purpose of testing) plus project definition, quality assurance and Pareto 80/20.
- Coverage items may give a code fragment: count decision outcomes, not statements.

<!-- chapter 5: Operating Systems and Computer Organization -->
<!-- page lesson_ExitSoftwareEngineering_5: Operating Systems and Computer Organization -->
Blueprint weight: 5 of 87 ECTS (5.75 percent), the lightest theme, from the single course Operating System and System Programming.
Courses in this theme: Operating System and System Programming.

- Process owns an address space, threads share it; context switches save and restore state.
- Scheduling, deadlock conditions, critical sections, semaphores, mutexes and race conditions are core exam scenarios.
- Paging and virtual memory manage address spaces; page faults load pages from disk.
- Cache, instruction cycle and interrupts link hardware to system programming; system calls cross into the kernel.
- Model paper emphasis: scheduling types, procfs/sysctl, bootstrap program, resident system software and free-list block management.
- OS items are definition-in-context; pair each scheduler with the decision it makes.

<!-- chapter 6: Miscellaneous: AI and Big Data -->
<!-- page lesson_ExitSoftwareEngineering_6: Miscellaneous: AI and Big Data -->
Blueprint weight: 10 of 87 ECTS (11.49 percent). Courses: Artificial Intelligence 5 ECTS, Big Data Modeling 5 ECTS.
Courses in this theme: Artificial Intelligence, Big Data Modeling.

- Supervised learning uses labels, unsupervised finds structure; classification predicts categories, regression predicts numbers.
- Overfitting memorises training data; held-out test data estimates real performance.
- A-star f = g + h; expert systems combine knowledge base and inference engine.
- Big data means volume, velocity and variety; Hadoop and HDFS distribute storage, MapReduce distributes processing.
- ETL feeds data warehouses; NoSQL trades relational structure for scale and flexibility.
- Model paper emphasis: ensemble methods, informed versus uninformed search, Dijkstra versus uniform cost, local search, overfitting, model optimisation, big data velocity/contributions and preprocessing steps.
- ML items test vocabulary boundaries (bagging/boosting/forest versus lasso) and train/test discipline.
