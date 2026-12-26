<!-- chapter 1: Circuits and Network Analysis -->
<!-- page lesson_DeptElectricalEngineering_1: Circuits and Network Analysis -->
Circuit laws and network theorems predict voltages, currents and power.

- **Kirchhoff current law:** Algebraic sum of currents entering a node is zero. Example: Currents into a junction equal currents leaving it. Note: It follows charge conservation and lumped circuit assumptions.
- **Kirchhoff voltage law:** Algebraic sum of voltages around a closed loop is zero. Example: Source voltage equals sum of resistor drops in a series loop. Note: It follows energy conservation in lumped circuits.
- **Ohm law:** Voltage across a resistor equals current times resistance. Example: 12 V across 4 ohms drives 3 A. Note: It applies to ohmic elements at constant conditions.
- **Thevenin equivalent:** A linear network replaced by voltage source in series with resistance at two terminals. Example: Finding load current without resolving whole network. Note: Equivalent is valid only at those terminals.
- **Norton equivalent:** A linear network replaced by current source in parallel with resistance. Example: Short circuit current gives the Norton source value. Note: It is dual to Thevenin equivalent.
- **Superposition:** In a linear circuit each independent source acts alone and responses add. Example: Turning off voltage sources by short circuits in analysis. Note: Power does not superpose because it is quadratic.
- **Maximum power transfer:** Load receives maximum power when load resistance equals Thevenin resistance. Example: Matching a source to a load for signal power. Note: Efficiency is only 50 percent in resistive case.
- **Capacitor:** An element storing energy in electric field, current proportional to rate of voltage change. Example: A capacitor blocks steady DC after charging. Note: Voltage cannot change instantaneously with finite current.
- **Inductor:** An element storing energy in magnetic field, voltage proportional to rate of current change. Example: An inductor resists sudden current change in a relay coil. Note: Current cannot change instantaneously with finite voltage.
- **Phasor:** A complex representation of sinusoidal magnitude and phase at one frequency. Example: Adding AC voltages as complex numbers. Note: It requires same frequency sinusoids.
- **Impedance:** Complex ratio of voltage phasor to current phasor in AC steady state. Example: A resistor and inductor series give R plus j omega L. Note: It is frequency dependent for reactive elements.
- **Resonance series:** Condition where inductive and capacitive reactances cancel in series. Example: Radio tuning selects a station frequency. Note: Current is maximum for given source voltage ideally.
- **Power factor:** Ratio of real power to apparent power in AC. Example: A motor load drawing lagging current has factor below one. Note: Capacitors can correct lagging factor.
- **Three phase power:** Balanced real power equals sqrt3 line voltage line current power factor. Example: A factory motor load calculated from line values. Note: Formula assumes balanced load.

<!-- chapter 2: Electromagnetics -->
<!-- page lesson_DeptElectricalEngineering_2: Electromagnetics -->
Electromagnetics links charges, fields, waves and energy flow.

