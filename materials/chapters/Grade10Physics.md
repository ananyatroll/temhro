<!-- chapter 1: Vector Quantities -->
<!-- page g10_phy_note_1: Vector Quantities -->
#### Short Notes

**Scalar quantity:** A quantity that has size (magnitude) only. It has no direction.
Examples: mass (kg), time (s), temperature (°C), speed (m/s), distance (m), energy (J), electric charge (C).

**Vector quantity:** A quantity that has both size and direction.
Examples: displacement (m), velocity (m/s), acceleration (m/s²), force (N), momentum (kg·m/s), weight (N).

Saying "I walked 5 km" gives distance, a scalar. Saying "I walked 5 km to the east" gives displacement, a vector. Direction changes the meaning.

**Representing a vector:** Draw an arrow. The length of the arrow shows the size. The arrowhead shows the direction. A scale must be chosen, for example 1 cm = 10 N.

**Equal vectors:** Two vectors are equal if they have the same size and the same direction, even if they start at different places.

**Negative vector:** The negative of a vector has the same size but opposite direction. If A is 20 N east, then -A is 20 N west.

**Adding vectors in a straight line:**
- Same direction: add the sizes. 30 N east + 20 N east = 50 N east.
- Opposite directions: subtract the smaller from the larger. The result takes the direction of the larger. 30 N east + 20 N west = 10 N east.

**Resultant vector:** The single vector that has the same effect as two or more vectors together.

**Triangle method:** Place the tail of the second vector at the head of the first. The resultant goes from the tail of the first to the head of the second.

**Parallelogram method:** Place both vectors tail to tail. Complete a parallelogram. The diagonal from the common tail is the resultant.

**Perpendicular vectors:** When two vectors are at 90° to each other, use Pythagoras:
R² = A² + B², so R = √(A² + B²). Unit: same as A and B.
Direction: tan θ = opposite / adjacent.

**Resolving a vector into components:** Any vector can be split into x and y parts.
- Horizontal component: Ax = A cos θ
- Vertical component: Ay = A sin θ
Here θ is the angle between the vector and the horizontal. Units are the same as A.

To add many vectors, add all x-components together and all y-components together, then combine:
R = √(Rx² + Ry²) and tan θ = Ry / Rx.

**Subtracting vectors:** A - B = A + (-B). Reverse B, then add.

**Multiplying a vector by a scalar:** The size changes, the direction stays the same if the scalar is positive, and reverses if the scalar is negative. Example: 3 × (10 N east) = 30 N east. -2 × (10 N east) = 20 N west.

**Unit vector:** A vector with size 1, used only to show direction. The unit vectors along x, y, z axes are written i, j, k. A vector can be written as A = Ax i + Ay j.

**Relative velocity idea:** Velocity also adds as a vector. A boat moving across a river is pushed sideways by the current, so its real path is the resultant of boat velocity and water velocity.

#### Worked Examples

**Example 1: Perpendicular displacement**
A student walks 3 km east, then 4 km north. Find the displacement from the start.
R = √(3² + 4²) = √(9 + 16) = √25 = 5 km.
Direction: tan θ = 4/3 = 1.333, so θ ≈ 53° north of east.
Total distance walked = 3 + 4 = 7 km, but displacement is only 5 km. This shows why direction matters.

**Example 2: Components of a force**
A force of 50 N acts at 30° above the horizontal. Find its components. Use cos 30° ≈ 0.866 and sin 30° = 0.5.
Fx = 50 × cos 30° = 50 × 0.866 = 43.3 N.
Fy = 50 × sin 30° = 50 × 0.5 = 25 N.
So the force pulls forward with 43.3 N and lifts up with 25 N.

**Example 3: Boat in a river**
A boat moves at 4 m/s straight across a river. The water flows at 3 m/s downstream. Find the real speed of the boat.
R = √(4² + 3²) = √(16 + 9) = √25 = 5 m/s.
The boat moves at 5 m/s in a direction angled downstream, not straight across.

<!-- chapter 2: Uniformly Accelerated Motion -->
<!-- page g10_phy_note_2: Uniformly Accelerated Motion -->
#### Short Notes

**Kinematics** is the study of motion without asking what force caused it.

**Distance:** Total length of path travelled. Scalar. Unit: metre (m).
**Displacement (s):** Change in position from start to finish, with direction. Vector. Unit: metre (m).

