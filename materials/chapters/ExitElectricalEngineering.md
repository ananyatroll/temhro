<!-- chapter 1: Circuits and Network Analysis -->
<!-- page lesson_ExitElectricalEngineering_1: Circuits and Network Analysis -->
Blueprint basis: Fundamental of Electrical Engineering (Circuit) plus Network Analysis and Synthesis, together 34 percent of the core half, about 17 percent of a whole paper. Largest bank unit.

**Circuit laws.** Kirchhoff current law conserves charge at a node and Kirchhoff voltage law conserves energy around a loop. Nodal and mesh analysis organise the equations. Thevenin and Norton equivalents simplify linear networks at two terminals, superposition adds source effects but not power, and maximum power transfer needs matched load at only 50 percent efficiency in the simple model. Two port parameters describe network behaviour at terminal pairs.

**Transients and alternating current.** RC and RL time constants set transient rates, capacitor voltage and inductor current cannot jump with finite excitation, reactance depends on frequency, resonance cancels reactance, phasors add same frequency sinusoids, power factor links real and apparent power, and Laplace methods include initial conditions. Balanced three phase power uses root three with line quantities.

<!-- chapter 2: Applied Electronics -->
<!-- page lesson_ExitElectricalEngineering_2: Applied Electronics -->
Blueprint basis: Applied Electronics I, 18 percent of the core half, about 9 percent of a whole paper, plus electronics specialization courses (Principles of Electronic Design, Microelectronic Devices and Circuits, Analog System Design).

**Devices.** Diodes conduct forward, Zener diodes regulate in controlled reverse breakdown, BJTs amplify in active mode and MOSFETs turn on beyond threshold voltage. Biasing sets the operating point, small signal models linearise around it, and negative feedback stabilises gain at the risk of oscillation if phase shifts too far.

**Op amps and supplies.** With stable negative feedback, ideal op amp inputs draw no current and differential voltage is near zero. Inverting gain is negative feedback over input resistance, non inverting gain is one plus that ratio, comparators saturate and use hysteresis, rectifiers leave ripple, regulators hold output within dropout and thermal limits, differential stages reject common mode signals, and oscillators meet the Barkhausen criterion.

<!-- chapter 3: Digital Logic Programming and Computing -->
<!-- page lesson_ExitElectricalEngineering_3: Digital Logic Programming and Computing -->
Blueprint basis: Computer Programming plus Digital Logic Design, together 32 percent of the core half, about 16 percent of a whole paper, plus Computer Engineering specialization courses (Object Oriented Programming, Computer Architecture and Organization, Data Structure) and architecture in electronics streams. Earlier versions underweighted this unit; it has been increased.

**Logic.** Boolean algebra and Karnaugh maps simplify functions. Combinational circuits have no memory, sequential circuits store state in flip flops and finite state machines. Two's complement represents signed numbers, binary coded decimal encodes digits separately, and converter resolution is step size, not accuracy.

**Computing.** Sampling must exceed twice the highest frequency with anti alias filtering. Stacks are last in first out, queues first in first out, hash tables give fast key lookup, complexity describes growth with input size, recursion needs a base case, and object oriented programming encapsulates data and behaviour with inheritance and polymorphism. Cache, pipelining and memory hierarchy determine processor performance.

<!-- chapter 4: Signals Systems and Control -->
<!-- page lesson_ExitElectricalEngineering_4: Signals Systems and Control -->
Blueprint basis: Signals and System Analysis, 16 percent of the core half, about 8 percent of a whole paper, plus Introduction to Control Engineering, Modern Control Systems and Intelligent Controller in control specializations.

**Models.** Transfer functions relate Laplace output to input, poles decide stability, zeros shape response, and convolution gives time domain output. Fourier methods expose frequency content. State space models support controllability and observability tests for multi variable systems.

**Design.** Routh Hurwitz tests stability algebraically, root locus tracks poles with gain, Bode plots give gain and phase margins, steady state error depends on system type, damping ratio sets overshoot, and PID control balances present, accumulated and rate of error while watching noise and integral windup.

<!-- chapter 5: Electrical Machines -->
<!-- page lesson_ExitElectricalEngineering_5: Electrical Machines -->
Blueprint basis: specialization only (Electrical Machines or Introduction to Electrical Machines in power, industrial control and power and control streams, 18 percent of the specialization half for those candidates).

**Transformers and rotating machines.** Turns ratio sets ideal voltage and inverse current ratios, efficiency peaks when copper loss equals core loss, and hysteresis and eddy current losses heat cores. Synchronous speed is 120f over poles, induction slip measures rotor lag, star delta starting cuts current and torque to about one third, and variable frequency drives control speed efficiently.

**Generators and motors.** DC back EMF limits armature current as speed rises, DC torque follows flux and armature current, armature reaction distorts machine fields, and alternator regulation and excitation control terminal voltage and reactive power.

<!-- chapter 6: Power Systems and Protection -->
<!-- page lesson_ExitElectricalEngineering_6: Power Systems and Protection -->
Blueprint basis: specialization only (Introduction to Power Systems, Power System Analysis, Power System Protection and Control, Energy Conversion and Rural Electrification in power streams).

**Power system analysis.** Per unit quantities need consistent bases, load flow solves bus voltages and flows, symmetrical components analyse unbalanced faults, and short circuit current sets breaker duty. Stability means generators stay in synchronism after disturbances.

**Protection and planning.** Relays detect faults selectively, breakers interrupt them, earthing gives fault return and safety, surge arresters limit transients, transmission losses fall with higher voltage, feeder voltage drop follows resistance and reactance, and load and diversity factors describe demand patterns. Rural electrification must match load, resource and maintenance capacity.

<!-- chapter 7: Power Electronics Drives and Installation -->
<!-- page lesson_ExitElectricalEngineering_7: Power Electronics Drives and Installation -->
Blueprint basis: specialization only (Power Electronics, Power Electronics and Drives, Electrical Installation in power and industrial control streams).

**Converters.** SCRs latch on, IGBTs switch under gate control, and pulse width modulation sets average voltage by duty cycle. Buck converters step down, boost converters step up, inverters make alternating current from direct current and cycloconverters change alternating frequency directly. Harmonics from nonlinear converters heat equipment and need filtering.

**Installation.** Safe installation coordinates cable capacity, voltage drop, overcurrent protection, earthing and residual current devices. A residual current device detects earth leakage imbalance and complements, never replaces, earthing and breaker protection. Cable sizing must satisfy current capacity, voltage drop and fault withstand together.

<!-- chapter 8: Communication Embedded Systems and Measurement -->
<!-- page lesson_ExitElectricalEngineering_8: Communication Embedded Systems and Measurement -->
Blueprint basis: specialization only, but across many streams (communication courses in communication streams, Microcomputers and Interfacing and Embedded Systems in computer and electronics streams, Data Communication and Computer Networks, Introduction to Instrumentation in industrial control). Earlier versions underweighted this unit; it has been increased, but a power stream candidate should deprioritise most of it.

**Communication.** Amplitude modulation varies carrier amplitude, frequency modulation varies carrier frequency, Shannon capacity limits error free rate by bandwidth and signal to noise ratio, antenna gain concentrates radiation, wavelength equals speed over frequency, microwave links are mainly line of sight, and wireless systems hand over between cells. Data networks use layered protocols such as OSI and TCP IP.

**Embedded and measurement.** Embedded controllers and microcontroller interrupts handle real time tasks under cost and power constraints. Signal conditioning amplifies and filters sensor outputs before conversion, Wheatstone bridges measure small resistance changes, and accuracy, closeness to truth, must not be confused with precision, repeatability.