- **Coulomb law:** Force between point charges proportional to product of charges over distance squared. Example: Like charges repel, opposite charges attract. Note: It applies to point charges in a medium.
- **Electric field:** Force per unit positive test charge at a point. Example: Field lines point away from positive charge. Note: Field is vector and superposes.
- **Gauss law:** Electric flux through closed surface equals enclosed charge over permittivity. Example: Finding field of a uniformly charged sphere. Note: Symmetry is needed for easy field calculation.
- **Electric potential:** Work per unit charge to bring charge from reference to a point. Example: Voltage between battery terminals is potential difference. Note: Only differences matter physically.
- **Capacitance:** Charge stored per unit voltage between conductors. Example: Parallel plate value rises with area and permittivity. Note: Fringing fields modify ideal formula.
- **Dielectric:** Insulating material that polarises and increases capacitance. Example: Ceramic between capacitor plates. Note: Breakdown field limits usable voltage.
- **Ampere law:** Line integral of magnetic field around path equals mu times enclosed current. Example: Finding field inside a long solenoid. Note: Symmetry simplifies application.
- **Faraday law:** Induced EMF equals negative rate of change of magnetic flux linkage. Example: Moving magnet in coil induces voltage. Note: Negative sign expresses Lenz opposition.
- **Lenz law:** Induced current opposes change in flux causing it. Example: A falling magnet slows in a copper tube. Note: It follows energy conservation.
- **Inductance:** Flux linkage per unit current in a coil. Example: More turns raise inductance roughly as turns squared. Note: Core saturation makes it nonlinear.
- **Maxwell equations:** Four equations unifying electric and magnetic fields and waves. Example: Predicting electromagnetic wave speed in vacuum. Note: Boundary conditions are also needed in problems.
- **Poynting vector:** Cross product E cross H giving electromagnetic power flow density. Example: Energy flows from source to load in fields around wires. Note: Direction is perpendicular to both fields.
- **Skin effect:** AC current crowding toward conductor surface at high frequency. Example: RF conductors are often hollow or plated. Note: Effective resistance rises with frequency.

<!-- chapter 3: Applied Analog Electronics -->
<!-- page lesson_DeptElectricalEngineering_3: Applied Analog Electronics -->
Analog electronics amplify, filter and process continuous signals.

- **PN junction:** Interface between P and N semiconductor forming depletion region and diode action. Example: Forward bias lowers barrier and current rises sharply. Note: Reverse breakdown can damage ordinary diodes.
- **Diode rectifier:** Circuit converting AC to pulsating DC using diodes. Example: Bridge rectifier feeding a smoothing capacitor. Note: Output needs filtering for steady DC.
- **Zener diode:** Diode designed to operate in reverse breakdown for voltage regulation. Example: A 5.1 V device stabilises a reference rail. Note: Current must be limited by series resistor.
- **BJT:** Bipolar transistor where base current controls larger collector current. Example: Switching a relay from a microcontroller pin via transistor. Note: It is current controlled and has base current draw.
- **MOSFET:** Field effect transistor where gate voltage controls channel current. Example: Switching a motor with low gate drive current. Note: Gate charge and on resistance matter in switching.
- **Amplifier gain:** Ratio of output to input signal, often expressed in decibels. Example: Voltage gain 100 equals 40 dB. Note: Gain falls at high and low frequencies.
- **Op amp:** High gain differential amplifier used with feedback for precise functions. Example: Inverting amplifier gain set by resistor ratio. Note: Real devices have offset, saturation and bandwidth limits.
- **Negative feedback:** Returning part of output opposing input to stabilise gain and reduce distortion. Example: Emitter resistor stabilises transistor bias. Note: Excess phase shift can cause oscillation.
- **Active filter:** Filter using op amps and RC networks without inductors. Example: Low pass stage removes high frequency noise. Note: Component tolerance and op amp bandwidth limit accuracy.
- **Oscillator:** Circuit generating periodic signal using positive feedback and frequency selective network. Example: RC phase shift oscillator for audio tone. Note: Barkhausen criteria are necessary ideal conditions.
- **Differential amplifier:** Amplifier responding to difference between two inputs, rejecting common mode. Example: Instrumentation input rejecting mains hum on both leads. Note: Common mode rejection is finite.
- **Biasing:** Setting DC operating point for desired amplifier or switch operation. Example: Voltage divider bias for a transistor stage. Note: Temperature drift can shift operating point.

<!-- chapter 4: Digital Logic and Computing -->
<!-- page lesson_DeptElectricalEngineering_4: Digital Logic and Computing -->
Digital logic and computing represent information with binary states and programs.