**Speed:** Distance divided by time. Scalar. Unit: m/s.
Average speed = total distance / total time.

**Velocity (v):** Displacement divided by time. Vector. Unit: m/s.
Average velocity = displacement / time taken.

**Acceleration (a):** Rate of change of velocity. Vector. Unit: m/s².
a = (v - u) / t, where u = initial velocity, v = final velocity, t = time.
If velocity increases, acceleration is positive in that direction. If a moving object slows down, it has deceleration, which is acceleration opposite to motion.

**Uniform acceleration:** Acceleration stays constant. Velocity changes by the same amount every second.

**Equations of uniformly accelerated motion** (use only when a is constant):
1. v = u + at
2. s = ut + ½at²
3. v² = u² + 2as
4. s = ½(u + v)t

Symbols: u = initial velocity (m/s), v = final velocity (m/s), a = acceleration (m/s²), t = time (s), s = displacement (m).
Choose the equation that contains your known values and the one unknown.

**Motion graphs:**
- Displacement-time graph: slope (gradient) = velocity. A straight sloping line means constant velocity. A curve getting steeper means accelerating.
- Velocity-time graph: slope = acceleration. Area under the graph = displacement.
- A horizontal line on a velocity-time graph means constant velocity, zero acceleration.

**Free fall:** Motion under gravity only, with air resistance ignored. All objects fall with the same acceleration g, about 9.8 m/s², or 10 m/s² in school problems, whatever their mass. A heavy stone and a light stone dropped together land together if air resistance is negligible. In real air, a feather falls slowly because air resistance is large compared with its weight.

For free fall use the same equations with a = g. Choose a positive direction and keep signs consistent. If down is positive, g is positive. If up is positive, g is negative.

**Object thrown upward:** It slows down, stops for an instant at the top (v = 0), then speeds up falling down. Time to go up equals time to come down to the same level. Speed on return to the starting level equals the starting speed, if air resistance is ignored.

Maximum height: use v² = u² - 2gh with v = 0, so h = u² / (2g).
Time to reach top: t = u / g.

**Stopping distance:** A braking vehicle needs distance to stop. From v² = u² + 2as with v = 0, stopping distance s = u² / (2|a|). If speed doubles, stopping distance becomes four times bigger. This is why fast driving is dangerous.

#### Worked Examples

**Example 1: Car accelerating**
A car starts from rest and accelerates at 2 m/s² for 5 s. Find final velocity and distance.
u = 0, a = 2 m/s², t = 5 s.
v = u + at = 0 + 2 × 5 = 10 m/s.
s = ut + ½at² = 0 + ½ × 2 × 25 = 25 m.
The car reaches 10 m/s after travelling 25 m.

**Example 2: Stone dropped from a building**
A stone is dropped from rest from a height of 45 m. Use g = 10 m/s². Find time to fall and speed at the ground.
u = 0, a = 10 m/s², s = 45 m.
s = ½at², so 45 = ½ × 10 × t² = 5t², so t² = 9, t = 3 s.
v = u + at = 0 + 10 × 3 = 30 m/s.
Check with v² = u² + 2as = 0 + 2 × 10 × 45 = 900, so v = 30 m/s. Correct.

**Example 3: Ball thrown upward**
A ball is thrown straight up at 20 m/s. Use g = 10 m/s². Find maximum height and total time in the air.
At the top v = 0. h = u² / (2g) = 400 / 20 = 20 m.
Time to top: t = u / g = 20 / 10 = 2 s. Total time = 2 + 2 = 4 s.
It returns to the hand at 20 m/s downward.

<!-- chapter 3: Elasticity and Static Equilibrium of Rigid Body -->
<!-- page g10_phy_note_3: Elasticity and Static Equilibrium of Rigid Body -->
- **Elasticity** is returning to original shape after deformation; **plasticity** is permanent deformation. The elastic limit is the greatest stress without permanent change.
- **Hooke law:** within the elastic limit, extension is proportional to force, F = kx, where k is spring constant in N/m.
- **Stress** = force / cross sectional area, measured in pascals. **Strain** = extension / original length and has no unit. **Young modulus** = stress / strain and measures stiffness.
- **Density** = mass / volume. **Specific gravity (relative density)** compares a density with water and has no unit. A hydrometer measures liquid density.
- A **rigid body** keeps its shape under forces. **Static equilibrium** requires resultant force zero and resultant torque zero.
- **Torque / moment** = force x perpendicular distance from pivot. Clockwise moments equal anticlockwise moments in rotational equilibrium.
- The **centre of gravity** is where weight seems to act. A lower centre of gravity and wider base make a body more stable. Stable, unstable and neutral equilibrium differ in response to displacement.
- Worked example: a spring extends 0.04 m under 8 N, so k = 8 / 0.04 = 200 N/m. A 50 N force 0.3 m from a pivot gives moment 15 N m.

