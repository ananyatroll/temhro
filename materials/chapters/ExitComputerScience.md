<!-- chapter 1: System Development -->
<!-- page lesson_ExitComputerScience_1: System Development -->
Blueprint weight: 27 of 100 items (27 percent), the heaviest theme. Per course: Web Programming 9 items, Software Engineering 6, Fundamentals of Database Systems 6, Advanced Database Systems 6, so database and web together are 21 of the 27.
Courses in this theme: Software Engineering, Web Programming, Fundamentals and Advanced Database Systems.

- Requirements: functional = what the system does; non-functional = quality constraints. Validate with users, verify against specification.
- UML: use case = actor goals; class = static structure; sequence = message order over time.
- Design quality: high cohesion inside modules, low coupling between modules.
- Relational keys: primary uniquely identifies, foreign references another table, candidate is a minimal possible primary key.
- Normal forms: 1NF atomic values; 2NF removes partial dependency; 3NF removes transitive dependency; BCNF every determinant is a candidate key.
- Transactions need ACID; two-phase locking can deadlock, so detection or prevention is required.
- Indexes speed reads but slow writes and use storage; views are stored queries, triggers fire on events.
- Web: HTTP is stateless; sessions and cookies preserve state; client code runs in the browser, server code accesses databases.
- Past paper emphasis (CS 2018 paper): database items recur on keys, weak entities, DDL/DML, normalisation purpose, 2PL phases, log recovery and distributed fragmentation; web items recur on CSS navigation rules, form methods, labels and dynamic pages. Practise scenario versions, not definitions alone.
- Exam style: many NOT/TRUE/FALSE stems and short code or CSS snippets; eliminate options that swap paired terms (validation/verification, aggregation/composition).

<!-- chapter 2: Programming and Algorithms -->
<!-- page lesson_ExitComputerScience_2: Programming and Algorithms -->
Blueprint weight: 25 of 100 items (25 percent). Per course: Data Structures and Algorithms 7 items, Computer Programming 6, Object Oriented Programming 6, Design and Analysis of Algorithms 6.
Courses in this theme: Computer Programming, OOP, Data Structures and Algorithms, Design and Analysis of Algorithms.

- Trace code with a value table; watch integer division, loop bounds and update order.
- Big-O: constant O(1), logarithmic O(log n), linear O(n), O(n log n) sorting, quadratic nested loops.
- Stack is LIFO, queue is FIFO; linked lists insert/delete by relinking, arrays access by index.
- BST search follows comparisons down one path; AVL keeps height balanced; heaps serve priority queues.
- Hashing is average O(1); collisions need chaining or probing.
- BFS uses a queue and finds unweighted shortest paths; DFS uses a stack or recursion.
- Dijkstra needs non-negative weights; Bellman-Ford allows negative edges; Kruskal and Prim build minimum spanning trees.
- Dynamic programming stores overlapping subproblem results; greedy takes the local best and needs proof.
- OOP: encapsulation hides state, inheritance reuses, polymorphism varies behaviour, abstraction hides detail.
- Past paper emphasis: code-output tracing (Java/C++ loops, this pointer, access specifiers, final methods, invalid identifiers), best/worst-case analysis, binary search complexity, stack/queue/linked list basics and sorting behaviour.
- Trace with a value table and check pre/post increment and loop bounds; several items hinge on one boundary.

<!-- chapter 3: Computer Networking and Security -->
<!-- page lesson_ExitComputerScience_3: Computer Networking and Security -->
Blueprint weight: 18 of 100 items (18 percent). Per course: 6 items each for Data Communication and Computer Networking, Computer Security, and Network and System Administration.
Courses in this theme: Data Communication and Computer Networking, Computer Security, Network and System Administration.