- **Boolean algebra:** Algebra of binary variables with AND OR NOT operations. Example: Simplifying logic for a control interlock. Note: De Morgan laws convert AND OR with complements.
- **Logic gate:** Circuit implementing a Boolean function such as AND, OR, NOT, NAND. Example: NAND gates can build any logic function. Note: Propagation delay limits speed.
- **Karnaugh map:** Grid method grouping ones to simplify Boolean expressions. Example: Grouping adjacent cells removes a variable. Note: It becomes unwieldy beyond about five variables.
- **Multiplexer:** Combinational circuit selecting one of several inputs to output. Example: Select lines choose one sensor signal to an ADC. Note: It is data selector, demultiplexer is reverse.
- **Decoder:** Circuit activating one output corresponding to binary input code. Example: Driving one of eight LEDs from three bits. Note: Enable input can disable all outputs.
- **Flip flop:** Bistable sequential element storing one bit, clocked in D type. Example: A D flip flop captures data on clock edge. Note: Setup and hold times must be met.
- **Counter:** Sequential circuit cycling through a sequence of states. Example: Dividing clock frequency by ten with decade counter. Note: Asynchronous counters have cumulative delay glitches.
- **Shift register:** Register moving bits serially or parallel under clock control. Example: Converting serial data to parallel byte. Note: Direction and load controls define type.
- **Finite state machine:** Model with states, inputs, outputs and transitions. Example: Traffic light controller sequencing lamps. Note: State encoding affects speed and logic size.
- **ADC:** Converter turning analog voltage into digital code. Example: Microcontroller reading a temperature sensor voltage. Note: Resolution and sampling rate trade with cost.
- **DAC:** Converter turning digital code into analog voltage or current. Example: Generating audio waveform from samples. Note: Output needs reconstruction filtering.
- **Binary arithmetic:** Addition and subtraction using base two and two complement for negatives. Example: Adding 1010 and 0101 gives 1111. Note: Overflow detection differs for signed numbers.
- **Microprocessor architecture:** Organisation of CPU, memory, buses and input output. Example: Fetch decode execute cycle running instructions. Note: Cache hierarchy bridges speed gap to memory.

<!-- chapter 5: Signals, Systems and Control -->
<!-- page lesson_DeptElectricalEngineering_5: Signals, Systems and Control -->
Signals and control describe dynamic behaviour, stability and feedback.

- **Signal:** A function conveying information, often varying with time. Example: Voice waveform sampled for processing. Note: Classification depends on continuity and periodicity.
- **System linearity:** System obeying superposition and scaling. Example: Doubling input doubles output in a linear amplifier. Note: Saturation breaks linearity.
- **Convolution:** Operation giving LTI system output from input and impulse response. Example: Filtering audio with a finite impulse response. Note: It assumes linear time invariant system.
- **Fourier transform:** Representation of signal as sum of frequency components. Example: Finding harmonics in a distorted current waveform. Note: Windowing affects spectral leakage in sampled data.
- **Laplace transform:** Transform converting differential equations to algebraic s domain equations. Example: Analysing RC transient as pole at minus one over RC. Note: Region of convergence matters for inverse.
- **Transfer function:** Ratio of Laplace output to input with zero initial conditions. Example: First order lag K over tau s plus one. Note: Poles determine natural modes and stability.
- **Pole and zero:** Roots of denominator and numerator of transfer function. Example: Left half plane poles give decaying modes. Note: Right half plane pole means instability for causal system.
- **Bode plot:** Log magnitude and phase versus log frequency graphs. Example: Checking gain and phase margin of a loop. Note: Straight line approximations near corners.
- **Sampling theorem:** Sample above twice highest frequency to avoid aliasing. Example: Audio sampled at 44.1 kHz for 20 kHz bandwidth. Note: Anti alias filter is needed before sampling.
- **Aliasing:** High frequency components masquerading as low frequencies after undersampling. Example: Wagon wheels appearing to rotate backwards on video. Note: It cannot be undone after sampling.
- **PID control:** Proportional integral derivative feedback control law. Example: Integral action removes steady state temperature offset. Note: Derivative amplifies noise.
- **Stability margin:** Measure of how far loop is from oscillation, gain and phase margins. Example: 45 degree phase margin is a common design target. Note: Margins at one frequency do not guarantee all robustness.