<!-- chapter 4: Static and Current Electricity -->
<!-- page g10_phy_note_4: Static and Current Electricity -->
#### Short Notes

**Electric charge:** Property of matter that causes electric forces. Unit: coulomb (C). There are two types: positive and negative. Like charges repel. Unlike charges attract. Charge of one electron is about -1.6 × 10⁻¹⁹ C. Charge is conserved: it is not created or destroyed, only transferred.

**Charging by friction:** Rubbing transfers electrons. The material that gains electrons becomes negative. The material that loses electrons becomes positive. Example: a plastic rod rubbed with fur gains electrons and becomes negative. A glass rod rubbed with silk loses electrons and becomes positive.

**Conductors and insulators:** Conductors let charge move easily, for example copper, aluminium, iron. Insulators block charge movement, for example plastic, rubber, dry wood, glass. Semiconductors are in between, for example silicon.

**Charging by induction and earthing:** A charged object brought near a neutral conductor pushes or pulls electrons inside it, separating charge without touching. Earthing (grounding) connects an object to Earth so excess charge flows away safely. Lightning conductors earth buildings for protection.

**Coulomb's Law:** Force between two point charges:
F = k Q1 Q2 / r²
F in newtons (N), Q1 and Q2 in coulombs (C), r in metres (m), k ≈ 9 × 10⁹ N·m²/C².
Force grows with charge size and falls quickly with distance. Double the distance, force becomes one quarter.

**Electric field:** Region around a charge where another charge feels a force. Field strength E = F / Q. Unit: N/C. Direction is the direction of force on a positive test charge: away from positive charge, toward negative charge. Field lines never cross. Closer lines mean stronger field.
For a point charge: E = kQ / r².

**Electric potential and potential difference (voltage):** Potential difference V is energy transferred per unit charge. V = W / Q. Unit: volt (V), where 1 V = 1 J/C. A 9 V battery gives 9 joules to each coulomb of charge passing through it.

**Electric current (I):** Rate of flow of charge. I = Q / t. Unit: ampere (A), where 1 A = 1 C/s. Conventional current flows from positive to negative outside the battery, opposite to electron flow in metals.

**Resistance (R):** Opposition to current flow. Unit: ohm (Ω). Resistance of a wire: R = ρL / A, where ρ is resistivity of the material, L is length, A is cross-sectional area. Longer wire, more resistance. Thicker wire, less resistance.

**Ohm's Law:** V = IR. Voltage (V) = current (A) × resistance (Ω). For ohmic conductors at constant temperature, current is proportional to voltage. A graph of V against I is a straight line through the origin; its slope is resistance.

**Series circuit:** Components in one single path.
- Current is the same everywhere: I = I1 = I2.
- Voltages add: V = V1 + V2.
- Resistances add: Rtotal = R1 + R2 + ...
If one bulb breaks, all go out.

**Parallel circuit:** Components in separate branches.
- Voltage is the same across each branch: V = V1 = V2.
- Currents add: I = I1 + I2.
- 1/Rtotal = 1/R1 + 1/R2 + ...
Total resistance is smaller than the smallest branch resistance. If one bulb breaks, others stay on. House wiring is parallel so each appliance gets full mains voltage and works independently.

**Electrical power:** P = VI. Unit: watt (W). Also P = I²R and P = V² / R.
**Electrical energy:** E = Pt = VIt. Unit: joule (J). For electricity bills, energy is measured in kilowatt-hours (kWh): energy (kWh) = power (kW) × time (h).

**Cells and batteries:** Cells in series add voltage. Internal resistance of a real battery wastes some voltage inside the battery, so terminal voltage falls when current is drawn.