- OSI has seven layers; TCP is reliable and ordered, UDP is fast and connectionless.
- Subnetting: usable hosts = 2^(host bits) - 2. DNS names to addresses, DHCP assigns configuration, ARP maps IP to MAC.
- Switches forward by MAC inside a LAN; routers forward by IP between networks.
- Security goals: confidentiality, integrity, availability, plus authentication and authorisation.
- Symmetric encryption shares one key; asymmetric uses public/private pairs; hashing is one-way; signatures prove origin and integrity.
- Common attacks: phishing, malware, denial of service, SQL injection, cross-site scripting. Defend with validation, patching, least privilege and backups.
- Past paper emphasis: OSI layers and their functions, IP classes and binary addresses, TCP versus UDP choice, DNS/firewall roles, digital signatures, impersonation and confidentiality.
- Expect NOT-matched layer questions: learn each layer by its job and protocol examples.

<!-- chapter 4: Computer Architecture and Operating Systems -->
<!-- page lesson_ExitComputerScience_4: Computer Architecture and Operating Systems -->
Blueprint weight: 12 of 100 items (12 percent). Per course: Operating System 6 items, Computer Organization and Architecture 6.
Courses in this theme: Operating System, Computer Organization and Architecture.

- CPU cycle: fetch, decode, execute. Cache hits avoid slow memory; pipelining overlaps instruction stages.
- Process has its own address space; threads share the process address space.
- Scheduling: FCFS waiting time accumulates earlier bursts; round robin uses a quantum; shortest job first can starve long jobs.
- Deadlock needs mutual exclusion, hold and wait, no preemption and circular wait.
- Semaphores and mutexes protect critical sections; race conditions come from uncontrolled timing.
- Paging avoids external fragmentation; page faults load pages; thrashing is excessive paging.
- Past paper emphasis: OS functions and process management, instruction cycle order, combinational versus sequential circuits, bus/RAID facts and deadlock conditions stated as scenarios.
- Hardware recall items are short; pair each term with one distinguishing fact.

<!-- chapter 5: Compiler and Complexity -->
<!-- page lesson_ExitComputerScience_5: Compiler and Complexity -->
Blueprint weight: 12 of 100 items (12 percent). Per course: Automata and Complexity Theory 6 items, Compiler Design 6.
Courses in this theme: Automata and Complexity Theory, Compiler Design.

- DFA: one transition per symbol. NFA: multiple or epsilon moves. Both recognise regular languages.
- Context-free grammars suit nested structure and are recognised by pushdown automata.
- P = solvable in polynomial time; NP = verifiable in polynomial time; NP-complete = hardest in NP under polynomial reduction.
- Halting problem is undecidable; no general algorithm decides halting for all programs.
- Compiler phases: lexical (tokens), syntax (parse tree), semantic (types and declarations), optimisation, code generation.
- FIRST and FOLLOW sets guide predictive parsing; left recursion breaks simple top-down parsing.
- Past paper emphasis: automaton power for specific languages (a^n b^n c^n, palindromes), grammar types and normal forms, top-down parsing, lexical analyser tasks, syntax-directed translation and code generation claims.
- For language items, ask what memory the recogniser needs: none, stack, bounded tape or full tape.

<!-- chapter 6: Intelligent Systems -->
<!-- page lesson_ExitComputerScience_6: Intelligent Systems -->
Blueprint weight: 6 of 100 items (6 percent), the lightest theme, all from Introduction to Artificial Intelligence.
Courses in this theme: Introduction to Artificial Intelligence.

- Agents perceive through sensors and act through actuators.
- A-star uses f = g + h; an admissible heuristic never overestimates, keeping A-star optimal.
- BFS is complete and optimal for uniform costs; DFS saves memory but can wander.
- Minimax assumes optimal opponents; alpha-beta pruning cuts branches that cannot change the result.
- Forward chaining is data-driven; backward chaining is goal-driven.
- Supervised learning uses labels; unsupervised finds structure; overfitting memorises training data and generalises poorly.
- Past paper emphasis: greedy best-first versus A-star (g and h), heuristic definition, weak/strong/cognitive AI, reinforcement feedback and limits of perception.
- AI items are concept-choice, not calculation: know what each search uses and guarantees.