<!-- chapter 6: Electrical Machines -->
<!-- page lesson_DeptElectricalEngineering_6: Electrical Machines -->
Machines convert between electrical and mechanical energy.

- **DC motor:** Machine converting DC electrical power to mechanical using commutator and field. Example: Speed controlled by armature voltage. Note: Back EMF limits armature current at speed.
- **Back EMF:** Voltage induced in armature opposing supply, proportional to speed and flux. Example: Motor current falls as it accelerates. Note: Stall current can be dangerously high.
- **Synchronous machine:** AC machine whose rotor rotates at synchronous speed locked to supply frequency. Example: Generator in a power station driven by turbine. Note: It needs excitation and synchronising to grid.
- **Induction motor:** AC motor where rotor currents are induced by rotating stator field. Example: Industrial pump motor running slightly below synchronous speed. Note: Slip is necessary for torque production.
- **Slip:** Relative difference between synchronous and rotor speed. Example: 1500 rpm field and 1440 rpm rotor give 4 percent slip. Note: At synchronous speed ideal torque is zero.
- **Transformer:** Static device transferring AC power between windings by mutual induction. Example: Stepping 11 kV down to 400 V for distribution. Note: It does not work on steady DC.
- **Turns ratio:** Ratio of secondary to primary turns setting voltage ratio ideally. Example: 1000 to 100 turns steps 2300 V to 230 V. Note: Load current ratio is inverse ideally.
- **Transformer losses:** Copper I squared R losses and core hysteresis and eddy current losses. Example: Efficiency peaks near load where copper equals iron loss. Note: Open and short circuit tests separate them.
- **Generator EMF equation:** Induced EMF proportional to flux, speed, conductors and winding factors. Example: Raising field current raises terminal voltage. Note: Armature reaction distorts main flux under load.
- **Armature reaction:** Effect of armature current magnetic field on main field. Example: Brush shift or compensating windings reduce sparking. Note: It can demagnetise or cross magnetise depending brush position.
- **Stepper motor:** Motor moving in discrete angular steps under pulsed excitation. Example: Positioning a 3D printer axis without encoder. Note: Missed steps occur if torque or speed excessive.
- **Servo motor:** Motor with feedback for precise position, speed or torque control. Example: Robot joint holding commanded angle. Note: Tuning affects stiffness and oscillation.

<!-- chapter 7: Power Systems and Protection -->
<!-- page lesson_DeptElectricalEngineering_7: Power Systems and Protection -->
Power systems generate, transmit, distribute and protect electrical energy.

- **Per unit system:** Expressing quantities as fractions of chosen base values. Example: Fault calculation with 100 MVA base across voltage levels. Note: Base changes must be converted consistently.
- **Load flow:** Calculation of bus voltages and power flows for given generation and load. Example: Planning voltage profile of a distribution feeder. Note: It is nonlinear and solved iteratively.
- **Power factor correction:** Adding capacitors to supply lagging reactive power locally. Example: Capacitor bank at factory intake reduces line current. Note: Overcorrection can cause leading factor and voltage rise.
- **Transmission line model:** Representation by resistance, inductance, capacitance and conductance per length. Example: Pi model for medium length line studies. Note: Short line model neglects shunt capacitance.
- **Corona discharge:** Ionisation of air around high voltage conductor causing loss and noise. Example: Hissing and glow on extra high voltage lines in rain. Note: Larger conductor diameter reduces surface gradient.
- **Short circuit fault:** Abnormal low impedance path causing large current. Example: Phase to earth fault tripping a feeder breaker. Note: Fault level depends on source impedance.
- **Relay protection:** Detecting abnormal conditions and initiating breaker tripping. Example: Overcurrent relay isolating a faulted feeder. Note: Settings must coordinate selectivity and speed.
- **Circuit breaker:** Switchgear interrupting normal and fault currents safely. Example: Vacuum breaker clearing a distribution fault. Note: It needs relay or trip unit to decide fault.
- **Fuse:** Protective device melting a element under excessive current. Example: Protecting a small transformer or cable. Note: It is single use and must be correctly rated.
- **Earthing system:** Connection of equipment and neutral to earth for safety and fault clearing. Example: Earth electrode at a substation. Note: Low resistance alone does not guarantee safety without bonding.
- **Lightning arrester:** Device diverting surge overvoltage to earth to protect equipment. Example: Surge arrester at transformer terminals. Note: Lead length adds voltage during fast surges.
- **Voltage regulation:** Change in voltage from no load to full load as percentage. Example: Transformer secondary voltage dropping under load. Note: Lagging power factor worsens regulation.