**Safety:** Fuses and circuit breakers cut current when it is too large. Earth wire carries fault current safely to ground. Never touch mains electricity with wet hands. Insulation on wires prevents shocks and short circuits. A short circuit has very low resistance, so current becomes dangerously large and wires heat up.

**Measuring:** Ammeter measures current and is connected in series. Voltmeter measures voltage and is connected in parallel.

#### Worked Examples

**Example 1: Coulomb force**
Two charges Q1 = 2 × 10⁻⁶ C and Q2 = 3 × 10⁻⁶ C are 0.3 m apart. k = 9 × 10⁹. Find the force.
F = k Q1 Q2 / r² = (9 × 10⁹ × 2 × 10⁻⁶ × 3 × 10⁻⁶) / 0.09
Numerator: 9 × 2 × 3 × 10⁹⁻⁶⁻⁶ = 54 × 10⁻³ = 0.054.
F = 0.054 / 0.09 = 0.6 N.
If both charges have the same sign, the force is repulsive.

**Example 2: Series and parallel resistors**
A 6 Ω and a 3 Ω resistor are connected to a 9 V battery.
In series: Rtotal = 6 + 3 = 9 Ω. Current I = V/R = 9/9 = 1 A through both.
In parallel: 1/Rtotal = 1/6 + 1/3 = 1/6 + 2/6 = 3/6 = 1/2, so Rtotal = 2 Ω.
Total current I = 9/2 = 4.5 A. Check by branches: through 6 Ω, I = 9/6 = 1.5 A; through 3 Ω, I = 9/3 = 3 A; total = 1.5 + 3 = 4.5 A. Correct.

**Example 3: Power and energy cost idea**
An electric heater rated 2000 W runs for 3 hours. Find energy used in kWh and joules.
Power = 2000 W = 2 kW. Energy = 2 kW × 3 h = 6 kWh.
In joules: E = Pt = 2000 × (3 × 3600) = 2000 × 10800 = 21,600,000 J = 2.16 × 10⁷ J.

<!-- chapter 5: Magnetism -->
<!-- page g10_phy_note_5: Magnetism -->
#### Short Notes

**Magnet:** An object that attracts iron, steel, nickel, and cobalt. These are called magnetic materials. Every magnet has two poles: north (N) and south (S). Like poles repel. Unlike poles attract. If you cut a magnet in half, each piece still has both N and S poles. A single isolated pole does not exist.

**Magnetic field:** Region around a magnet where a magnetic force acts. Unit of magnetic field strength (flux density) B: tesla (T). Field lines go from north to south outside the magnet, and from south to north inside. Lines never cross. Closer lines mean stronger field. A compass needle is a small magnet; it points along the field direction.

**Earth's magnetic field:** Earth acts like a huge magnet. A compass north pole points roughly toward geographic north because it is attracted to a magnetic south pole near geographic north. The small angle between true north and compass north is called declination.

**Magnetisation and demagnetisation:** Stroking iron with a magnet, or placing it in a strong field, can magnetise it. Heating strongly, hammering, or using alternating current in a coil can demagnetise it. Soft iron magnetises and demagnetises easily, good for electromagnets. Steel keeps magnetism longer, good for permanent magnets.

**Electromagnetism:** Electric current creates a magnetic field. This links electricity and magnetism.

**Field around a straight wire:** Current in a straight wire makes circular magnetic field lines around the wire. Use the right-hand grip rule: thumb points in conventional current direction, curled fingers show field direction. Stronger current gives stronger field. Field gets weaker farther from the wire.

**Solenoid:** A coil of wire. Current in a solenoid makes a field like a bar magnet, with N and S ends. Field inside is strong and fairly uniform. Make an electromagnet stronger by: increasing current, adding more turns, and putting a soft iron core inside. An electromagnet can be switched on and off, unlike a permanent magnet. Uses: electric bell, relay, scrap-yard crane, loudspeaker, MRI machine.

**Force on a current-carrying conductor in a magnetic field:** A wire carrying current across a magnetic field feels a force.
F = BIL sin θ
F in newtons (N), B in tesla (T), I in amperes (A), L in metres (m), θ is angle between wire and field. Force is maximum when wire is perpendicular to field (θ = 90°, sin θ = 1). Force is zero when wire is parallel to field.