<!-- chapter 8: Power Electronics, Drives and Installation -->
<!-- page lesson_DeptElectricalEngineering_8: Power Electronics, Drives and Installation -->
Power electronics switch and convert power for drives and supplies.

- **Power diode and thyristor:** Semiconductor switches for rectification and controlled AC power. Example: Thyristor phase controlling a heater. Note: Thyristor turns off only when current falls below holding.
- **IGBT:** Insulated gate bipolar transistor combining gate control with high current capability. Example: Inverter switching a traction motor. Note: Switching losses and gate drive protection matter.
- **Rectifier:** Converter from AC to DC. Example: Three phase bridge supplying a DC drive. Note: Harmonics distort supply current.
- **Inverter:** Converter from DC to AC of desired voltage and frequency. Example: Solar inverter feeding grid or loads. Note: Filtering and synchronisation are required for grid tie.
- **DC DC converter:** Circuit converting one DC voltage level to another using switching and storage. Example: Buck converter stepping 24 V to 5 V. Note: Efficiency and ripple depend on components and frequency.
- **PWM:** Pulse width modulation varying duty cycle to control average voltage. Example: Variable speed drive synthesising AC output. Note: Higher switching frequency raises losses but eases filtering.
- **Variable frequency drive:** Power electronic drive controlling AC motor speed by voltage and frequency. Example: Pump speed reduced to save energy. Note: Motor cooling falls at low speed with shaft fan.
- **Soft starter:** Device ramping motor voltage to limit starting current and torque shock. Example: Starting a large compressor gently. Note: It does not control running speed like a drive.
- **Harmonic distortion:** Presence of frequencies that are multiples of fundamental in waveform. Example: Nonlinear loads overheating neutral conductors. Note: Filters or active front ends can reduce it.
- **Electrical installation:** Sizing and protecting cables, switchgear and circuits for safe use. Example: Choosing breaker and cable for a socket circuit. Note: Regulations and local codes must be followed.
- **Residual current device:** Device tripping when earth leakage current exceeds threshold. Example: 30 mA protection for socket outlets in wet areas. Note: It does not replace overcurrent protection.
- **Insulation resistance test:** Measuring resistance between conductors and earth to verify insulation. Example: Megger test before energising a new installation. Note: Test voltage must suit equipment rating.

<!-- chapter 9: Communication Systems -->
<!-- page lesson_DeptElectricalEngineering_9: Communication Systems -->
Communications encode, transmit and recover information over channels.

- **Modulation:** Varying carrier properties by information signal for transmission. Example: FM radio varying carrier frequency with audio. Note: Demodulation recovers original signal.
- **Amplitude modulation:** Carrier amplitude varies with message signal. Example: AM broadcast with sidebands around carrier. Note: It is noise sensitive and power inefficient.
- **Frequency modulation:** Carrier frequency varies with message signal. Example: FM broadcast resisting amplitude noise. Note: It needs wider bandwidth than AM.
- **Bandwidth:** Range of frequencies occupied or passed by signal or channel. Example: Voice channel about 4 kHz in telephony. Note: Wider bandwidth can carry higher data rate.
- **Nyquist and Shannon:** Limits linking bandwidth, sampling and maximum error free data rate. Example: Channel capacity rises with bandwidth and signal to noise ratio. Note: Shannon limit is theoretical maximum.
- **Digital modulation:** Mapping bits onto carrier amplitude, phase or frequency states. Example: QPSK sending two bits per symbol. Note: Higher order schemes need better signal to noise ratio.
- **Multiplexing:** Sharing a channel among multiple signals by time, frequency or code. Example: Many calls sharing one fibre by wavelengths. Note: Guard bands or slots prevent interference.
- **Antenna gain:** Concentration of radiated power in a direction compared with reference. Example: Directional antenna extending a wireless link. Note: Gain trades coverage angle for range.
- **Propagation path loss:** Reduction in signal power with distance and environment. Example: Mobile signal weakening far from base station. Note: Multipath fading causes rapid fluctuations.
- **Optical fibre:** Glass strand guiding light by total internal reflection for communication. Example: Backbone links carrying terabits with low loss. Note: Bending and connector contamination add loss.
- **Error correction coding:** Adding redundancy so receiver can detect or correct errors. Example: Forward error correction in satellite links. Note: Redundancy reduces net data rate.
- **Network protocol:** Rules for formatting, addressing, routing and acknowledging data. Example: TCP retransmitting lost packets. Note: Layers separate concerns but add overhead.

<!-- chapter 10: Embedded Systems, Measurement and Instrumentation -->
<!-- page lesson_DeptElectricalEngineering_10: Embedded Systems, Measurement and Instrumentation -->
Embedded and measurement systems sense, compute and act in real time.

- **Microcontroller:** Single chip computer with processor, memory and peripherals for control. Example: Arduino class board reading sensors and driving relays. Note: Resources are limited compared with general computer.
- **Embedded system:** Computing system dedicated to a function within a larger device. Example: Washing machine controller sequencing valves and motor. Note: Real time deadlines may be critical.
- **Interrupt:** Signal pausing main program to service urgent event. Example: Button press or timer overflow handled immediately. Note: Long interrupt routines harm responsiveness.
- **PWM output pin:** Digital pin switching rapidly to emulate analog average output. Example: Dimming LED by duty cycle. Note: Load may need filtering or driver stage.
- **Sensor:** Device converting physical quantity to electrical signal. Example: Thermistor resistance changing with temperature. Note: Calibration converts signal to accurate measurement.
- **Actuator:** Device converting electrical command to physical action. Example: Solenoid valve opening water flow. Note: Power stage must handle current and flyback.
- **Instrument accuracy:** Closeness of measured value to true value. Example: A meter within 0.5 percent of reading. Note: Resolution is not accuracy.
- **Oscilloscope:** Instrument displaying voltage versus time waveform. Example: Checking ripple on a power supply output. Note: Probe grounding and bandwidth affect measurement.
- **Multimeter:** Instrument measuring voltage, current and resistance. Example: Checking continuity of a fuse. Note: Measuring current requires series connection and correct range.
- **Data acquisition:** Sampling, conditioning and recording signals for analysis. Example: Logging motor current and temperature during test. Note: Aliasing and grounding errors corrupt data.
- **PLC:** Programmable logic controller for industrial automation. Example: Interlocking motors and conveyors in a plant. Note: Scan cycle and fail safe design matter.
- **Calibration:** Comparison with standard and adjustment or correction of instrument. Example: Checking a clamp meter against reference current. Note: Traceability links to national standards.
- **SCADA:** Supervisory control and data acquisition system monitoring and controlling industrial processes remotely. Example: Operators view substation status and switch feeders from a control centre. Note: Cyber security and fail safe design are critical.