Direction: Fleming's left-hand rule. First finger = Field, seCond finger = Current, Thumb = Motion (force). Hold them all at right angles. This is the motor effect.

**Electric motor:** Uses the motor effect to turn electrical energy into movement. A coil in a magnetic field is pushed around. A split-ring commutator reverses current every half turn so the coil keeps rotating in the same direction. Motors are in fans, pumps, washing machines, electric vehicles.

**Electromagnetic induction:** Moving a magnet near a coil, or changing magnetic field through a coil, induces a voltage (emf) in the coil. If the circuit is complete, induced current flows. This is the generator effect, opposite of the motor effect.

**Faraday's Law:** Induced emf is proportional to rate of change of magnetic flux. Faster movement, stronger magnet, and more turns give bigger emf.
Simple form: emf = -N ΔΦ / Δt, where N is number of turns and Φ is magnetic flux. Unit: volt (V).
**Lenz's Law:** Induced current acts to oppose the change that caused it. The minus sign in Faraday's Law shows this opposition. This is why pushing a magnet into a coil feels resistance.

**Generator:** Turns movement into electrical energy by rotating a coil in a magnetic field, or rotating a magnet near coils. Output is alternating current (AC) if slip rings are used. Hydroelectric dams, including Ethiopian dams on rivers, use falling water to spin generators.

**Transformer:** Changes AC voltage using two coils on an iron core. It works only with alternating current, because a changing field is needed for induction.
Vs / Vp = Ns / Np
Vs, Vp are secondary and primary voltages; Ns, Np are secondary and primary turns.
Step-up transformer: Ns > Np, voltage increases, current decreases. Used to send electricity over long distances at high voltage to reduce energy loss as heat in wires.
Step-down transformer: Ns < Np, voltage decreases. Used near homes to bring voltage to safe usable level.
For an ideal transformer, power in equals power out: Vp Ip = Vs Is.

**Moving charges in magnetic fields:** A charged particle moving across a magnetic field feels a force perpendicular to its motion, so it moves in a circle. This is used in mass spectrometers and particle accelerators.

#### Worked Examples

**Example 1: Force on a wire**
A wire of length 0.5 m carries 4 A perpendicular to a magnetic field of 0.2 T. Find the force.
F = BIL = 0.2 × 4 × 0.5 = 0.4 N.
Direction is given by Fleming's left-hand rule.

**Example 2: Transformer turns**
A transformer has 1000 primary turns and 100 secondary turns. Primary voltage is 220 V. Find secondary voltage.
Vs / Vp = Ns / Np, so Vs = Vp × Ns / Np = 220 × 100 / 1000 = 22 V.
This is a step-down transformer, 220 V to 22 V.

**Example 3: Induced emf**
A coil of 200 turns has magnetic flux change of 0.01 Wb in 0.1 s. Find induced emf size.
emf = N ΔΦ / Δt = 200 × 0.01 / 0.1 = 200 × 0.1 = 20 V.
Faster change or more turns would give a bigger emf.

<!-- chapter 6: Electromagnetic Waves and Geometrical Optics -->
<!-- page g10_phy_note_6: Electromagnetic Waves and Geometrical Optics -->
- **Electromagnetic waves** travel at about 3 x 10^8 m/s in vacuum without a medium. In order of increasing frequency: radio, microwave, infrared, visible light, ultraviolet, X rays, gamma rays.
- For any wave, speed = frequency x wavelength, v = f lambda. Higher frequency means shorter wavelength and more energy.
- **Reflection:** angle of incidence equals angle of reflection, measured from the normal. Plane mirrors form upright, same size, virtual images.
- **Refraction** is bending at a boundary because light speed changes. Refractive index n = speed in vacuum / speed in medium = sin i / sin r for entry from air.
- **Total internal reflection** occurs in a denser medium beyond the critical angle; it is used in optical fibres and prisms.
- **Concave mirrors** and **convex lenses** converge rays and can form real images. **Convex mirrors** and **concave lenses** diverge rays and form virtual images.
- Lens and mirror formula: 1/f = 1/u + 1/v. Magnification = image height / object height = v / u.
- The eye focuses light with cornea and lens onto the retina. Accommodation changes lens shape. Myopia is corrected with a concave lens; hypermetropia with a convex lens.
- A prism disperses white light into red to violet. Primary colours of light are red, green and blue.
