# AASTU/ASTU UAT Applied Engineering Physics and Mechanics

Original study material for Temhro. It is aligned in topic coverage and timed multiple-choice style with the AASTU/ASTU entrance announcement that Physics is drawn from the Grades 9 to 12 syllabus, and with Ethiopian Grades 11 and 12 physics units covering measurement, vectors, kinematics, dynamics, work and energy, rotation, equilibrium, fluids, thermodynamics, oscillations and waves, optics, electrostatics, current, magnetism and induction. Some unofficial guides describe older aptitude-style UAT formats and a small physics share, so treat exact question counts as unconfirmed and always check the current university announcement. Questions here are original, in SI units, and mixed from recall to multi-step calculation, including harder rotational-dynamics style items. Unless a question says otherwise, use g = 10 m/s^2 for quick entrance-style arithmetic; in laboratory work g is about 9.8 m/s^2.

How to use this file: read one topic, cover each flashcard answer and say it aloud, then do MCQs in timed blocks of 25. For every wrong MCQ, write the formula you should have used before reading the explanation again.

## 1. Units and Measurement

Physics answers need a number and a unit. SI base units include metre (m), kilogram (kg), second (s), ampere (A), kelvin (K), mole (mol) and candela (cd). Derived units are built from these: newton N = kg m/s^2, joule J = N m, watt W = J/s, pascal Pa = N/m^2, hertz Hz = 1/s, volt V = J/C, ohm = V/A. Prefixes: kilo 10^3, centi 10^-2, milli 10^-3, micro 10^-6, mega 10^6. To change km/h to m/s divide by 3.6. Density rho = m/V; 1 g/cm^3 = 1000 kg/m^3. Accuracy is closeness to the true value; precision is closeness of repeated readings to each other. Percentage error = |measured - true|/true x 100%. Significant figures show how trustworthy digits are: non-zero digits count, zeros between non-zero digits count, trailing zeros after a decimal point count. Scalars have size only (mass, speed, energy); vectors have size and direction (displacement, velocity, force). For perpendicular vectors, resultant = sqrt(A^2 + B^2).

Worked example: A density of 2.5 g/cm^3 is 2.5 x 1000 = 2500 kg/m^3. A speed of 72 km/h is 72/3.6 = 20 m/s.
Exam trap: convert cm to m, g to kg and minutes to seconds before using a formula, not after.

## 2. Kinematics

Displacement is change of position with direction; distance is total path length. Average velocity = displacement/time; average speed = distance/time. Acceleration a = (v - u)/t. For constant acceleration: v = u + at; s = ut + (1/2)at^2; v^2 = u^2 + 2as; s = ((u+v)/2)t. On a displacement-time graph, slope is velocity. On a velocity-time graph, slope is acceleration and area under the graph is displacement. In free fall near Earth, a = g downward; a dropped object has v = gt and falls (1/2)gt^2. Projectile motion splits into horizontal motion at constant velocity and vertical motion with acceleration g. Time to top = u_y/g, maximum height = u_y^2/(2g), and range on level ground = u^2 sin(2theta)/g, greatest at 45 degrees. Relative speed of objects moving toward each other adds; moving the same way, subtract.

Worked example: A bus starts at 5 m/s and accelerates at 2 m/s^2 for 6 s. Final speed v = 5 + 2(6) = 17 m/s. Distance s = 5(6) + 0.5(2)(36) = 66 m.
Exam trap: deceleration is still acceleration, with a sign opposite the velocity.

## 3. Dynamics and Newton's Laws

First law: an object keeps its velocity unless a net force acts; this resistance to change is inertia, measured by mass. Second law: net force F = ma, in the direction of acceleration. Third law: forces come in equal and opposite pairs acting on different objects, so they do not cancel on one object. Weight W = mg acts downward; mass in kg is not weight in N. Normal force is the surface push perpendicular to the surface. Friction opposes slipping or motion; limiting friction is about mu_s N and kinetic friction is mu_k N. On an incline at angle theta, weight splits into mg sin(theta) down the slope and mg cos(theta) into the slope, so N = mg cos(theta) when no other perpendicular force acts. A spring obeys F = kx within its elastic limit. Uniform circular motion needs centripetal acceleration a = v^2/r toward the centre and net force mv^2/r, even though speed is constant. Draw a free-body diagram and choose axes before writing equations.

Worked example: A 4 kg crate is pushed with 30 N against 10 N friction. Net force = 20 N, so a = 20/4 = 5 m/s^2.
Exam trap: constant velocity means net force zero, not no forces at all.

## 4. Work, Energy and Power

Work W = Fs cos(theta), where theta is the angle between force and displacement. Work is positive when force helps motion, negative when it opposes motion, and zero when force is perpendicular to displacement. Kinetic energy KE = (1/2)mv^2. Gravitational potential energy near Earth GPE = mgh. Elastic potential energy = (1/2)kx^2. Net work equals change in kinetic energy. If only gravity or springs do work, mechanical energy KE + PE stays constant. Power P = W/t = Fv for a force along the motion. Efficiency = useful output/total input x 100%, and is never above 100% for a real machine.

Worked example: A 2 kg ball falls 5 m from rest, g = 10 m/s^2. Loss of GPE = 2 x 10 x 5 = 100 J, so (1/2)(2)v^2 = 100 and v = 10 m/s.
Exam trap: doubling speed makes kinetic energy four times larger, because v is squared.

## 5. Momentum

Momentum p = mv is a vector in the direction of velocity. Impulse = F x delta t = change in momentum, so a longer stopping time means a smaller average force for the same momentum change; this is why airbags and bent knees help. Total momentum of a system is conserved when net external impulse is negligible, as in most short collisions and explosions. In a perfectly inelastic collision objects stick together and kinetic energy is not conserved, although momentum is. In an elastic collision both momentum and kinetic energy are conserved. Recoil follows from total momentum staying zero if it started at zero.

Worked example: A 3 kg trolley at 4 m/s sticks to a stationary 1 kg trolley. Initial p = 12 kg m/s; combined mass 4 kg, so final speed = 12/4 = 3 m/s.
Exam trap: give momentum a direction or sign; opposite velocities subtract.

## 6. Rotational Motion

Angle in radians: arc length s = r theta. Angular velocity omega = delta theta/delta t, and tangential speed v = r omega. Angular acceleration alpha = delta omega/delta t, and tangential acceleration a_t = r alpha. Torque tau = Fr sin(theta) is the turning effect of a force; it is greatest when force is perpendicular to the lever arm. Moment of inertia I measures resistance to angular acceleration and depends on mass distribution: point mass I = mr^2, solid disc about its centre I = (1/2)Mr^2, solid sphere I = (2/5)Mr^2, hoop I = Mr^2. Rotational form of Newton's second law: tau = I alpha. Rotational kinetic energy = (1/2)I omega^2. Angular momentum L = I omega is conserved when net external torque is zero. Rolling without slipping needs v = r omega and a = r alpha; for a solid cylinder rolling down an incline, a = (2/3)g sin(theta). Equilibrium needs net force zero and net torque zero.

Worked example: A force of 20 N acts perpendicular at 0.5 m from a hinge. Torque = 20 x 0.5 = 10 N m.
Exam trap: use radians, not degrees, in s = r theta and v = r omega.

## 7. Gravitation

Newton's law: F = G m1 m2/r^2, attractive, along the line joining the masses, with G = 6.67 x 10^-11 N m^2/kg^2. Doubling distance makes force one quarter; doubling one mass doubles force. Gravitational field strength g = F/m = GM/r^2 near a planet of mass M and radius r. For a circular orbit, gravity supplies centripetal force: mv^2/r = GMm/r^2, so orbital speed v = sqrt(GM/r), independent of the satellite mass. Kepler's third law: T^2 is proportional to r^3 for orbits around the same body. Escape speed from a planet is sqrt(2) times the circular orbit speed at its surface. Weight changes with g; mass does not.

Worked example: If separation between two masses becomes three times larger, force becomes 1/3^2 = 1/9 of the original.
Exam trap: r is centre-to-centre distance, not height above the surface alone.

## 8. Fluids

Pressure P = F/A; the same force on a smaller area gives larger pressure. In a static liquid, pressure increases with depth: delta P = rho g h, added to surface pressure. Pascal's principle: pressure applied to an enclosed fluid is transmitted equally, so a hydraulic lift gives F2 = F1 A2/A1. Archimedes' principle: upthrust equals weight of fluid displaced, rho_fluid V_displaced g. An object floats when upthrust equals its weight. For steady incompressible flow, continuity A1v1 = A2v2 means narrower pipe, faster flow. Volume flow rate Q = Av. Bernoulli's principle for ideal steady flow: faster flow has lower pressure, P + (1/2)rho v^2 + rho g h = constant along a streamline. Viscosity is internal friction in a fluid; surface tension acts like a stretched skin.

Worked example: Water, rho = 1000 kg/m^3, at depth 3 m with g = 10 m/s^2 gives extra pressure 1000 x 10 x 3 = 30,000 Pa.
Exam trap: upthrust uses density of the fluid, not density of the object.

## 9. Thermodynamics Basics

Temperature measures average kinetic energy of particles; heat is energy transferred because of temperature difference. Kelvin T = Celsius + 273, and gas-law ratios must use kelvin. Heat for temperature change Q = mc delta T, where c is specific heat capacity. Heat for phase change Q = mL, with no temperature change during melting or boiling at constant pressure. Thermal expansion: delta L = alpha L delta T. Ideal gas: PV = nRT. At constant temperature Boyle's law P1V1 = P2V2; at constant pressure Charles's law V1/T1 = V2/T2. First law, with W as work done by the gas: delta U = Q - W. Second law: heat does not flow by itself from cold to hot, and no heat engine is 100% efficient. Carnot maximum efficiency = 1 - T_cold/T_hot with kelvin temperatures. Conduction needs contact, convection needs fluid movement, radiation needs no medium.

Worked example: Heating 2 kg of water, c = 4200 J/kg K, by 10 K needs Q = 2 x 4200 x 10 = 84,000 J.
Exam trap: a temperature change of 10 degrees Celsius is also 10 K, but 10 degrees Celsius itself is 283 K.

## 10. Waves and Sound

A wave transfers energy without transferring matter overall. Wavelength lambda is distance between neighbouring crests; frequency f is cycles per second in Hz; period T = 1/f; wave speed v = f lambda. Transverse waves vibrate perpendicular to travel, like light and string waves; longitudinal waves vibrate parallel, like sound. Amplitude relates to energy and loudness or brightness. Reflection, refraction, diffraction and interference are wave behaviours; diffraction is strongest when gap size is near wavelength. Sound needs a medium, travels faster in solids than liquids than gases, and echo distance = vt/2 because sound travels there and back. Beats occur at |f1 - f2|. Doppler effect: source moving toward observer raises heard frequency; moving away lowers it. Intensity falls with inverse square of distance from a point source. For a string fixed at both ends, fundamental frequency f = v/(2L).

Worked example: A wave of frequency 50 Hz and wavelength 0.4 m has speed v = 50 x 0.4 = 20 m/s.
Exam trap: when a wave enters a new medium, frequency stays set by the source; speed and wavelength change.

## 11. Electricity and Magnetism Basics

Charge Q is in coulombs; current I = Q/t in amperes. Voltage is energy per charge, V = W/Q. Ohm's law V = IR for an ohmic conductor at constant temperature. Resistance R = rho L/A: longer or thinner wire, more resistance. Series resistors add, R = R1 + R2, with same current. Parallel resistors share voltage and 1/R = 1/R1 + 1/R2, giving total less than the smallest. Electrical power P = VI = I^2 R = V^2/R; energy = Pt, and 1 kWh = 3.6 x 10^6 J. Coulomb's law F = k q1 q2/r^2, like charges repel and unlike attract. Electric field E = F/q. Capacitance C = Q/V stores charge and energy (1/2)CV^2. A current-carrying wire in a magnetic field feels F = BIL sin(theta); a moving charge feels F = qvB sin(theta), perpendicular to both velocity and field. Changing magnetic flux induces emf by Faraday's law; transformers work only with alternating current and Vs/Vp = Ns/Np for an ideal transformer.

Worked example: A 12 V battery across a 4 ohm resistor gives I = 12/4 = 3 A and power P = 12 x 3 = 36 W.
Exam trap: in parallel, voltage is common; in series, current is common.

## 12. Optics Basics

Light travels in straight lines in a uniform medium at c = 3.0 x 10^8 m/s in vacuum. Reflection: angle of incidence equals angle of reflection, measured from the normal. A plane mirror forms a virtual, upright, laterally inverted image the same size and distance behind the mirror. Refraction bends light when speed changes; refractive index n = c/v, and Snell's law n1 sin(theta1) = n2 sin(theta2). Entering a denser medium, light bends toward the normal and wavelength shortens while frequency stays constant. Total internal reflection happens going from denser to less dense beyond critical angle, sin(c) = 1/n for escape to air; this guides light in optical fibres. Convex lenses converge light and can form real inverted images; concave lenses diverge light and form virtual upright smaller images. Lens power P = 1/f with f in metres, in dioptres. Magnification m = image height/object height = image distance/object distance in magnitude. For a thin lens using real-is-positive distances, 1/f = 1/v + 1/u.

Worked example: A lens of focal length 0.25 m has power P = 1/0.25 = 4 dioptres.
Exam trap: measure all ray angles from the normal, not from the surface.

## Quick Revision Map (audit update)

Unit coverage in this file after audit (flashcards / MCQs). Use it to plan revision: weak units first, then mixed timed practice.

- Dynamics and Newton's Laws: 55 flashcards, 73 MCQs
- Electricity and Magnetism Basics: 45 flashcards, 73 MCQs
- Fluids: 35 flashcards, 59 MCQs
- Gravitation: 35 flashcards, 52 MCQs
- Kinematics: 50 flashcards, 80 MCQs
- Momentum: 35 flashcards, 52 MCQs
- Optics Basics: 35 flashcards, 52 MCQs
- Rotational Motion: 50 flashcards, 73 MCQs
- Thermodynamics Basics: 45 flashcards, 59 MCQs
- Units and Measurement: 40 flashcards, 59 MCQs
- Waves and Sound: 35 flashcards, 52 MCQs
- Work, Energy and Power: 40 flashcards, 66 MCQs

Audit notes: every flashcard and MCQ below is also in the app data with the same wording; reading passages are included inside each reading question so questions can be answered on their own. Check calculations in explanations when you mark your work; if an option looks like a rounded value, recompute before choosing.

## Flashcards (500)

Cover the answer, say it aloud, then check. Flashcards are grouped by topic.

### Flashcards: Units and Measurement

1. Q: Define density and give its SI unit.
   A: Density is mass per unit volume, rho = m/V, measured in kg/m^3.

2. Q: What is the difference between accuracy and precision?
   A: Accuracy is closeness to true value; precision is closeness of repeated readings to each other.

3. Q: State the SI units of force, energy and power.
   A: Force: newton (N). Energy: joule (J). Power: watt (W).

4. Q: How do you convert km/h to m/s?
   A: Divide by 3.6, because 1 km/h = 1000 m / 3600 s.

5. Q: What makes a quantity a vector?
   A: It has both magnitude and direction, like velocity or force.

6. Q: A delivery vehicle travels at 162 km/h on a straight road. What is this speed in m/s?
   A: 45 m/s. Divide by 3.6: 162/3.6 = 45 m/s.

7. Q: A laboratory bench is 300 cm long. What is its length in metres?
   A: 3 m. Divide centimetres by 100: 300/100 = 3 m.

8. Q: A metal sample has mass 9 kg and volume 0.5 m^3. What is its density?
   A: 18 kg/m^3. Density = m/V = 9/0.5 = 18 kg/m^3.

9. Q: A length whose true value is 120 cm is measured as 125 cm. What is the percentage error?
   A: 4.167 %. Percentage error = 5/120 x 100 = 4.16667%.

10. Q: A liquid has density 2.2 g/cm^3. What is this density in kg/m^3?
   A: 2200 kg/m^3. Multiply g/cm^3 by 1000: 2.2 x 1000 = 2200 kg/m^3.

11. Q: How many significant figures are in the measurement 12.30 m?
   A: 4 significant figures. Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

12. Q: Two perpendicular forces of 27 N and 36 N act on a load. What is the size of their resultant force?
   A: 45 N. Resultant = sqrt(27^2+36^2) = 45 N by Pythagoras.

13. Q: In a class test, a delivery vehicle travels at 180 km/h on a straight road. What is this speed in m/s?
   A: 50 m/s. Divide by 3.6: 180/3.6 = 50 m/s.

14. Q: In a class test, a laboratory bench is 325 cm long. What is its length in metres?
   A: 3.25 m. Divide centimetres by 100: 325/100 = 3.25 m.

15. Q: In a class test, a metal sample has mass 10 kg and volume 0.5 m^3. What is its density?
   A: 20 kg/m^3. Density = m/V = 10/0.5 = 20 kg/m^3.

16. Q: In a class test, a length whose true value is 130 cm is measured as 132 cm. What is the percentage error?
   A: 1.538 %. Percentage error = 2/130 x 100 = 1.53846%.

17. Q: In a class test, a liquid has density 2.4 g/cm^3. What is this density in kg/m^3?
   A: 2400 kg/m^3. Multiply g/cm^3 by 1000: 2.4 x 1000 = 2400 kg/m^3.

18. Q: In a class test, how many significant figures are in the measurement 0.0090 m?
   A: 2 significant figures. Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

19. Q: Two perpendicular forces of 30 N and 40 N act on a machine part. What is the size of their resultant force?
   A: 50 N. Resultant = sqrt(30^2+40^2) = 50 N by Pythagoras.

20. Q: For revision practice, a delivery vehicle travels at 198 km/h on a straight road. What is this speed in m/s?
   A: 55 m/s. Divide by 3.6: 198/3.6 = 55 m/s.

21. Q: For revision practice, a laboratory bench is 350 cm long. What is its length in metres?
   A: 3.5 m. Divide centimetres by 100: 350/100 = 3.5 m.

22. Q: For revision practice, a metal sample has mass 11 kg and volume 0.5 m^3. What is its density?
   A: 22 kg/m^3. Density = m/V = 11/0.5 = 22 kg/m^3.

23. Q: For revision practice, a length whose true value is 140 cm is measured as 143 cm. What is the percentage error?
   A: 2.143 %. Percentage error = 3/140 x 100 = 2.14286%.

24. Q: For revision practice, a liquid has density 2.6 g/cm^3. What is this density in kg/m^3?
   A: 2600 kg/m^3. Multiply g/cm^3 by 1000: 2.6 x 1000 = 2600 kg/m^3.

25. Q: For revision practice, how many significant figures are in the measurement 7.0 m?
   A: 2 significant figures. Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

26. Q: Two perpendicular forces of 33 N and 44 N act on a test mass. What is the size of their resultant force?
   A: 55 N. Resultant = sqrt(33^2+44^2) = 55 N by Pythagoras.

27. Q: A student asks: a delivery vehicle travels at 216 km/h on a straight road. What is this speed in m/s?
   A: 60 m/s. Divide by 3.6: 216/3.6 = 60 m/s.

28. Q: A student asks: a laboratory bench is 375 cm long. What is its length in metres?
   A: 3.75 m. Divide centimetres by 100: 375/100 = 3.75 m.

29. Q: A student asks: a metal sample has mass 12 kg and volume 0.5 m^3. What is its density?
   A: 24 kg/m^3. Density = m/V = 12/0.5 = 24 kg/m^3.

30. Q: A student asks: a length whose true value is 150 cm is measured as 154 cm. What is the percentage error?
   A: 2.667 %. Percentage error = 4/150 x 100 = 2.66667%.

31. Q: A student asks: a liquid has density 2.8 g/cm^3. What is this density in kg/m^3?
   A: 2800 kg/m^3. Multiply g/cm^3 by 1000: 2.8 x 1000 = 2800 kg/m^3.

32. Q: A student asks: how many significant figures are in the measurement 100.00 m?
   A: 5 significant figures. Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

33. Q: Two perpendicular forces of 36 N and 48 N act on a wagon. What is the size of their resultant force?
   A: 60 N. Resultant = sqrt(36^2+48^2) = 60 N by Pythagoras.

34. Q: Try this practice item: a delivery vehicle travels at 234 km/h on a straight road. What is this speed in m/s?
   A: 65 m/s. Divide by 3.6: 234/3.6 = 65 m/s.

35. Q: Try this practice item: a laboratory bench is 400 cm long. What is its length in metres?
   A: 4 m. Divide centimetres by 100: 400/100 = 4 m.

36. Q: Try this practice item: a metal sample has mass 13 kg and volume 0.5 m^3. What is its density?
   A: 26 kg/m^3. Density = m/V = 13/0.5 = 26 kg/m^3.

37. Q: Try this practice item: a length whose true value is 160 cm is measured as 165 cm. What is the percentage error?
   A: 3.125 %. Percentage error = 5/160 x 100 = 3.125%.

38. Q: Try this practice item: a liquid has density 3.0 g/cm^3. What is this density in kg/m^3?
   A: 3000 kg/m^3. Multiply g/cm^3 by 1000: 3.0 x 1000 = 3000 kg/m^3.

39. Q: Try this practice item: how many significant figures are in the measurement 0.0300 m?
   A: 3 significant figures. Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

40. Q: Two perpendicular forces of 39 N and 52 N act on a platform. What is the size of their resultant force?
   A: 65 N. Resultant = sqrt(39^2+52^2) = 65 N by Pythagoras.

### Flashcards: Kinematics

41. Q: Define acceleration.
   A: Acceleration is rate of change of velocity, a = (v-u)/t, in m/s^2.

42. Q: What do slope and area mean on a velocity-time graph?
   A: Slope is acceleration; area under graph is displacement.

43. Q: State the three constant-acceleration equations.
   A: v = u+at; s = ut+(1/2)at^2; v^2 = u^2+2as.

44. Q: In projectile motion, what happens horizontally and vertically?
   A: Horizontal velocity is constant; vertical acceleration is g downward.

45. Q: Difference between distance and displacement?
   A: Distance is total path length; displacement is straight-line change of position with direction.

46. Q: A cyclist covers 88 m in 8 s at steady speed. What is the cyclist's speed?
   A: 11 m/s. Speed = distance/time = 88/8 = 11 m/s.

47. Q: A load speeds up from 9 m/s to 24 m/s in 5 s. What is its acceleration?
   A: 3 m/s^2. a = (v-u)/t = (24-9)/5 = 3 m/s^2.

48. Q: A bus starts at 10 m/s and accelerates at 4 m/s^2 for 5 s. What is its final speed?
   A: 30 m/s. v = u+at = 10+4x5 = 30 m/s.

49. Q: A load starts at 9 m/s, accelerates at 2 m/s^2 for 6 s. How far does it travel?
   A: 90 m. s = ut+(1/2)at^2 = 9x6+0.5x2x6^2 = 90 m.

50. Q: A stone is dropped from rest, g = 10 m/s^2. What is its speed after 9 s, ignoring air resistance?
   A: 90 m/s. v = gt = 10x9 = 90 m/s.

51. Q: Sample 8: a ball is dropped from rest for 4 s, g = 10 m/s^2. How far does it fall?
   A: 80 m. Distance = (1/2)gt^2 = 0.5x10x4^2 = 80 m.

52. Q: A projectile is launched with vertical component 45 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A: 101.2 m. Height = u_y^2/(2g) = 45^2/20 = 101.25 m.

53. Q: A projectile is launched at 24 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A: 57.6 m. Range = u^2 sin90/g = 24^2/10 = 57.6 m.

54. Q: Two trains approach each other at 13 m/s and 6 m/s. What is their relative speed of approach?
   A: 19 m/s. Approaching speeds add: 13+6 = 19 m/s.

55. Q: In a class test, a cyclist covers 60 m in 5 s at steady speed. What is the cyclist's speed?
   A: 12 m/s. Speed = distance/time = 60/5 = 12 m/s.

56. Q: A machine part speeds up from 10 m/s to 34 m/s in 6 s. What is its acceleration?
   A: 4 m/s^2. a = (v-u)/t = (34-10)/6 = 4 m/s^2.

57. Q: In a class test, a bus starts at 11 m/s and accelerates at 1 m/s^2 for 5 s. What is its final speed?
   A: 16 m/s. v = u+at = 11+1x5 = 16 m/s.

58. Q: A machine part starts at 10 m/s, accelerates at 2 m/s^2 for 3 s. How far does it travel?
   A: 39 m. s = ut+(1/2)at^2 = 10x3+0.5x2x3^2 = 39 m.

59. Q: In a class test, a stone is dropped from rest, g = 10 m/s^2. What is its speed after 10 s, ignoring air resistance?
   A: 100 m/s. v = gt = 10x10 = 100 m/s.

60. Q: In a class test, sample 9: a ball is dropped from rest for 5 s, g = 10 m/s^2. How far does it fall?
   A: 125 m. Distance = (1/2)gt^2 = 0.5x10x5^2 = 125 m.

61. Q: In a class test, a projectile is launched with vertical component 50 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A: 125 m. Height = u_y^2/(2g) = 50^2/20 = 125 m.

62. Q: In a class test, a projectile is launched at 26 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A: 67.6 m. Range = u^2 sin90/g = 26^2/10 = 67.6 m.

63. Q: In a class test, two trains approach each other at 14 m/s and 7 m/s. What is their relative speed of approach?
   A: 21 m/s. Approaching speeds add: 14+7 = 21 m/s.

64. Q: For revision practice, a cyclist covers 78 m in 6 s at steady speed. What is the cyclist's speed?
   A: 13 m/s. Speed = distance/time = 78/6 = 13 m/s.

65. Q: A test mass speeds up from 11 m/s to 19 m/s in 4 s. What is its acceleration?
   A: 2 m/s^2. a = (v-u)/t = (19-11)/4 = 2 m/s^2.

66. Q: For revision practice, a bus starts at 12 m/s and accelerates at 2 m/s^2 for 5 s. What is its final speed?
   A: 22 m/s. v = u+at = 12+2x5 = 22 m/s.

67. Q: A test mass starts at 11 m/s, accelerates at 2 m/s^2 for 4 s. How far does it travel?
   A: 60 m. s = ut+(1/2)at^2 = 11x4+0.5x2x4^2 = 60 m.

68. Q: For revision practice, a stone is dropped from rest, g = 10 m/s^2. What is its speed after 11 s, ignoring air resistance?
   A: 110 m/s. v = gt = 10x11 = 110 m/s.

69. Q: For revision practice, sample 10: a ball is dropped from rest for 6 s, g = 10 m/s^2. How far does it fall?
   A: 180 m. Distance = (1/2)gt^2 = 0.5x10x6^2 = 180 m.

70. Q: For revision practice, a projectile is launched with vertical component 55 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A: 151.2 m. Height = u_y^2/(2g) = 55^2/20 = 151.25 m.

71. Q: For revision practice, a projectile is launched at 28 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A: 78.4 m. Range = u^2 sin90/g = 28^2/10 = 78.4 m.

72. Q: For revision practice, two trains approach each other at 15 m/s and 8 m/s. What is their relative speed of approach?
   A: 23 m/s. Approaching speeds add: 15+8 = 23 m/s.

73. Q: A student asks: a cyclist covers 98 m in 7 s at steady speed. What is the cyclist's speed?
   A: 14 m/s. Speed = distance/time = 98/7 = 14 m/s.

74. Q: A wagon speeds up from 12 m/s to 27 m/s in 5 s. What is its acceleration?
   A: 3 m/s^2. a = (v-u)/t = (27-12)/5 = 3 m/s^2.

75. Q: A student asks: a bus starts at 13 m/s and accelerates at 3 m/s^2 for 5 s. What is its final speed?
   A: 28 m/s. v = u+at = 13+3x5 = 28 m/s.

76. Q: A wagon starts at 12 m/s, accelerates at 2 m/s^2 for 5 s. How far does it travel?
   A: 85 m. s = ut+(1/2)at^2 = 12x5+0.5x2x5^2 = 85 m.

77. Q: A student asks: a stone is dropped from rest, g = 10 m/s^2. What is its speed after 12 s, ignoring air resistance?
   A: 120 m/s. v = gt = 10x12 = 120 m/s.

78. Q: A student asks: sample 11: a ball is dropped from rest for 2 s, g = 10 m/s^2. How far does it fall?
   A: 20 m. Distance = (1/2)gt^2 = 0.5x10x2^2 = 20 m.

79. Q: A student asks: a projectile is launched with vertical component 60 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A: 180 m. Height = u_y^2/(2g) = 60^2/20 = 180 m.

80. Q: A student asks: a projectile is launched at 30 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A: 90 m. Range = u^2 sin90/g = 30^2/10 = 90 m.

81. Q: A student asks: two trains approach each other at 16 m/s and 4 m/s. What is their relative speed of approach?
   A: 20 m/s. Approaching speeds add: 16+4 = 20 m/s.

82. Q: Try this practice item: a cyclist covers 120 m in 8 s at steady speed. What is the cyclist's speed?
   A: 15 m/s. Speed = distance/time = 120/8 = 15 m/s.

83. Q: A platform speeds up from 13 m/s to 37 m/s in 6 s. What is its acceleration?
   A: 4 m/s^2. a = (v-u)/t = (37-13)/6 = 4 m/s^2.

84. Q: Try this practice item: a bus starts at 14 m/s and accelerates at 4 m/s^2 for 5 s. What is its final speed?
   A: 34 m/s. v = u+at = 14+4x5 = 34 m/s.

85. Q: A platform starts at 13 m/s, accelerates at 2 m/s^2 for 6 s. How far does it travel?
   A: 114 m. s = ut+(1/2)at^2 = 13x6+0.5x2x6^2 = 114 m.

86. Q: Try this practice item: a stone is dropped from rest, g = 10 m/s^2. What is its speed after 13 s, ignoring air resistance?
   A: 130 m/s. v = gt = 10x13 = 130 m/s.

87. Q: Try this practice item: sample 12: a ball is dropped from rest for 3 s, g = 10 m/s^2. How far does it fall?
   A: 45 m. Distance = (1/2)gt^2 = 0.5x10x3^2 = 45 m.

88. Q: Try this practice item: a projectile is launched with vertical component 65 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A: 211.2 m. Height = u_y^2/(2g) = 65^2/20 = 211.25 m.

89. Q: Try this practice item: a projectile is launched at 32 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A: 102.4 m. Range = u^2 sin90/g = 32^2/10 = 102.4 m.

90. Q: Try this practice item: two trains approach each other at 17 m/s and 5 m/s. What is their relative speed of approach?
   A: 22 m/s. Approaching speeds add: 17+5 = 22 m/s.

### Flashcards: Dynamics and Newton's Laws

91. Q: State Newton's second law.
   A: Net force equals mass times acceleration, F = ma, in direction of acceleration.

92. Q: State Newton's third law.
   A: Every action force has an equal and opposite reaction force on a different object.

93. Q: What is inertia?
   A: Resistance of an object to change in its velocity; larger mass means larger inertia.

94. Q: How is weight calculated?
   A: Weight W = mg, in newtons, acting downward.

95. Q: What is centripetal force?
   A: Net force toward centre of circular path, mv^2/r, keeping object moving in circle.

96. Q: What net force accelerates a 9 kg load at 6 m/s^2?
   A: 54 N. F = ma = 9x6 = 54 N.

97. Q: What is the weight of a 17 kg machine on Earth, taking g = 10 m/s^2?
   A: 170 N. Weight = mg = 17x10 = 170 N.

98. Q: A 5 kg load is pushed with 100 N against 10 N friction. What is its acceleration?
   A: 18 m/s^2. Net force = 100-10 = 90 N; a = 90/5 = 18 m/s^2.

99. Q: A 12 kg box slides on a floor with kinetic friction coefficient 0.5, g = 10 m/s^2. What is friction force?
   A: 60 N. Friction = mu mg = 0.5x12x10 = 60 N.

100. Q: A 9 kg block rests on a 60 degree incline, g = 10 m/s^2. What is normal force, using cos60 = 0.5?
   A: 45 N. N = mg cos(theta) = 9x10x0.5 = 45 N.

101. Q: A 10 kg sledge is on a 60 degree slope, g = 10 m/s^2. What is weight component down slope, using sin60 = 0.866?
   A: 86.6 N. Component = mg sin(theta) = 10x10x0.866 = 86.6 N.

102. Q: Masses 4 kg and 6 kg hang over a light frictionless pulley, g = 10 m/s^2. What is acceleration size?
   A: 2 m/s^2. a = (m2-m1)g/(m1+m2) = (6-4)x10/10 = 2 m/s^2.

103. Q: A spring of constant 450 N/m is stretched by 0.2 m. What force does it exert?
   A: 90 N. F = kx = 450x0.2 = 90 N.

104. Q: A rider moves in a circle of radius 5 m at 24 m/s. What is centripetal acceleration?
   A: 115.2 m/s^2. a = v^2/r = 24^2/5 = 115.2 m/s^2 toward centre.

105. Q: A 4 kg mass moves in a circle radius 4 m at 20 m/s. What net centripetal force is needed?
   A: 400 N. F = mv^2/r = 4x20^2/4 = 400 N.

106. Q: What net force accelerates a 10 kg machine part at 3 m/s^2?
   A: 30 N. F = ma = 10x3 = 30 N.

107. Q: In a class test, what is the weight of a 19 kg machine on Earth, taking g = 10 m/s^2?
   A: 190 N. Weight = mg = 19x10 = 190 N.

108. Q: A 2 kg machine part is pushed with 110 N against 10 N friction. What is its acceleration?
   A: 50 m/s^2. Net force = 110-10 = 100 N; a = 100/2 = 50 m/s^2.

109. Q: In a class test, a 13 kg box slides on a floor with kinetic friction coefficient 0.2, g = 10 m/s^2. What is friction force?
   A: 26 N. Friction = mu mg = 0.2x13x10 = 26 N.

110. Q: In a class test, a 10 kg block rests on a 30 degree incline, g = 10 m/s^2. What is normal force, using cos30 = 0.866?
   A: 86.6 N. N = mg cos(theta) = 10x10x0.866 = 86.6 N.

111. Q: In a class test, a 11 kg sledge is on a 30 degree slope, g = 10 m/s^2. What is weight component down slope, using sin30 = 0.5?
   A: 55 N. Component = mg sin(theta) = 11x10x0.5 = 55 N.

112. Q: In a class test, masses 6 kg and 10 kg hang over a light frictionless pulley, g = 10 m/s^2. What is acceleration size?
   A: 2.5 m/s^2. a = (m2-m1)g/(m1+m2) = (10-6)x10/16 = 2.5 m/s^2.

113. Q: In a class test, a spring of constant 500 N/m is stretched by 0.2 m. What force does it exert?
   A: 100 N. F = kx = 500x0.2 = 100 N.

114. Q: In a class test, a rider moves in a circle of radius 5 m at 26 m/s. What is centripetal acceleration?
   A: 135.2 m/s^2. a = v^2/r = 26^2/5 = 135.2 m/s^2 toward centre.

115. Q: In a class test, a 1 kg mass moves in a circle radius 4 m at 22 m/s. What net centripetal force is needed?
   A: 121 N. F = mv^2/r = 1x22^2/4 = 121 N.

116. Q: What net force accelerates a 11 kg test mass at 4 m/s^2?
   A: 44 N. F = ma = 11x4 = 44 N.

117. Q: For revision practice, what is the weight of a 21 kg machine on Earth, taking g = 10 m/s^2?
   A: 210 N. Weight = mg = 21x10 = 210 N.

118. Q: A 3 kg test mass is pushed with 120 N against 10 N friction. What is its acceleration?
   A: 36.67 m/s^2. Net force = 120-10 = 110 N; a = 110/3 = 36.6667 m/s^2.

119. Q: For revision practice, a 14 kg box slides on a floor with kinetic friction coefficient 0.3, g = 10 m/s^2. What is friction force?
   A: 42 N. Friction = mu mg = 0.3x14x10 = 42 N.

120. Q: For revision practice, a 11 kg block rests on a 60 degree incline, g = 10 m/s^2. What is normal force, using cos60 = 0.5?
   A: 55 N. N = mg cos(theta) = 11x10x0.5 = 55 N.

121. Q: For revision practice, a 12 kg sledge is on a 60 degree slope, g = 10 m/s^2. What is weight component down slope, using sin60 = 0.866?
   A: 103.9 N. Component = mg sin(theta) = 12x10x0.866 = 103.92 N.

122. Q: For revision practice, masses 2 kg and 4 kg hang over a light frictionless pulley, g = 10 m/s^2. What is acceleration size?
   A: 3.333 m/s^2. a = (m2-m1)g/(m1+m2) = (4-2)x10/6 = 3.33333 m/s^2.

123. Q: For revision practice, a spring of constant 550 N/m is stretched by 0.2 m. What force does it exert?
   A: 110 N. F = kx = 550x0.2 = 110 N.

124. Q: For revision practice, a rider moves in a circle of radius 5 m at 28 m/s. What is centripetal acceleration?
   A: 156.8 m/s^2. a = v^2/r = 28^2/5 = 156.8 m/s^2 toward centre.

125. Q: For revision practice, a 2 kg mass moves in a circle radius 4 m at 24 m/s. What net centripetal force is needed?
   A: 288 N. F = mv^2/r = 2x24^2/4 = 288 N.

126. Q: What net force accelerates a 12 kg wagon at 5 m/s^2?
   A: 60 N. F = ma = 12x5 = 60 N.

127. Q: A student asks: what is the weight of a 23 kg machine on Earth, taking g = 10 m/s^2?
   A: 230 N. Weight = mg = 23x10 = 230 N.

128. Q: A 4 kg wagon is pushed with 130 N against 10 N friction. What is its acceleration?
   A: 30 m/s^2. Net force = 130-10 = 120 N; a = 120/4 = 30 m/s^2.

129. Q: A student asks: a 15 kg box slides on a floor with kinetic friction coefficient 0.4, g = 10 m/s^2. What is friction force?
   A: 60 N. Friction = mu mg = 0.4x15x10 = 60 N.

130. Q: A student asks: a 12 kg block rests on a 30 degree incline, g = 10 m/s^2. What is normal force, using cos30 = 0.866?
   A: 103.9 N. N = mg cos(theta) = 12x10x0.866 = 103.92 N.

131. Q: A student asks: a 13 kg sledge is on a 30 degree slope, g = 10 m/s^2. What is weight component down slope, using sin30 = 0.5?
   A: 65 N. Component = mg sin(theta) = 13x10x0.5 = 65 N.

132. Q: A student asks: masses 4 kg and 10 kg hang over a light frictionless pulley, g = 10 m/s^2. What is acceleration size?
   A: 4.286 m/s^2. a = (m2-m1)g/(m1+m2) = (10-4)x10/14 = 4.28571 m/s^2.

133. Q: A student asks: a spring of constant 600 N/m is stretched by 0.2 m. What force does it exert?
   A: 120 N. F = kx = 600x0.2 = 120 N.

134. Q: A student asks: a rider moves in a circle of radius 5 m at 30 m/s. What is centripetal acceleration?
   A: 180 m/s^2. a = v^2/r = 30^2/5 = 180 m/s^2 toward centre.

135. Q: A student asks: a 3 kg mass moves in a circle radius 4 m at 26 m/s. What net centripetal force is needed?
   A: 507 N. F = mv^2/r = 3x26^2/4 = 507 N.

136. Q: What net force accelerates a 13 kg platform at 6 m/s^2?
   A: 78 N. F = ma = 13x6 = 78 N.

137. Q: Try this practice item: what is the weight of a 25 kg machine on Earth, taking g = 10 m/s^2?
   A: 250 N. Weight = mg = 25x10 = 250 N.

138. Q: A 5 kg platform is pushed with 140 N against 10 N friction. What is its acceleration?
   A: 26 m/s^2. Net force = 140-10 = 130 N; a = 130/5 = 26 m/s^2.

139. Q: Try this practice item: a 16 kg box slides on a floor with kinetic friction coefficient 0.5, g = 10 m/s^2. What is friction force?
   A: 80 N. Friction = mu mg = 0.5x16x10 = 80 N.

140. Q: Try this practice item: a 13 kg block rests on a 60 degree incline, g = 10 m/s^2. What is normal force, using cos60 = 0.5?
   A: 65 N. N = mg cos(theta) = 13x10x0.5 = 65 N.

141. Q: Try this practice item: a 14 kg sledge is on a 60 degree slope, g = 10 m/s^2. What is weight component down slope, using sin60 = 0.866?
   A: 121.2 N. Component = mg sin(theta) = 14x10x0.866 = 121.24 N.

142. Q: Try this practice item: masses 6 kg and 8 kg hang over a light frictionless pulley, g = 10 m/s^2. What is acceleration size?
   A: 1.429 m/s^2. a = (m2-m1)g/(m1+m2) = (8-6)x10/14 = 1.42857 m/s^2.

143. Q: Try this practice item: a spring of constant 650 N/m is stretched by 0.2 m. What force does it exert?
   A: 130 N. F = kx = 650x0.2 = 130 N.

144. Q: Try this practice item: a rider moves in a circle of radius 5 m at 32 m/s. What is centripetal acceleration?
   A: 204.8 m/s^2. a = v^2/r = 32^2/5 = 204.8 m/s^2 toward centre.

145. Q: Try this practice item: a 4 kg mass moves in a circle radius 4 m at 28 m/s. What net centripetal force is needed?
   A: 784 N. F = mv^2/r = 4x28^2/4 = 784 N.

### Flashcards: Work, Energy and Power

146. Q: Define work done by a constant force.
   A: W = Fs cos(theta), where theta is angle between force and displacement, in joules.

147. Q: State kinetic and gravitational potential energy formulas.
   A: KE = (1/2)mv^2; GPE = mgh near Earth's surface.

148. Q: Define power and give its unit.
   A: Power is rate of doing work, P = W/t, measured in watts.

149. Q: When is mechanical energy conserved?
   A: When only gravity or spring forces do work and friction is negligible.

150. Q: Define efficiency.
   A: Efficiency = useful energy output / total energy input x 100%.

151. Q: A force of 90 N pulls a load 10 m at 60 degrees to displacement. How much work is done?
   A: 450 J. W = Fs cos60 = 90x10x0.5 = 450 J.

152. Q: What is kinetic energy of a 5 kg ball moving at 18 m/s?
   A: 810 J. KE = (1/2)mv^2 = 0.5x5x18^2 = 810 J.

153. Q: A 9 kg load is lifted 5 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A: 450 J. GPE = mgh = 9x10x5 = 450 J.

154. Q: A motor does 2700 J of work in 6 s. What is its power?
   A: 450 W. P = W/t = 2700/6 = 450 W.

155. Q: An engine exerts 225 N while moving at 6 m/s in force direction. What power does it deliver?
   A: 1350 W. P = Fv = 225x6 = 1350 W.

156. Q: A machine receives 900 J and gives 810 J useful output. What is its efficiency?
   A: 90 %. Efficiency = 810/900 x 100 = 90%.

157. Q: A 8 kg object falls 80 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A: 40 m/s. mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x80) = 40 m/s.

158. Q: A force of 100 N pulls a machine part 11 m at 60 degrees to displacement. How much work is done?
   A: 550 J. W = Fs cos60 = 100x11x0.5 = 550 J.

159. Q: In a class test, what is kinetic energy of a 2 kg ball moving at 20 m/s?
   A: 400 J. KE = (1/2)mv^2 = 0.5x2x20^2 = 400 J.

160. Q: In a class test, a 10 kg load is lifted 6 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A: 600 J. GPE = mgh = 10x10x6 = 600 J.

161. Q: In a class test, a motor does 3000 J of work in 3 s. What is its power?
   A: 1000 W. P = W/t = 3000/3 = 1000 W.

162. Q: In a class test, an engine exerts 250 N while moving at 7 m/s in force direction. What power does it deliver?
   A: 1750 W. P = Fv = 250x7 = 1750 W.

163. Q: In a class test, a machine receives 1000 J and gives 600 J useful output. What is its efficiency?
   A: 60 %. Efficiency = 600/1000 x 100 = 60%.

164. Q: In a class test, a 9 kg object falls 5 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A: 10 m/s. mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x5) = 10 m/s.

165. Q: A force of 110 N pulls a test mass 12 m at 60 degrees to displacement. How much work is done?
   A: 660 J. W = Fs cos60 = 110x12x0.5 = 660 J.

166. Q: For revision practice, what is kinetic energy of a 3 kg ball moving at 22 m/s?
   A: 726 J. KE = (1/2)mv^2 = 0.5x3x22^2 = 726 J.

167. Q: For revision practice, a 11 kg load is lifted 7 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A: 770 J. GPE = mgh = 11x10x7 = 770 J.

168. Q: For revision practice, a motor does 3300 J of work in 4 s. What is its power?
   A: 825 W. P = W/t = 3300/4 = 825 W.

169. Q: For revision practice, an engine exerts 275 N while moving at 8 m/s in force direction. What power does it deliver?
   A: 2200 W. P = Fv = 275x8 = 2200 W.

170. Q: For revision practice, a machine receives 1100 J and gives 770 J useful output. What is its efficiency?
   A: 70 %. Efficiency = 770/1100 x 100 = 70%.

171. Q: For revision practice, a 10 kg object falls 20 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A: 20 m/s. mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x20) = 20 m/s.

172. Q: A force of 120 N pulls a wagon 13 m at 60 degrees to displacement. How much work is done?
   A: 780 J. W = Fs cos60 = 120x13x0.5 = 780 J.

173. Q: A student asks: what is kinetic energy of a 4 kg ball moving at 24 m/s?
   A: 1152 J. KE = (1/2)mv^2 = 0.5x4x24^2 = 1152 J.

174. Q: A student asks: a 12 kg load is lifted 3 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A: 360 J. GPE = mgh = 12x10x3 = 360 J.

175. Q: A student asks: a motor does 3600 J of work in 5 s. What is its power?
   A: 720 W. P = W/t = 3600/5 = 720 W.

176. Q: A student asks: an engine exerts 300 N while moving at 4 m/s in force direction. What power does it deliver?
   A: 1200 W. P = Fv = 300x4 = 1200 W.

177. Q: A student asks: a machine receives 1200 J and gives 960 J useful output. What is its efficiency?
   A: 80 %. Efficiency = 960/1200 x 100 = 80%.

178. Q: A student asks: a 11 kg object falls 45 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A: 30 m/s. mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x45) = 30 m/s.

179. Q: A force of 130 N pulls a platform 14 m at 60 degrees to displacement. How much work is done?
   A: 910 J. W = Fs cos60 = 130x14x0.5 = 910 J.

180. Q: Try this practice item: what is kinetic energy of a 5 kg ball moving at 26 m/s?
   A: 1690 J. KE = (1/2)mv^2 = 0.5x5x26^2 = 1690 J.

181. Q: Try this practice item: a 13 kg load is lifted 4 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A: 520 J. GPE = mgh = 13x10x4 = 520 J.

182. Q: Try this practice item: a motor does 3900 J of work in 6 s. What is its power?
   A: 650 W. P = W/t = 3900/6 = 650 W.

183. Q: Try this practice item: an engine exerts 325 N while moving at 5 m/s in force direction. What power does it deliver?
   A: 1625 W. P = Fv = 325x5 = 1625 W.

184. Q: Try this practice item: a machine receives 1300 J and gives 1170 J useful output. What is its efficiency?
   A: 90 %. Efficiency = 1170/1300 x 100 = 90%.

185. Q: Try this practice item: a 12 kg object falls 80 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A: 40 m/s. mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x80) = 40 m/s.

### Flashcards: Momentum

186. Q: Define momentum and its unit.
   A: Momentum p = mv, measured in kg m/s, in direction of velocity.

187. Q: What is impulse?
   A: Impulse = force x time = change in momentum.

188. Q: In engineering physics, when is total momentum conserved?
   A: When net external impulse on the system is negligible.

189. Q: Difference between elastic and inelastic collisions?
   A: Elastic: KE and momentum conserved. Inelastic: momentum conserved, KE not; perfectly inelastic objects stick.

190. Q: In engineering physics, why do airbags reduce injury?
   A: They increase stopping time, so average force for same momentum change is smaller.

191. Q: What is momentum of a 9 kg load moving at 5 m/s?
   A: 45 kg m/s. p = mv = 9x5 = 45 kg m/s.

192. Q: A force of 90 N acts on a ball for 0.5 s. What impulse is given?
   A: 45 N s. Impulse = Ft = 90x0.5 = 45 N s.

193. Q: A 3 kg trolley speeds up from 9 m/s to 14 m/s in same direction. What is its momentum change size?
   A: 15 kg m/s. Delta p = m(v-u) = 3x5 = 15 kg m/s.

194. Q: A 6 kg trolley at 12 m/s sticks to a 2 kg trolley moving at -3 m/s. What is common velocity?
   A: 8.25 m/s. Momentum conserved: v = (6x12+2x-3)/8 = 8.25 m/s.

195. Q: A 2 kg projectile leaves a stationary 45 kg launcher at 90 m/s. What is launcher recoil speed?
   A: 4 m/s. Zero total momentum: recoil = 2x90/45 = 4 m/s opposite direction.

196. Q: A 3 kg ball at 17 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A: 13 m/s. Momentum: 3x17 = 3x4+3v2, so v2 = 13 m/s.

197. Q: What is momentum of a 10 kg machine part moving at 6 m/s?
   A: 60 kg m/s. p = mv = 10x6 = 60 kg m/s.

198. Q: In a class test, a force of 100 N acts on a ball for 0.5 s. What impulse is given?
   A: 50 N s. Impulse = Ft = 100x0.5 = 50 N s.

199. Q: In a class test, a 4 kg trolley speeds up from 10 m/s to 15 m/s in same direction. What is its momentum change size?
   A: 20 kg m/s. Delta p = m(v-u) = 4x5 = 20 kg m/s.

200. Q: In a class test, a 9 kg trolley at 6 m/s sticks to a 3 kg trolley moving at -4 m/s. What is common velocity?
   A: 3.5 m/s. Momentum conserved: v = (9x6+3x-4)/12 = 3.5 m/s.

201. Q: In a class test, a 2 kg projectile leaves a stationary 50 kg launcher at 125 m/s. What is launcher recoil speed?
   A: 5 m/s. Zero total momentum: recoil = 2x125/50 = 5 m/s opposite direction.

202. Q: In a class test, a 4 kg ball at 18 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A: 18.67 m/s. Momentum: 4x18 = 4x4+3v2, so v2 = 18.6667 m/s.

203. Q: What is momentum of a 11 kg test mass moving at 7 m/s?
   A: 77 kg m/s. p = mv = 11x7 = 77 kg m/s.

204. Q: For revision practice, a force of 110 N acts on a ball for 0.5 s. What impulse is given?
   A: 55 N s. Impulse = Ft = 110x0.5 = 55 N s.

205. Q: For revision practice, a 2 kg trolley speeds up from 11 m/s to 16 m/s in same direction. What is its momentum change size?
   A: 10 kg m/s. Delta p = m(v-u) = 2x5 = 10 kg m/s.

206. Q: For revision practice, a 9 kg trolley at 8 m/s sticks to a 3 kg trolley moving at -2 m/s. What is common velocity?
   A: 5.5 m/s. Momentum conserved: v = (9x8+3x-2)/12 = 5.5 m/s.

207. Q: For revision practice, a 2 kg projectile leaves a stationary 55 kg launcher at 165 m/s. What is launcher recoil speed?
   A: 6 m/s. Zero total momentum: recoil = 2x165/55 = 6 m/s opposite direction.

208. Q: For revision practice, a 2 kg ball at 19 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A: 10 m/s. Momentum: 2x19 = 2x4+3v2, so v2 = 10 m/s.

209. Q: What is momentum of a 12 kg wagon moving at 3 m/s?
   A: 36 kg m/s. p = mv = 12x3 = 36 kg m/s.

210. Q: A student asks: a force of 120 N acts on a ball for 0.5 s. What impulse is given?
   A: 60 N s. Impulse = Ft = 120x0.5 = 60 N s.

211. Q: A student asks: a 3 kg trolley speeds up from 12 m/s to 17 m/s in same direction. What is its momentum change size?
   A: 15 kg m/s. Delta p = m(v-u) = 3x5 = 15 kg m/s.

212. Q: A student asks: a 9 kg trolley at 10 m/s sticks to a 3 kg trolley moving at -3 m/s. What is common velocity?
   A: 6.75 m/s. Momentum conserved: v = (9x10+3x-3)/12 = 6.75 m/s.

213. Q: A student asks: a 2 kg projectile leaves a stationary 60 kg launcher at 60 m/s. What is launcher recoil speed?
   A: 2 m/s. Zero total momentum: recoil = 2x60/60 = 2 m/s opposite direction.

214. Q: A student asks: a 3 kg ball at 20 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A: 16 m/s. Momentum: 3x20 = 3x4+3v2, so v2 = 16 m/s.

215. Q: What is momentum of a 13 kg platform moving at 4 m/s?
   A: 52 kg m/s. p = mv = 13x4 = 52 kg m/s.

216. Q: Try this practice item: a force of 130 N acts on a ball for 0.5 s. What impulse is given?
   A: 65 N s. Impulse = Ft = 130x0.5 = 65 N s.

217. Q: Try this practice item: a 4 kg trolley speeds up from 13 m/s to 18 m/s in same direction. What is its momentum change size?
   A: 20 kg m/s. Delta p = m(v-u) = 4x5 = 20 kg m/s.

218. Q: Try this practice item: a 9 kg trolley at 12 m/s sticks to a 3 kg trolley moving at -4 m/s. What is common velocity?
   A: 8 m/s. Momentum conserved: v = (9x12+3x-4)/12 = 8 m/s.

219. Q: Try this practice item: a 2 kg projectile leaves a stationary 65 kg launcher at 97 m/s. What is launcher recoil speed?
   A: 3 m/s. Zero total momentum: recoil = 2x97/65 = 3 m/s opposite direction.

220. Q: Try this practice item: a 4 kg ball at 21 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A: 22.67 m/s. Momentum: 4x21 = 4x4+3v2, so v2 = 22.6667 m/s.

### Flashcards: Rotational Motion

221. Q: Define torque.
   A: Torque tau = Fr sin(theta), turning effect of force, in newton metres.

222. Q: What is moment of inertia?
   A: Resistance to angular acceleration, depending on mass and its distribution about axis.

223. Q: State rotational Newton's second law.
   A: Net torque = moment of inertia x angular acceleration, tau = I alpha.

224. Q: In engineering physics, when is angular momentum conserved?
   A: When net external torque is zero; L = I omega stays constant.

225. Q: Condition for rolling without slipping?
   A: v = r omega for centre speed and a = r alpha.

226. Q: A force of 45 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A: 22.5 N m. Torque = Fr = 45x0.5 = 22.5 N m.

227. Q: A point on a wheel rim radius 2 m moves at 20 m/s. What is angular velocity?
   A: 10 rad/s. omega = v/r = 20/2 = 10 rad/s.

228. Q: A shaft rotates at 9 revolutions per second. What is angular velocity, using pi = 3.14?
   A: 56.52 rad/s. omega = 2 pi f = 2x3.14x9 = 56.52 rad/s.

229. Q: A flywheel has moment of inertia 5 kg m^2 and angular velocity 18 rad/s. What is rotational kinetic energy?
   A: 810 J. E = (1/2)I omega^2 = 0.5x5x18^2 = 810 J.

230. Q: A solid disc mass 18 kg radius 1 m rotates about centre. What is its moment of inertia?
   A: 9 kg m^2. I = (1/2)MR^2 = 0.5x18x1^2 = 9 kg m^2.

231. Q: A wheel angular velocity rises from 9 rad/s to 21 rad/s in 3 s. What is angular acceleration?
   A: 4 rad/s^2. alpha = (21-9)/3 = 4 rad/s^2.

232. Q: What net torque gives a rotor of moment of inertia 10 kg m^2 angular acceleration 5 rad/s^2?
   A: 50 N m. tau = I alpha = 10x5 = 50 N m.

233. Q: A point 0.5 m from axis has angular acceleration 20 rad/s^2. What is tangential acceleration?
   A: 10 m/s^2. a_t = r alpha = 0.5x20 = 10 m/s^2.

234. Q: Hard item: a solid cylinder mass 9 kg radius 0.25 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A: 3.333 m/s^2. For this shape a = 0.667 g sin30 = 0.667x10x0.5 = 3.33333 m/s^2.

235. Q: In a class test, a force of 50 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A: 25 N m. Torque = Fr = 50x0.5 = 25 N m.

236. Q: In a class test, a point on a wheel rim radius 2 m moves at 22 m/s. What is angular velocity?
   A: 11 rad/s. omega = v/r = 22/2 = 11 rad/s.

237. Q: In a class test, a shaft rotates at 10 revolutions per second. What is angular velocity, using pi = 3.14?
   A: 62.8 rad/s. omega = 2 pi f = 2x3.14x10 = 62.8 rad/s.

238. Q: In a class test, a flywheel has moment of inertia 2 kg m^2 and angular velocity 20 rad/s. What is rotational kinetic energy?
   A: 400 J. E = (1/2)I omega^2 = 0.5x2x20^2 = 400 J.

239. Q: In a class test, a solid disc mass 20 kg radius 1 m rotates about centre. What is its moment of inertia?
   A: 10 kg m^2. I = (1/2)MR^2 = 0.5x20x1^2 = 10 kg m^2.

240. Q: In a class test, a wheel angular velocity rises from 10 rad/s to 22 rad/s in 3 s. What is angular acceleration?
   A: 4 rad/s^2. alpha = (22-10)/3 = 4 rad/s^2.

241. Q: In a class test, what net torque gives a rotor of moment of inertia 11 kg m^2 angular acceleration 2 rad/s^2?
   A: 22 N m. tau = I alpha = 11x2 = 22 N m.

242. Q: In a class test, a point 0.5 m from axis has angular acceleration 22 rad/s^2. What is tangential acceleration?
   A: 11 m/s^2. a_t = r alpha = 0.5x22 = 11 m/s^2.

243. Q: Hard item: a solid cylinder mass 10 kg radius 0.30 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A: 3.333 m/s^2. For this shape a = 0.667 g sin30 = 0.667x10x0.5 = 3.33333 m/s^2.

244. Q: For revision practice, a force of 55 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A: 27.5 N m. Torque = Fr = 55x0.5 = 27.5 N m.

245. Q: For revision practice, a point on a wheel rim radius 2 m moves at 24 m/s. What is angular velocity?
   A: 12 rad/s. omega = v/r = 24/2 = 12 rad/s.

246. Q: For revision practice, a shaft rotates at 11 revolutions per second. What is angular velocity, using pi = 3.14?
   A: 69.08 rad/s. omega = 2 pi f = 2x3.14x11 = 69.08 rad/s.

247. Q: For revision practice, a flywheel has moment of inertia 3 kg m^2 and angular velocity 22 rad/s. What is rotational kinetic energy?
   A: 726 J. E = (1/2)I omega^2 = 0.5x3x22^2 = 726 J.

248. Q: For revision practice, a solid disc mass 22 kg radius 1 m rotates about centre. What is its moment of inertia?
   A: 11 kg m^2. I = (1/2)MR^2 = 0.5x22x1^2 = 11 kg m^2.

249. Q: For revision practice, a wheel angular velocity rises from 11 rad/s to 23 rad/s in 3 s. What is angular acceleration?
   A: 4 rad/s^2. alpha = (23-11)/3 = 4 rad/s^2.

250. Q: For revision practice, what net torque gives a rotor of moment of inertia 12 kg m^2 angular acceleration 3 rad/s^2?
   A: 36 N m. tau = I alpha = 12x3 = 36 N m.

251. Q: For revision practice, a point 0.5 m from axis has angular acceleration 24 rad/s^2. What is tangential acceleration?
   A: 12 m/s^2. a_t = r alpha = 0.5x24 = 12 m/s^2.

252. Q: Hard item: a solid sphere mass 11 kg radius 0.20 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A: 3.571 m/s^2. For this shape a = 0.714 g sin30 = 0.714x10x0.5 = 3.57143 m/s^2.

253. Q: A student asks: a force of 60 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A: 30 N m. Torque = Fr = 60x0.5 = 30 N m.

254. Q: A student asks: a point on a wheel rim radius 2 m moves at 26 m/s. What is angular velocity?
   A: 13 rad/s. omega = v/r = 26/2 = 13 rad/s.

255. Q: A student asks: a shaft rotates at 12 revolutions per second. What is angular velocity, using pi = 3.14?
   A: 75.36 rad/s. omega = 2 pi f = 2x3.14x12 = 75.36 rad/s.

256. Q: A student asks: a flywheel has moment of inertia 4 kg m^2 and angular velocity 24 rad/s. What is rotational kinetic energy?
   A: 1152 J. E = (1/2)I omega^2 = 0.5x4x24^2 = 1152 J.

257. Q: A student asks: a solid disc mass 24 kg radius 1 m rotates about centre. What is its moment of inertia?
   A: 12 kg m^2. I = (1/2)MR^2 = 0.5x24x1^2 = 12 kg m^2.

258. Q: A student asks: a wheel angular velocity rises from 12 rad/s to 24 rad/s in 3 s. What is angular acceleration?
   A: 4 rad/s^2. alpha = (24-12)/3 = 4 rad/s^2.

259. Q: A student asks: what net torque gives a rotor of moment of inertia 13 kg m^2 angular acceleration 4 rad/s^2?
   A: 52 N m. tau = I alpha = 13x4 = 52 N m.

260. Q: A student asks: a point 0.5 m from axis has angular acceleration 26 rad/s^2. What is tangential acceleration?
   A: 13 m/s^2. a_t = r alpha = 0.5x26 = 13 m/s^2.

261. Q: Hard item: a hoop mass 12 kg radius 0.25 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A: 2.5 m/s^2. For this shape a = 0.5 g sin30 = 0.5x10x0.5 = 2.5 m/s^2.

262. Q: Try this practice item: a force of 65 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A: 32.5 N m. Torque = Fr = 65x0.5 = 32.5 N m.

263. Q: Try this practice item: a point on a wheel rim radius 2 m moves at 28 m/s. What is angular velocity?
   A: 14 rad/s. omega = v/r = 28/2 = 14 rad/s.

264. Q: Try this practice item: a shaft rotates at 13 revolutions per second. What is angular velocity, using pi = 3.14?
   A: 81.64 rad/s. omega = 2 pi f = 2x3.14x13 = 81.64 rad/s.

265. Q: Try this practice item: a flywheel has moment of inertia 5 kg m^2 and angular velocity 26 rad/s. What is rotational kinetic energy?
   A: 1690 J. E = (1/2)I omega^2 = 0.5x5x26^2 = 1690 J.

266. Q: Try this practice item: a solid disc mass 26 kg radius 1 m rotates about centre. What is its moment of inertia?
   A: 13 kg m^2. I = (1/2)MR^2 = 0.5x26x1^2 = 13 kg m^2.

267. Q: Try this practice item: a wheel angular velocity rises from 13 rad/s to 25 rad/s in 3 s. What is angular acceleration?
   A: 4 rad/s^2. alpha = (25-13)/3 = 4 rad/s^2.

268. Q: Try this practice item: what net torque gives a rotor of moment of inertia 14 kg m^2 angular acceleration 5 rad/s^2?
   A: 70 N m. tau = I alpha = 14x5 = 70 N m.

269. Q: Try this practice item: a point 0.5 m from axis has angular acceleration 28 rad/s^2. What is tangential acceleration?
   A: 14 m/s^2. a_t = r alpha = 0.5x28 = 14 m/s^2.

270. Q: Hard item: a solid cylinder mass 13 kg radius 0.30 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A: 3.333 m/s^2. For this shape a = 0.667 g sin30 = 0.667x10x0.5 = 3.33333 m/s^2.

### Flashcards: Gravitation

271. Q: State Newton's law of gravitation.
   A: F = G m1 m2/r^2, attractive force between masses separated by centre distance r.

272. Q: Define gravitational field strength.
   A: Force per unit mass, g = F/m = GM/r^2, in N/kg.

273. Q: Formula for circular orbital speed?
   A: v = sqrt(GM/r), independent of satellite mass.

274. Q: State Kepler's third law.
   A: T^2 is proportional to r^3 for orbits around same central body.

275. Q: Why do astronauts feel weightless in orbit?
   A: They and their station are in continuous free fall around Earth.

276. Q: Two masses of 45 kg and 50 kg have separation multiplied by 3, masses unchanged. New gravitational force is:
   A: 1/9 of original force. Inverse square law: factor 1/3^2 = 1/9.

277. Q: Planet sample 8 has 9 times Earth mass and 3 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A: 10 m/s^2. g scales as M/R^2: 10x9/3^2 = 10 m/s^2.

278. Q: For a circular orbit, GM/r = 30250000 m^2/s^2. What is orbital speed?
   A: 5500 m/s. v = sqrt(GM/r) = sqrt(30250000) = 5500 m/s.

279. Q: A satellite orbit radius becomes 4 times larger around same planet; original period was 9 hours. What is new period?
   A: 72 hours. T proportional to r^(3/2): factor 4^1.5 = 8, period = 9x8 = 72 hours.

280. Q: Circular orbit speed at a planet surface is 6500 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A: 9191 m/s. v_escape = sqrt(2) v_orbit = 1.414x6500 = 9191 m/s.

281. Q: A 9 kg instrument is taken to a planet where g = 7 m/s^2. What is its weight there?
   A: 63 N. Weight = mg = 9x7 = 63 N; mass stays 9 kg.

282. Q: In a class test, two masses of 50 kg and 55 kg have separation multiplied by 4, masses unchanged. New gravitational force is:
   A: 1/16 of original force. Inverse square law: factor 1/4^2 = 1/16.

283. Q: In a class test, planet sample 9 has 2 times Earth mass and 1 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A: 20 m/s^2. g scales as M/R^2: 10x2/1^2 = 20 m/s^2.

284. Q: In a class test, for a circular orbit, GM/r = 36000000 m^2/s^2. What is orbital speed?
   A: 6000 m/s. v = sqrt(GM/r) = sqrt(36000000) = 6000 m/s.

285. Q: In a class test, a satellite orbit radius becomes 4 times larger around same planet; original period was 10 hours. What is new period?
   A: 80 hours. T proportional to r^(3/2): factor 4^1.5 = 8, period = 10x8 = 80 hours.

286. Q: In a class test, circular orbit speed at a planet surface is 7000 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A: 9898 m/s. v_escape = sqrt(2) v_orbit = 1.414x7000 = 9898 m/s.

287. Q: In a class test, a 10 kg instrument is taken to a planet where g = 4 m/s^2. What is its weight there?
   A: 40 N. Weight = mg = 10x4 = 40 N; mass stays 10 kg.

288. Q: For revision practice, two masses of 55 kg and 60 kg have separation multiplied by 2, masses unchanged. New gravitational force is:
   A: 1/4 of original force. Inverse square law: factor 1/2^2 = 1/4.

289. Q: For revision practice, planet sample 10 has 8 times Earth mass and 2 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A: 20 m/s^2. g scales as M/R^2: 10x8/2^2 = 20 m/s^2.

290. Q: For revision practice, for a circular orbit, GM/r = 42250000 m^2/s^2. What is orbital speed?
   A: 6500 m/s. v = sqrt(GM/r) = sqrt(42250000) = 6500 m/s.

291. Q: For revision practice, a satellite orbit radius becomes 9 times larger around same planet; original period was 11 hours. What is new period?
   A: 297 hours. T proportional to r^(3/2): factor 9^1.5 = 27, period = 11x27 = 297 hours.

292. Q: For revision practice, circular orbit speed at a planet surface is 7500 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A: 1.06e+04 m/s. v_escape = sqrt(2) v_orbit = 1.414x7500 = 10605 m/s.

293. Q: For revision practice, a 11 kg instrument is taken to a planet where g = 5 m/s^2. What is its weight there?
   A: 55 N. Weight = mg = 11x5 = 55 N; mass stays 11 kg.

294. Q: A student asks: two masses of 60 kg and 65 kg have separation multiplied by 3, masses unchanged. New gravitational force is:
   A: 1/9 of original force. Inverse square law: factor 1/3^2 = 1/9.

295. Q: A student asks: planet sample 11 has 1 times Earth mass and 2 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A: 2.5 m/s^2. g scales as M/R^2: 10x1/2^2 = 2.5 m/s^2.

296. Q: A student asks: for a circular orbit, GM/r = 49000000 m^2/s^2. What is orbital speed?
   A: 7000 m/s. v = sqrt(GM/r) = sqrt(49000000) = 7000 m/s.

297. Q: A student asks: a satellite orbit radius becomes 16 times larger around same planet; original period was 12 hours. What is new period?
   A: 768 hours. T proportional to r^(3/2): factor 16^1.5 = 64, period = 12x64 = 768 hours.

298. Q: A student asks: circular orbit speed at a planet surface is 8000 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A: 1.13e+04 m/s. v_escape = sqrt(2) v_orbit = 1.414x8000 = 11312 m/s.

299. Q: A student asks: a 12 kg instrument is taken to a planet where g = 6 m/s^2. What is its weight there?
   A: 72 N. Weight = mg = 12x6 = 72 N; mass stays 12 kg.

300. Q: Try this practice item: two masses of 65 kg and 70 kg have separation multiplied by 4, masses unchanged. New gravitational force is:
   A: 1/16 of original force. Inverse square law: factor 1/4^2 = 1/16.

301. Q: Try this practice item: planet sample 12 has 16 times Earth mass and 4 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A: 10 m/s^2. g scales as M/R^2: 10x16/4^2 = 10 m/s^2.

302. Q: Try this practice item: for a circular orbit, GM/r = 56250000 m^2/s^2. What is orbital speed?
   A: 7500 m/s. v = sqrt(GM/r) = sqrt(56250000) = 7500 m/s.

303. Q: Try this practice item: a satellite orbit radius becomes 4 times larger around same planet; original period was 13 hours. What is new period?
   A: 104 hours. T proportional to r^(3/2): factor 4^1.5 = 8, period = 13x8 = 104 hours.

304. Q: Try this practice item: circular orbit speed at a planet surface is 8500 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A: 1.2e+04 m/s. v_escape = sqrt(2) v_orbit = 1.414x8500 = 12019 m/s.

305. Q: Try this practice item: a 13 kg instrument is taken to a planet where g = 7 m/s^2. What is its weight there?
   A: 91 N. Weight = mg = 13x7 = 91 N; mass stays 13 kg.

### Flashcards: Fluids

306. Q: Define pressure and its unit.
   A: Pressure P = F/A, measured in pascals, N/m^2.

307. Q: State Archimedes' principle.
   A: Upthrust equals weight of fluid displaced by object.

308. Q: State continuity equation for incompressible flow.
   A: A1v1 = A2v2; narrower section means faster flow.

309. Q: How does pressure change with depth in liquid?
   A: Extra pressure delta P = rho g h increases linearly with depth.

310. Q: State Pascal's principle.
   A: Pressure applied to enclosed fluid is transmitted equally throughout.

311. Q: A force of 450 N acts on area 0.5 m^2. What pressure is produced?
   A: 900 Pa. P = F/A = 450/0.5 = 900 Pa.

312. Q: An object displaces 0.09 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A: 900 N. Upthrust = rho V g = 1000x0.09x10 = 900 N.

313. Q: Water flows at 9 m/s in a pipe, then pipe area becomes 1/5 of original. What is new speed?
   A: 45 m/s. Continuity Av constant: area divided by 5, speed multiplied by 5: 45 m/s.

314. Q: Water flows at 10 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A: 0.2 m^3/s. Q = Av = 0.02x10 = 0.2 m^3/s.

315. Q: A hydraulic press small piston force is 225 N and large piston area is 5 times small area. What force does large piston exert?
   A: 1125 N. Same pressure: F2 = F1 x area ratio = 225x5 = 1125 N.

316. Q: Water density 1000 kg/m^3 speeds from 2 m/s to 6 m/s at same height in pipe sample 8. By how much does pressure fall?
   A: 1.6e+04 Pa. Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(6^2-2^2) = 16000 Pa.

317. Q: In a class test, a force of 500 N acts on area 0.5 m^2. What pressure is produced?
   A: 1000 Pa. P = F/A = 500/0.5 = 1000 Pa.

318. Q: In a class test, an object displaces 0.10 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A: 1000 N. Upthrust = rho V g = 1000x0.10x10 = 1000 N.

319. Q: In a class test, water flows at 10 m/s in a pipe, then pipe area becomes 1/2 of original. What is new speed?
   A: 20 m/s. Continuity Av constant: area divided by 2, speed multiplied by 2: 20 m/s.

320. Q: In a class test, water flows at 11 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A: 0.22 m^3/s. Q = Av = 0.02x11 = 0.22 m^3/s.

321. Q: In a class test, a hydraulic press small piston force is 250 N and large piston area is 6 times small area. What force does large piston exert?
   A: 1500 N. Same pressure: F2 = F1 x area ratio = 250x6 = 1500 N.

322. Q: In a class test, water density 1000 kg/m^3 speeds from 2 m/s to 7 m/s at same height in pipe sample 9. By how much does pressure fall?
   A: 2.25e+04 Pa. Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(7^2-2^2) = 22500 Pa.

323. Q: For revision practice, a force of 550 N acts on area 0.5 m^2. What pressure is produced?
   A: 1100 Pa. P = F/A = 550/0.5 = 1100 Pa.

324. Q: For revision practice, an object displaces 0.11 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A: 1100 N. Upthrust = rho V g = 1000x0.11x10 = 1100 N.

325. Q: For revision practice, water flows at 11 m/s in a pipe, then pipe area becomes 1/3 of original. What is new speed?
   A: 33 m/s. Continuity Av constant: area divided by 3, speed multiplied by 3: 33 m/s.

326. Q: For revision practice, water flows at 12 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A: 0.24 m^3/s. Q = Av = 0.02x12 = 0.24 m^3/s.

327. Q: For revision practice, a hydraulic press small piston force is 275 N and large piston area is 4 times small area. What force does large piston exert?
   A: 1100 N. Same pressure: F2 = F1 x area ratio = 275x4 = 1100 N.

328. Q: For revision practice, water density 1000 kg/m^3 speeds from 2 m/s to 8 m/s at same height in pipe sample 10. By how much does pressure fall?
   A: 3e+04 Pa. Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(8^2-2^2) = 30000 Pa.

329. Q: A student asks: a force of 600 N acts on area 0.5 m^2. What pressure is produced?
   A: 1200 Pa. P = F/A = 600/0.5 = 1200 Pa.

330. Q: A student asks: an object displaces 0.12 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A: 1200 N. Upthrust = rho V g = 1000x0.12x10 = 1200 N.

331. Q: A student asks: water flows at 12 m/s in a pipe, then pipe area becomes 1/4 of original. What is new speed?
   A: 48 m/s. Continuity Av constant: area divided by 4, speed multiplied by 4: 48 m/s.

332. Q: A student asks: water flows at 13 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A: 0.26 m^3/s. Q = Av = 0.02x13 = 0.26 m^3/s.

333. Q: A student asks: a hydraulic press small piston force is 300 N and large piston area is 5 times small area. What force does large piston exert?
   A: 1500 N. Same pressure: F2 = F1 x area ratio = 300x5 = 1500 N.

334. Q: A student asks: water density 1000 kg/m^3 speeds from 2 m/s to 4 m/s at same height in pipe sample 11. By how much does pressure fall?
   A: 6000 Pa. Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(4^2-2^2) = 6000 Pa.

335. Q: Try this practice item: a force of 650 N acts on area 0.5 m^2. What pressure is produced?
   A: 1300 Pa. P = F/A = 650/0.5 = 1300 Pa.

336. Q: Try this practice item: an object displaces 0.13 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A: 1300 N. Upthrust = rho V g = 1000x0.13x10 = 1300 N.

337. Q: Try this practice item: water flows at 13 m/s in a pipe, then pipe area becomes 1/5 of original. What is new speed?
   A: 65 m/s. Continuity Av constant: area divided by 5, speed multiplied by 5: 65 m/s.

338. Q: Try this practice item: water flows at 14 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A: 0.28 m^3/s. Q = Av = 0.02x14 = 0.28 m^3/s.

339. Q: Try this practice item: a hydraulic press small piston force is 325 N and large piston area is 6 times small area. What force does large piston exert?
   A: 1950 N. Same pressure: F2 = F1 x area ratio = 325x6 = 1950 N.

340. Q: Try this practice item: water density 1000 kg/m^3 speeds from 2 m/s to 5 m/s at same height in pipe sample 12. By how much does pressure fall?
   A: 1.05e+04 Pa. Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(5^2-2^2) = 10500 Pa.

### Flashcards: Thermodynamics Basics

341. Q: Define specific heat capacity.
   A: Energy needed to raise temperature of 1 kg of substance by 1 K.

342. Q: State first law of thermodynamics with sign convention.
   A: delta U = Q - W, where Q is heat into gas and W is work done by gas.

343. Q: Why must gas laws use kelvin?
   A: Temperature ratios need absolute temperature measured from absolute zero.

344. Q: What is latent heat?
   A: Energy per kg for phase change at constant temperature, Q = mL.

345. Q: Maximum efficiency of heat engine?
   A: Carnot efficiency = 1 - T_cold/T_hot, temperatures in kelvin.

346. Q: How much heat raises 2 kg of liquid specific heat 4000 J/kg K by 40 K?
   A: 3.2e+05 J. Q = mc delta T = 2x4000x40 = 320000 J.

347. Q: A substance latent heat is 200 kJ/kg. How much heat melts 4.5 kg at melting point?
   A: 900 kJ. Q = mL = 4.5x200 = 900 kJ.

348. Q: A gas at pressure 240 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A: 480 kPa. Boyle: P2 = P1V1/V2 = 240x4/2 = 480 kPa.

349. Q: A gas volume 10 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A: 15 litres. Charles: V2 = V1T2/T1 = 10x450/300 = 15 litres.

350. Q: An ideal gas has n = 2 mol, T = 300 K, V = 0.12 m^3, R = 8.3 J/mol K. What is pressure?
   A: 4.15e+04 Pa. P = nRT/V = 2x8.3x300/0.12 = 41500 Pa.

351. Q: A Carnot engine works between 750 K and 300 K. What is maximum efficiency?
   A: 60 %. Efficiency = (1-Tc/Th)x100 = (1-300/750)x100 = 60%.

352. Q: A gas absorbs 1200 J heat and does 550 J work. What is change in internal energy?
   A: 650 J. delta U = Q-W = 1200-550 = 650 J.

353. Q: A steel rod length 45 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A: 27 mm. delta L = alpha L delta T = 12x10^-6x45x50 m = 27 mm.

354. Q: In a class test, how much heat raises 3 kg of liquid specific heat 4000 J/kg K by 45 K?
   A: 5.4e+05 J. Q = mc delta T = 3x4000x45 = 540000 J.

355. Q: In a class test, a substance latent heat is 200 kJ/kg. How much heat melts 5 kg at melting point?
   A: 1000 kJ. Q = mL = 5x200 = 1000 kJ.

356. Q: In a class test, a gas at pressure 260 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A: 520 kPa. Boyle: P2 = P1V1/V2 = 260x4/2 = 520 kPa.

357. Q: In a class test, a gas volume 11 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A: 16.5 litres. Charles: V2 = V1T2/T1 = 11x450/300 = 16.5 litres.

358. Q: In a class test, an ideal gas has n = 2 mol, T = 300 K, V = 0.13 m^3, R = 8.3 J/mol K. What is pressure?
   A: 3.83e+04 Pa. P = nRT/V = 2x8.3x300/0.13 = 38307.7 Pa.

359. Q: In a class test, a Carnot engine works between 800 K and 300 K. What is maximum efficiency?
   A: 62.5 %. Efficiency = (1-Tc/Th)x100 = (1-300/800)x100 = 62.5%.

360. Q: In a class test, a gas absorbs 1300 J heat and does 600 J work. What is change in internal energy?
   A: 700 J. delta U = Q-W = 1300-600 = 700 J.

361. Q: In a class test, a steel rod length 50 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A: 30 mm. delta L = alpha L delta T = 12x10^-6x50x50 m = 30 mm.

362. Q: For revision practice, how much heat raises 1 kg of liquid specific heat 4000 J/kg K by 50 K?
   A: 2e+05 J. Q = mc delta T = 1x4000x50 = 200000 J.

363. Q: For revision practice, a substance latent heat is 200 kJ/kg. How much heat melts 5.5 kg at melting point?
   A: 1100 kJ. Q = mL = 5.5x200 = 1100 kJ.

364. Q: For revision practice, a gas at pressure 280 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A: 560 kPa. Boyle: P2 = P1V1/V2 = 280x4/2 = 560 kPa.

365. Q: For revision practice, a gas volume 12 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A: 18 litres. Charles: V2 = V1T2/T1 = 12x450/300 = 18 litres.

366. Q: For revision practice, an ideal gas has n = 2 mol, T = 300 K, V = 0.14 m^3, R = 8.3 J/mol K. What is pressure?
   A: 3.56e+04 Pa. P = nRT/V = 2x8.3x300/0.14 = 35571.4 Pa.

367. Q: For revision practice, a Carnot engine works between 850 K and 300 K. What is maximum efficiency?
   A: 64.71 %. Efficiency = (1-Tc/Th)x100 = (1-300/850)x100 = 64.7059%.

368. Q: For revision practice, a gas absorbs 1400 J heat and does 650 J work. What is change in internal energy?
   A: 750 J. delta U = Q-W = 1400-650 = 750 J.

369. Q: For revision practice, a steel rod length 55 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A: 33 mm. delta L = alpha L delta T = 12x10^-6x55x50 m = 33 mm.

370. Q: A student asks: how much heat raises 2 kg of liquid specific heat 4000 J/kg K by 55 K?
   A: 4.4e+05 J. Q = mc delta T = 2x4000x55 = 440000 J.

371. Q: A student asks: a substance latent heat is 200 kJ/kg. How much heat melts 6 kg at melting point?
   A: 1200 kJ. Q = mL = 6x200 = 1200 kJ.

372. Q: A student asks: a gas at pressure 300 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A: 600 kPa. Boyle: P2 = P1V1/V2 = 300x4/2 = 600 kPa.

373. Q: A student asks: a gas volume 13 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A: 19.5 litres. Charles: V2 = V1T2/T1 = 13x450/300 = 19.5 litres.

374. Q: A student asks: an ideal gas has n = 2 mol, T = 300 K, V = 0.15 m^3, R = 8.3 J/mol K. What is pressure?
   A: 3.32e+04 Pa. P = nRT/V = 2x8.3x300/0.15 = 33200 Pa.

375. Q: A student asks: a Carnot engine works between 900 K and 300 K. What is maximum efficiency?
   A: 66.67 %. Efficiency = (1-Tc/Th)x100 = (1-300/900)x100 = 66.6667%.

376. Q: A student asks: a gas absorbs 1500 J heat and does 700 J work. What is change in internal energy?
   A: 800 J. delta U = Q-W = 1500-700 = 800 J.

377. Q: A student asks: a steel rod length 60 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A: 36 mm. delta L = alpha L delta T = 12x10^-6x60x50 m = 36 mm.

378. Q: Try this practice item: how much heat raises 3 kg of liquid specific heat 4000 J/kg K by 60 K?
   A: 7.2e+05 J. Q = mc delta T = 3x4000x60 = 720000 J.

379. Q: Try this practice item: a substance latent heat is 200 kJ/kg. How much heat melts 6.5 kg at melting point?
   A: 1300 kJ. Q = mL = 6.5x200 = 1300 kJ.

380. Q: Try this practice item: a gas at pressure 320 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A: 640 kPa. Boyle: P2 = P1V1/V2 = 320x4/2 = 640 kPa.

381. Q: Try this practice item: a gas volume 14 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A: 21 litres. Charles: V2 = V1T2/T1 = 14x450/300 = 21 litres.

382. Q: Try this practice item: an ideal gas has n = 2 mol, T = 300 K, V = 0.16 m^3, R = 8.3 J/mol K. What is pressure?
   A: 3.11e+04 Pa. P = nRT/V = 2x8.3x300/0.16 = 31125 Pa.

383. Q: Try this practice item: a Carnot engine works between 950 K and 300 K. What is maximum efficiency?
   A: 68.42 %. Efficiency = (1-Tc/Th)x100 = (1-300/950)x100 = 68.4211%.

384. Q: Try this practice item: a gas absorbs 1600 J heat and does 750 J work. What is change in internal energy?
   A: 850 J. delta U = Q-W = 1600-750 = 850 J.

385. Q: Try this practice item: a steel rod length 65 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A: 39 mm. delta L = alpha L delta T = 12x10^-6x65x50 m = 39 mm.

### Flashcards: Waves and Sound

386. Q: State wave equation and period relation.
   A: v = f lambda and T = 1/f.

387. Q: Difference between transverse and longitudinal waves?
   A: Transverse vibrates perpendicular to travel; longitudinal vibrates parallel to travel.

388. Q: What is Doppler effect?
   A: Observed frequency changes when source or observer moves; approaching raises frequency.

389. Q: Why divide echo time by two for distance?
   A: Sound travels to object and back, so one-way distance is vt/2.

390. Q: What stays constant when wave changes medium?
   A: Frequency stays constant; speed and wavelength change.

391. Q: A wave frequency is 90 Hz and wavelength 0.5 m. What is wave speed?
   A: 45 m/s. v = f lambda = 90x0.5 = 45 m/s.

392. Q: A vibrating source makes 18 cycles per second. What is its period?
   A: 0.05556 s. T = 1/f = 1/18 = 0.0555556 s.

393. Q: An echo returns 5 s after a shout, sound speed 340 m/s, trial 8. How far away is reflecting wall?
   A: 850 m. Distance = vt/2 = 340x5/2 = 850 m.

394. Q: Two tuning forks frequencies 510 Hz and 516 Hz sound together. What is beat frequency?
   A: 6 Hz. Beat frequency = |516-510| = 6 Hz.

395. Q: A source emitting 800 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A: 888.9 Hz. f' = f v/(v-vs) = 800x340/306 = 888.889 Hz.

396. Q: A string length 1.25 m fixed both ends has wave speed 340 m/s. What is fundamental frequency?
   A: 136 Hz. f = v/(2L) = 340/(2x1.25) = 136 Hz.

397. Q: In a class test, a wave frequency is 100 Hz and wavelength 0.5 m. What is wave speed?
   A: 50 m/s. v = f lambda = 100x0.5 = 50 m/s.

398. Q: In a class test, a vibrating source makes 20 cycles per second. What is its period?
   A: 0.05 s. T = 1/f = 1/20 = 0.05 s.

399. Q: In a class test, an echo returns 2 s after a shout, sound speed 340 m/s, trial 9. How far away is reflecting wall?
   A: 340 m. Distance = vt/2 = 340x2/2 = 340 m.

400. Q: In a class test, two tuning forks frequencies 520 Hz and 523 Hz sound together. What is beat frequency?
   A: 3 Hz. Beat frequency = |523-520| = 3 Hz.

401. Q: In a class test, a source emitting 850 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A: 944.4 Hz. f' = f v/(v-vs) = 850x340/306 = 944.444 Hz.

402. Q: In a class test, a string length 0.5 m fixed both ends has wave speed 360 m/s. What is fundamental frequency?
   A: 360 Hz. f = v/(2L) = 360/(2x0.5) = 360 Hz.

403. Q: For revision practice, a wave frequency is 110 Hz and wavelength 0.5 m. What is wave speed?
   A: 55 m/s. v = f lambda = 110x0.5 = 55 m/s.

404. Q: For revision practice, a vibrating source makes 22 cycles per second. What is its period?
   A: 0.04545 s. T = 1/f = 1/22 = 0.0454545 s.

405. Q: For revision practice, an echo returns 3 s after a shout, sound speed 340 m/s, trial 10. How far away is reflecting wall?
   A: 510 m. Distance = vt/2 = 340x3/2 = 510 m.

406. Q: For revision practice, two tuning forks frequencies 530 Hz and 534 Hz sound together. What is beat frequency?
   A: 4 Hz. Beat frequency = |534-530| = 4 Hz.

407. Q: For revision practice, a source emitting 900 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A: 1000 Hz. f' = f v/(v-vs) = 900x340/306 = 1000 Hz.

408. Q: For revision practice, a string length 0.75 m fixed both ends has wave speed 380 m/s. What is fundamental frequency?
   A: 253.3 Hz. f = v/(2L) = 380/(2x0.75) = 253.333 Hz.

409. Q: A student asks: a wave frequency is 120 Hz and wavelength 0.5 m. What is wave speed?
   A: 60 m/s. v = f lambda = 120x0.5 = 60 m/s.

410. Q: A student asks: a vibrating source makes 24 cycles per second. What is its period?
   A: 0.04167 s. T = 1/f = 1/24 = 0.0416667 s.

411. Q: A student asks: an echo returns 4 s after a shout, sound speed 340 m/s, trial 11. How far away is reflecting wall?
   A: 680 m. Distance = vt/2 = 340x4/2 = 680 m.

412. Q: A student asks: two tuning forks frequencies 540 Hz and 545 Hz sound together. What is beat frequency?
   A: 5 Hz. Beat frequency = |545-540| = 5 Hz.

413. Q: A student asks: a source emitting 950 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A: 1056 Hz. f' = f v/(v-vs) = 950x340/306 = 1055.56 Hz.

414. Q: A student asks: a string length 1 m fixed both ends has wave speed 400 m/s. What is fundamental frequency?
   A: 200 Hz. f = v/(2L) = 400/(2x1) = 200 Hz.

415. Q: Try this practice item: a wave frequency is 130 Hz and wavelength 0.5 m. What is wave speed?
   A: 65 m/s. v = f lambda = 130x0.5 = 65 m/s.

416. Q: Try this practice item: a vibrating source makes 26 cycles per second. What is its period?
   A: 0.03846 s. T = 1/f = 1/26 = 0.0384615 s.

417. Q: Try this practice item: an echo returns 5 s after a shout, sound speed 340 m/s, trial 12. How far away is reflecting wall?
   A: 850 m. Distance = vt/2 = 340x5/2 = 850 m.

418. Q: Try this practice item: two tuning forks frequencies 550 Hz and 556 Hz sound together. What is beat frequency?
   A: 6 Hz. Beat frequency = |556-550| = 6 Hz.

419. Q: Try this practice item: a source emitting 1000 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A: 1111 Hz. f' = f v/(v-vs) = 1000x340/306 = 1111.11 Hz.

420. Q: Try this practice item: a string length 1.25 m fixed both ends has wave speed 420 m/s. What is fundamental frequency?
   A: 168 Hz. f = v/(2L) = 420/(2x1.25) = 168 Hz.

### Flashcards: Electricity and Magnetism Basics

421. Q: State Ohm's law and power formulas.
   A: V = IR; P = VI = I^2R = V^2/R.

422. Q: Series versus parallel: what is common?
   A: Series: same current. Parallel: same voltage across branches.

423. Q: Force on current-carrying wire in magnetic field?
   A: F = BIL sin(theta), maximum when wire is perpendicular to field.

424. Q: Why do transformers need AC?
   A: Changing current makes changing magnetic flux, which induces emf in secondary coil.

425. Q: Define capacitance.
   A: C = Q/V, charge stored per volt, measured in farads.

426. Q: A 27 V battery is connected across a 3 ohm resistor. What current flows?
   A: 9 A. I = V/R = 27/3 = 9 A.

427. Q: An appliance on 12 V supply draws 9 A. What electrical power does it use?
   A: 108 W. P = VI = 12x9 = 108 W.

428. Q: Resistors 9 ohm and 4 ohm are in series. What is total resistance?
   A: 13 ohm. Series resistances add: 9+4 = 13 ohm.

429. Q: A current of 5 A flows for 100 s. How much charge passes?
   A: 500 C. Q = It = 5x100 = 500 C.

430. Q: Distance between two point charges in setup 8 is divided by 3, charges unchanged. Electrostatic force becomes:
   A: 9 times original force. Coulomb inverse square law: factor 3^2 = 9.

431. Q: A wire length 0.4 m carrying 9 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A: 1.8 N. F = BIL = 0.5x9x0.4 = 1.8 N.

432. Q: An ideal transformer primary 1800 turns, secondary 450 turns, primary voltage 220 V. What is secondary voltage?
   A: 55 V. Vs/Vp = Ns/Np = 1/4, so Vs = 220/4 = 55 V.

433. Q: A capacitor of 80 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A: 400 microcoulombs. Q = CV = 80x5 = 400 microcoulombs.

434. Q: In a class test, a 30 V battery is connected across a 3 ohm resistor. What current flows?
   A: 10 A. I = V/R = 30/3 = 10 A.

435. Q: In a class test, an appliance on 12 V supply draws 10 A. What electrical power does it use?
   A: 120 W. P = VI = 12x10 = 120 W.

436. Q: In a class test, resistors 10 ohm and 4 ohm are in series. What is total resistance?
   A: 14 ohm. Series resistances add: 10+4 = 14 ohm.

437. Q: In a class test, a current of 2 A flows for 110 s. How much charge passes?
   A: 220 C. Q = It = 2x110 = 220 C.

438. Q: In a class test, distance between two point charges in setup 9 is divided by 2, charges unchanged. Electrostatic force becomes:
   A: 4 times original force. Coulomb inverse square law: factor 2^2 = 4.

439. Q: In a class test, a wire length 0.4 m carrying 10 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A: 2 N. F = BIL = 0.5x10x0.4 = 2 N.

440. Q: In a class test, an ideal transformer primary 2500 turns, secondary 500 turns, primary voltage 220 V. What is secondary voltage?
   A: 44 V. Vs/Vp = Ns/Np = 1/5, so Vs = 220/5 = 44 V.

441. Q: In a class test, a capacitor of 90 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A: 450 microcoulombs. Q = CV = 90x5 = 450 microcoulombs.

442. Q: For revision practice, a 33 V battery is connected across a 3 ohm resistor. What current flows?
   A: 11 A. I = V/R = 33/3 = 11 A.

443. Q: For revision practice, an appliance on 12 V supply draws 11 A. What electrical power does it use?
   A: 132 W. P = VI = 12x11 = 132 W.

444. Q: For revision practice, resistors 11 ohm and 4 ohm are in series. What is total resistance?
   A: 15 ohm. Series resistances add: 11+4 = 15 ohm.

445. Q: For revision practice, a current of 3 A flows for 120 s. How much charge passes?
   A: 360 C. Q = It = 3x120 = 360 C.

446. Q: For revision practice, distance between two point charges in setup 10 is divided by 3, charges unchanged. Electrostatic force becomes:
   A: 9 times original force. Coulomb inverse square law: factor 3^2 = 9.

447. Q: For revision practice, a wire length 0.4 m carrying 11 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A: 2.2 N. F = BIL = 0.5x11x0.4 = 2.2 N.

448. Q: For revision practice, an ideal transformer primary 3300 turns, secondary 550 turns, primary voltage 220 V. What is secondary voltage?
   A: 36.67 V. Vs/Vp = Ns/Np = 1/6, so Vs = 220/6 = 36.6667 V.

449. Q: For revision practice, a capacitor of 100 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A: 500 microcoulombs. Q = CV = 100x5 = 500 microcoulombs.

450. Q: A student asks: a 36 V battery is connected across a 3 ohm resistor. What current flows?
   A: 12 A. I = V/R = 36/3 = 12 A.

451. Q: A student asks: an appliance on 12 V supply draws 12 A. What electrical power does it use?
   A: 144 W. P = VI = 12x12 = 144 W.

452. Q: A student asks: resistors 12 ohm and 4 ohm are in series. What is total resistance?
   A: 16 ohm. Series resistances add: 12+4 = 16 ohm.

453. Q: A student asks: a current of 4 A flows for 130 s. How much charge passes?
   A: 520 C. Q = It = 4x130 = 520 C.

454. Q: A student asks: distance between two point charges in setup 11 is divided by 2, charges unchanged. Electrostatic force becomes:
   A: 4 times original force. Coulomb inverse square law: factor 2^2 = 4.

455. Q: A student asks: a wire length 0.4 m carrying 12 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A: 2.4 N. F = BIL = 0.5x12x0.4 = 2.4 N.

456. Q: A student asks: an ideal transformer primary 1200 turns, secondary 600 turns, primary voltage 220 V. What is secondary voltage?
   A: 110 V. Vs/Vp = Ns/Np = 1/2, so Vs = 220/2 = 110 V.

457. Q: A student asks: a capacitor of 110 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A: 550 microcoulombs. Q = CV = 110x5 = 550 microcoulombs.

458. Q: Try this practice item: a 39 V battery is connected across a 3 ohm resistor. What current flows?
   A: 13 A. I = V/R = 39/3 = 13 A.

459. Q: Try this practice item: an appliance on 12 V supply draws 13 A. What electrical power does it use?
   A: 156 W. P = VI = 12x13 = 156 W.

460. Q: Try this practice item: resistors 13 ohm and 4 ohm are in series. What is total resistance?
   A: 17 ohm. Series resistances add: 13+4 = 17 ohm.

461. Q: Try this practice item: a current of 5 A flows for 140 s. How much charge passes?
   A: 700 C. Q = It = 5x140 = 700 C.

462. Q: Try this practice item: distance between two point charges in setup 12 is divided by 3, charges unchanged. Electrostatic force becomes:
   A: 9 times original force. Coulomb inverse square law: factor 3^2 = 9.

463. Q: Try this practice item: a wire length 0.4 m carrying 13 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A: 2.6 N. F = BIL = 0.5x13x0.4 = 2.6 N.

464. Q: Try this practice item: an ideal transformer primary 1950 turns, secondary 650 turns, primary voltage 220 V. What is secondary voltage?
   A: 73.33 V. Vs/Vp = Ns/Np = 1/3, so Vs = 220/3 = 73.3333 V.

465. Q: Try this practice item: a capacitor of 120 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A: 600 microcoulombs. Q = CV = 120x5 = 600 microcoulombs.

### Flashcards: Optics Basics

466. Q: State laws of reflection.
   A: Incident ray, reflected ray and normal are in same plane; angle of incidence equals angle of reflection.

467. Q: Define refractive index.
   A: n = c/v, ratio of speed of light in vacuum to speed in medium.

468. Q: When does total internal reflection occur?
   A: Light in denser medium hits boundary beyond critical angle, sin(c)=1/n to air.

469. Q: Convex versus concave lens images?
   A: Convex converges and can form real inverted images; concave diverges and forms virtual upright smaller images.

470. Q: Define lens power.
   A: P = 1/f with f in metres, measured in dioptres.

471. Q: A convex lens focal length 15 cm has object 90 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A: 18 cm. 1/v = 1/15-1/90, so v = 18 cm.

472. Q: An object height 9 cm forms image with magnification 3. What is image height?
   A: 27 cm. Image height = magnification x object height = 3x9 = 27 cm.

473. Q: Light speed in material sample 8 is 1.25 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A: 2.4. n = c/v = 3.0/1.25 = 2.4, no unit.

474. Q: A lens focal length is 55 cm. What is its power in dioptres?
   A: 1.818 dioptres. P = 1/f in metres = 1/0.55 = 1.81818 dioptres.

475. Q: For a glass block trial 8, refractive index to air is 1.414. Using sin(c)=1/n, what is critical angle?
   A: 45 degrees. sin(c) = 1/1.414, giving c = 45 degrees.

476. Q: Light wavelength in vacuum is 750 nm in measurement 8; c = 3.0x10^8 m/s. What is frequency?
   A: 4e+14 Hz. f = c/lambda = 3.0x10^8/(750x10^-9) = 4e+14 Hz.

477. Q: In a class test, a convex lens focal length 20 cm has object 30 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A: 60 cm. 1/v = 1/20-1/30, so v = 60 cm.

478. Q: In a class test, an object height 10 cm forms image with magnification 4. What is image height?
   A: 40 cm. Image height = magnification x object height = 4x10 = 40 cm.

479. Q: In a class test, light speed in material sample 9 is 1.5 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A: 2. n = c/v = 3.0/1.5 = 2, no unit.

480. Q: In a class test, a lens focal length is 60 cm. What is its power in dioptres?
   A: 1.667 dioptres. P = 1/f in metres = 1/0.6 = 1.66667 dioptres.

481. Q: For a optical fibre trial 9, refractive index to air is 1.155. Using sin(c)=1/n, what is critical angle?
   A: 60 degrees. sin(c) = 1/1.155, giving c = 60 degrees.

482. Q: In a class test, light wavelength in vacuum is 400 nm in measurement 9; c = 3.0x10^8 m/s. What is frequency?
   A: 7.5e+14 Hz. f = c/lambda = 3.0x10^8/(400x10^-9) = 7.5e+14 Hz.

483. Q: For revision practice, a convex lens focal length 20 cm has object 40 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A: 40 cm. 1/v = 1/20-1/40, so v = 40 cm.

484. Q: For revision practice, an object height 11 cm forms image with magnification 2. What is image height?
   A: 22 cm. Image height = magnification x object height = 2x11 = 22 cm.

485. Q: For revision practice, light speed in material sample 10 is 2.0 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A: 1.5. n = c/v = 3.0/2.0 = 1.5, no unit.

486. Q: For revision practice, a lens focal length is 65 cm. What is its power in dioptres?
   A: 1.538 dioptres. P = 1/f in metres = 1/0.65 = 1.53846 dioptres.

487. Q: For a prism trial 10, refractive index to air is 2.0. Using sin(c)=1/n, what is critical angle?
   A: 30 degrees. sin(c) = 1/2.0, giving c = 30 degrees.

488. Q: For revision practice, light wavelength in vacuum is 500 nm in measurement 10; c = 3.0x10^8 m/s. What is frequency?
   A: 6e+14 Hz. f = c/lambda = 3.0x10^8/(500x10^-9) = 6e+14 Hz.

489. Q: A student asks: a convex lens focal length 20 cm has object 60 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A: 30 cm. 1/v = 1/20-1/60, so v = 30 cm.

490. Q: A student asks: an object height 12 cm forms image with magnification 3. What is image height?
   A: 36 cm. Image height = magnification x object height = 3x12 = 36 cm.

491. Q: A student asks: light speed in material sample 11 is 2.5 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A: 1.2. n = c/v = 3.0/2.5 = 1.2, no unit.

492. Q: A student asks: a lens focal length is 70 cm. What is its power in dioptres?
   A: 1.429 dioptres. P = 1/f in metres = 1/0.7 = 1.42857 dioptres.

493. Q: For a gem sample trial 11, refractive index to air is 1.414. Using sin(c)=1/n, what is critical angle?
   A: 45 degrees. sin(c) = 1/1.414, giving c = 45 degrees.

494. Q: A student asks: light wavelength in vacuum is 600 nm in measurement 11; c = 3.0x10^8 m/s. What is frequency?
   A: 5e+14 Hz. f = c/lambda = 3.0x10^8/(600x10^-9) = 5e+14 Hz.

495. Q: Try this practice item: a convex lens focal length 20 cm has object 120 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A: 24 cm. 1/v = 1/20-1/120, so v = 24 cm.

496. Q: Try this practice item: an object height 13 cm forms image with magnification 4. What is image height?
   A: 52 cm. Image height = magnification x object height = 4x13 = 52 cm.

497. Q: Try this practice item: light speed in material sample 12 is 1.25 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A: 2.4. n = c/v = 3.0/1.25 = 2.4, no unit.

498. Q: Try this practice item: a lens focal length is 75 cm. What is its power in dioptres?
   A: 1.333 dioptres. P = 1/f in metres = 1/0.75 = 1.33333 dioptres.

499. Q: For a glass block trial 12, refractive index to air is 1.155. Using sin(c)=1/n, what is critical angle?
   A: 60 degrees. sin(c) = 1/1.155, giving c = 60 degrees.

500. Q: Try this practice item: light wavelength in vacuum is 750 nm in measurement 12; c = 3.0x10^8 m/s. What is frequency?
   A: 4e+14 Hz. f = c/lambda = 3.0x10^8/(750x10^-9) = 4e+14 Hz.

## Multiple-Choice Questions (750)

Choose one option A-D for each question. Answer letter and a one-line explanation follow each question. Topics and difficulty are mixed, as in a timed entrance test.

1. [Waves and Sound] A source emitting 600 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A. 800.00 Hz
   B. 1000.00 Hz
   C. 666.70 Hz
   D. 1333.00 Hz
   **Answer: C** — f' = f v/(v-vs) = 600x340/306 = 666.667 Hz.

2. [Fluids] An object displaces 0.02 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A. 200 N
   B. 280 N
   C. 360 N
   D. 120 N
   **Answer: A** — Upthrust = rho V g = 1000x0.02x10 = 200 N.

3. [Dynamics and Newton's Laws] If net force on an object is zero, the object must be:
   A. moving in a circle at constant speed
   B. at rest and unable to move at all
   C. moving with steadily increasing speed
   D. at rest or moving at constant velocity
   **Answer: D** — Zero net force means zero acceleration, so velocity is constant.

4. [Waves and Sound] A vibrating source makes 4 cycles per second. What is its period?
   A. 0.125 s
   B. 0.375 s
   C. 0.500 s
   D. 0.250 s
   **Answer: D** — T = 1/f = 1/4 = 0.25 s.

5. [Electricity and Magnetism Basics] An ideal transformer primary 700 turns, secondary 350 turns, primary voltage 220 V. What is secondary voltage?
   A. 99.0 V
   B. 132.0 V
   C. 110.0 V
   D. 88.0 V
   **Answer: C** — Vs/Vp = Ns/Np = 1/2, so Vs = 220/2 = 110 V.

6. [Work, Energy and Power] What is kinetic energy of a 5 kg ball moving at 10 m/s?
   A. 450 J
   B. 250 J
   C. 150 J
   D. 350 J
   **Answer: B** — KE = (1/2)mv^2 = 0.5x5x10^2 = 250 J.

7. [Rotational Motion] Hard item: a solid sphere mass 7 kg radius 0.30 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A. 3.929 m/s^2
   B. 4.464 m/s^2
   C. 5.357 m/s^2
   D. 3.571 m/s^2
   **Answer: D** — For this shape a = 0.714 g sin30 = 0.714x10x0.5 = 3.57143 m/s^2.

8. [Dynamics and Newton's Laws] What is the weight of a 15 kg machine on Earth, taking g = 10 m/s^2?
   A. 150.0 N
   B. 187.5 N
   C. 225.0 N
   D. 165.0 N
   **Answer: A** — Weight = mg = 15x10 = 150 N.

9. [Rotational Motion] For a body in rotational equilibrium:
   A. angular velocity must be increasing
   B. net torque is zero but force may act
   C. net torque and net force are both zero
   D. net force is zero but torque may act
   **Answer: C** — Equilibrium needs both net force and net torque zero.

10. [Kinematics] A bus starts at 4 m/s and accelerates at 2 m/s^2 for 5 s. What is its final speed?
   A. 7.00 m/s
   B. 10.50 m/s
   C. 14.00 m/s
   D. 17.50 m/s
   **Answer: C** — v = u+at = 4+2x5 = 14 m/s.

11. [Waves and Sound] In a class test, a vibrating source makes 12 cycles per second. What is its period?
   A. 0.08333 s
   B. 0.12500 s
   C. 0.16670 s
   D. 0.04167 s
   **Answer: A** — T = 1/f = 1/12 = 0.0833333 s.

12. [Electricity and Magnetism Basics] A capacitor of 10 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A. 100.0 microcoulombs
   B. 50.0 microcoulombs
   C. 60.0 microcoulombs
   D. 75.0 microcoulombs
   **Answer: B** — Q = CV = 10x5 = 50 microcoulombs.

13. [Electricity and Magnetism Basics] Resistors 24 ohm and 12 ohm are in parallel. What is equivalent resistance?
   A. 8.80 ohm
   B. 8.00 ohm
   C. 10.00 ohm
   D. 12.00 ohm
   **Answer: B** — 1/R = 1/24+1/12, so R = 8 ohm.

14. [Work, Energy and Power] An engine exerts 200 N while moving at 5 m/s in force direction. What power does it deliver?
   A. 1500.0 W
   B. 1000.0 W
   C. 2000.0 W
   D. 500.0 W
   **Answer: B** — P = Fv = 200x5 = 1000 W.

15. [Electricity and Magnetism Basics] In a class test, an ideal transformer primary 1250 turns, secondary 250 turns, primary voltage 220 V. What is secondary voltage?
   A. 52.8 V
   B. 35.2 V
   C. 39.6 V
   D. 44.0 V
   **Answer: D** — Vs/Vp = Ns/Np = 1/5, so Vs = 220/5 = 44 V.

16. [Momentum] A 4 kg ball at 12 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A. 10.670 m/s
   B. 5.333 m/s
   C. 8.000 m/s
   D. 13.330 m/s
   **Answer: A** — Momentum: 4x12 = 4x4+3v2, so v2 = 10.6667 m/s.

17. [Kinematics] A cart starts at 2 m/s, accelerates at 2 m/s^2 for 3 s. How far does it travel?
   A. 22.50 m
   B. 30.00 m
   C. 7.50 m
   D. 15.00 m
   **Answer: D** — s = ut+(1/2)at^2 = 2x3+0.5x2x3^2 = 15 m.

18. [Momentum] A 3 kg trolley at 12 m/s sticks to a 1 kg trolley moving at -2 m/s. What is common velocity?
   A. 8.50 m/s
   B. 15.30 m/s
   C. 5.10 m/s
   D. 11.90 m/s
   **Answer: A** — Momentum conserved: v = (3x12+1x-2)/4 = 8.5 m/s.

19. [Thermodynamics Basics] A substance latent heat is 200 kJ/kg. How much heat melts 2.5 kg at melting point?
   A. 600.0 kJ
   B. 500.0 kJ
   C. 750.0 kJ
   D. 1000.0 kJ
   **Answer: B** — Q = mL = 2.5x200 = 500 kJ.

20. [Waves and Sound] An echo returns 3 s after a shout, sound speed 340 m/s, trial 2. How far away is reflecting wall?
   A. 510.0 m
   B. 637.5 m
   C. 765.0 m
   D. 382.5 m
   **Answer: A** — Distance = vt/2 = 340x3/2 = 510 m.

21. [Kinematics] A projectile is launched at 10 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A. 13.0 m
   B. 9.0 m
   C. 11.0 m
   D. 10.0 m
   **Answer: D** — Range = u^2 sin90/g = 10^2/10 = 10 m.

22. [Rotational Motion] What net torque gives a rotor of moment of inertia 6 kg m^2 angular acceleration 5 rad/s^2?
   A. 7.50 N m
   B. 15.0 N m
   C. 45.0 N m
   D. 30.0 N m
   **Answer: D** — tau = I alpha = 6x5 = 30 N m.

23. [Kinematics] A crate speeds up from 3 m/s to 18 m/s in 5 s. What is its acceleration?
   A. 3.00 m/s^2
   B. 3.75 m/s^2
   C. 4.50 m/s^2
   D. 3.30 m/s^2
   **Answer: A** — a = (v-u)/t = (18-3)/5 = 3 m/s^2.

24. [Kinematics] A projectile is launched with vertical component 40 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A. 64 m
   B. 80 m
   C. 32 m
   D. 48 m
   **Answer: B** — Height = u_y^2/(2g) = 40^2/20 = 80 m.

25. [Kinematics] In a class test, a bus starts at 5 m/s and accelerates at 3 m/s^2 for 5 s. What is its final speed?
   A. 10 m/s
   B. 15 m/s
   C. 20 m/s
   D. 25 m/s
   **Answer: C** — v = u+at = 5+3x5 = 20 m/s.

26. [Dynamics and Newton's Laws] Friction between a sliding box and floor acts:
   A. downward into the floor surface
   B. upward away from the floor
   C. opposite to the box's sliding direction
   D. along the box's sliding direction
   **Answer: C** — Kinetic friction opposes relative sliding.

27. [Gravitation] Planet sample 4 has 8 times Earth mass and 2 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A. 20 m/s^2
   B. 40 m/s^2
   C. 10 m/s^2
   D. 30 m/s^2
   **Answer: A** — g scales as M/R^2: 10x8/2^2 = 20 m/s^2.

28. [Momentum] In a perfectly inelastic collision, which quantity is conserved?
   A. total kinetic energy of system
   B. total momentum of the system
   C. speed of each colliding object
   D. kinetic energy of each object
   **Answer: B** — Objects stick; momentum conserved, KE not conserved.

29. [Kinematics] In a class test, a projectile is launched at 12 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A. 14.40 m
   B. 15.84 m
   C. 18.72 m
   D. 12.96 m
   **Answer: A** — Range = u^2 sin90/g = 12^2/10 = 14.4 m.

30. [Units and Measurement] How many significant figures are in the measurement 0.00450 m?
   A. 5 significant figures
   B. 2 significant figures
   C. 3 significant figures
   D. 4 significant figures
   **Answer: C** — Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

31. [Dynamics and Newton's Laws] A 8 kg box slides on a floor with kinetic friction coefficient 0.5, g = 10 m/s^2. What is friction force?
   A. 20 N
   B. 40 N
   C. 60 N
   D. 80 N
   **Answer: B** — Friction = mu mg = 0.5x8x10 = 40 N.

32. [Rotational Motion] Hard item: a solid cylinder mass 5 kg radius 0.20 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A. 4.167 m/s^2
   B. 3.333 m/s^2
   C. 5.000 m/s^2
   D. 3.667 m/s^2
   **Answer: B** — For this shape a = 0.667 g sin30 = 0.667x10x0.5 = 3.33333 m/s^2.

33. [Gravitation] For a circular orbit, GM/r = 20250000 m^2/s^2. What is orbital speed?
   A. 6750 m/s
   B. 3375 m/s
   C. 5625 m/s
   D. 4500 m/s
   **Answer: D** — v = sqrt(GM/r) = sqrt(20250000) = 4500 m/s.

34. [Kinematics] Two trains approach each other at 6 m/s and 4 m/s. What is their relative speed of approach?
   A. 2.50 m/s
   B. 5.00 m/s
   C. 10.00 m/s
   D. 15.00 m/s
   **Answer: C** — Approaching speeds add: 6+4 = 10 m/s.

35. [Thermodynamics Basics] A Carnot engine works between 650 K and 300 K. What is maximum efficiency?
   A. 58.85 %
   B. 53.85 %
   C. 68.85 %
   D. 38.85 %
   **Answer: B** — Efficiency = (1-Tc/Th)x100 = (1-300/650)x100 = 53.8462%.

36. [Momentum] In a class test, a 3 kg ball at 14 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A. 12.50 m/s
   B. 5.00 m/s
   C. 10.00 m/s
   D. 7.50 m/s
   **Answer: C** — Momentum: 3x14 = 3x4+3v2, so v2 = 10 m/s.

37. [Optics Basics] For a prism trial 2, refractive index to air is 1.414. Using sin(c)=1/n, what is critical angle?
   A. 15 degrees
   B. 30 degrees
   C. 60 degrees
   D. 45 degrees
   **Answer: D** — sin(c) = 1/1.414, giving c = 45 degrees.

38. [Kinematics] A stone is dropped from rest, g = 10 m/s^2. What is its speed after 2 s, ignoring air resistance?
   A. 18 m/s
   B. 24 m/s
   C. 16 m/s
   D. 20 m/s
   **Answer: D** — v = gt = 10x2 = 20 m/s.

39. [Kinematics] For revision practice, a bus starts at 3 m/s and accelerates at 1 m/s^2 for 5 s. What is its final speed?
   A. 10.0 m/s
   B. 4.0 m/s
   C. 6.0 m/s
   D. 8.0 m/s
   **Answer: D** — v = u+at = 3+1x5 = 8 m/s.

40. [Fluids] Water flows at 5 m/s in a pipe, then pipe area becomes 1/5 of original. What is new speed?
   A. 25.00 m/s
   B. 27.50 m/s
   C. 31.25 m/s
   D. 37.50 m/s
   **Answer: A** — Continuity Av constant: area divided by 5, speed multiplied by 5: 25 m/s.

41. [Electricity and Magnetism Basics] A wire length 0.4 m carrying 4 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A. 1.0 N
   B. 0.8 N
   C. 1.2 N
   D. 0.6 N
   **Answer: B** — F = BIL = 0.5x4x0.4 = 0.8 N.

42. [Thermodynamics Basics] A gas at pressure 140 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A. 224 kPa
   B. 112 kPa
   C. 168 kPa
   D. 280 kPa
   **Answer: D** — Boyle: P2 = P1V1/V2 = 140x4/2 = 280 kPa.

43. [Work, Energy and Power] In a class test, an engine exerts 150 N while moving at 8 m/s in force direction. What power does it deliver?
   A. 600.0 W
   B. 1800.0 W
   C. 1200.0 W
   D. 2400.0 W
   **Answer: C** — P = Fv = 150x8 = 1200 W.

44. [Kinematics] A ball thrown upward, ignoring air resistance, at its highest point has:
   A. zero velocity but downward acceleration
   B. maximum velocity and zero acceleration
   C. downward velocity and upward acceleration
   D. zero velocity and zero acceleration
   **Answer: A** — Gravity still accelerates it downward even when instant velocity is zero.

45. [Kinematics] In a class test, a stone is dropped from rest, g = 10 m/s^2. What is its speed after 3 s, ignoring air resistance?
   A. 36 m/s
   B. 24 m/s
   C. 27 m/s
   D. 30 m/s
   **Answer: D** — v = gt = 10x3 = 30 m/s.

46. [Waves and Sound] Two tuning forks frequencies 490 Hz and 494 Hz sound together. What is beat frequency?
   A. 4.0 Hz
   B. 3.2 Hz
   C. 3.6 Hz
   D. 4.8 Hz
   **Answer: A** — Beat frequency = |494-490| = 4 Hz.

47. [Waves and Sound] In a class test, two tuning forks frequencies 500 Hz and 505 Hz sound together. What is beat frequency?
   A. 4.5 Hz
   B. 6.0 Hz
   C. 4.0 Hz
   D. 5.0 Hz
   **Answer: D** — Beat frequency = |505-500| = 5 Hz.

48. [Dynamics and Newton's Laws] A spring of constant 250 N/m is stretched by 0.2 m. What force does it exert?
   A. 100.0 N
   B. 60.0 N
   C. 50.0 N
   D. 75.0 N
   **Answer: C** — F = kx = 250x0.2 = 50 N.

49. [Gravitation] In a class test, planet sample 7 has 4 times Earth mass and 2 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A. 5.0 m/s^2
   B. 15.0 m/s^2
   C. 10.0 m/s^2
   D. 20.0 m/s^2
   **Answer: C** — g scales as M/R^2: 10x4/2^2 = 10 m/s^2.

50. [Rotational Motion] A shaft rotates at 8 revolutions per second. What is angular velocity, using pi = 3.14?
   A. 45.22 rad/s
   B. 50.24 rad/s
   C. 60.29 rad/s
   D. 40.19 rad/s
   **Answer: B** — omega = 2 pi f = 2x3.14x8 = 50.24 rad/s.

51. [Electricity and Magnetism Basics] Distance between two point charges in setup 6 is divided by 3, charges unchanged. Electrostatic force becomes:
   A. 1/9 of original force
   B. 3 times original force
   C. 9 times original force
   D. 1/3 of original force
   **Answer: C** — Coulomb inverse square law: factor 3^2 = 9.

52. [Gravitation] A 3 kg instrument is taken to a planet where g = 5 m/s^2. What is its weight there?
   A. 6.0 N
   B. 9.0 N
   C. 15.0 N
   D. 12.0 N
   **Answer: C** — Weight = mg = 3x5 = 15 N; mass stays 3 kg.

53. [Work, Energy and Power] A spring constant 800 N/m is compressed 0.3 m. How much elastic potential energy is stored?
   A. 54.0 J
   B. 36.0 J
   C. 72.0 J
   D. 43.2 J
   **Answer: B** — E = (1/2)kx^2 = 0.5x800x0.3^2 = 36 J.

54. [Electricity and Magnetism Basics] An appliance on 12 V supply draws 2 A. What electrical power does it use?
   A. 36.0 W
   B. 6.0 W
   C. 24.0 W
   D. 12.0 W
   **Answer: C** — P = VI = 12x2 = 24 W.

55. [Gravitation] A satellite orbit radius becomes 16 times larger around same planet; original period was 8 hours. What is new period?
   A. 409.6 hours
   B. 512.0 hours
   C. 460.8 hours
   D. 614.4 hours
   **Answer: B** — T proportional to r^(3/2): factor 16^1.5 = 64, period = 8x64 = 512 hours.

56. [Optics Basics] A convex lens focal length 15 cm has object 45 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A. 22.50 cm
   B. 13.50 cm
   C. 18.00 cm
   D. 9.00 cm
   **Answer: A** — 1/v = 1/15-1/45, so v = 22.5 cm.

57. [Work, Energy and Power] If the speed of a moving object doubles, its kinetic energy becomes:
   A. the same as it was before
   B. two times as large as before
   C. eight times as large as before
   D. four times as large as before
   **Answer: D** — KE depends on v^2, so doubling v quadruples KE.

58. [Waves and Sound] In a class test, a source emitting 700 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A. 933.30 Hz
   B. 1167.00 Hz
   C. 777.80 Hz
   D. 1556.00 Hz
   **Answer: C** — f' = f v/(v-vs) = 700x340/306 = 777.778 Hz.

59. [Rotational Motion] In a class test, a shaft rotates at 2 revolutions per second. What is angular velocity, using pi = 3.14?
   A. 11.30 rad/s
   B. 15.07 rad/s
   C. 12.56 rad/s
   D. 10.05 rad/s
   **Answer: C** — omega = 2 pi f = 2x3.14x2 = 12.56 rad/s.

60. [Units and Measurement] A delivery vehicle travels at 36 km/h on a straight road. What is this speed in m/s?
   A. 20.0 m/s
   B. 10.0 m/s
   C. 5.0 m/s
   D. 15.0 m/s
   **Answer: B** — Divide by 3.6: 36/3.6 = 10 m/s.

61. [Rotational Motion] A door is easier to open by pushing:
   A. close to hinges, perpendicular to door
   B. far from hinges, parallel to door
   C. at hinges, along the door
   D. far from hinges, perpendicular to door
   **Answer: D** — Larger lever arm and perpendicular force give larger torque.

62. [Dynamics and Newton's Laws] In a class test, a 6 kg box slides on a floor with kinetic friction coefficient 0.3, g = 10 m/s^2. What is friction force?
   A. 27.0 N
   B. 18.0 N
   C. 36.0 N
   D. 9.0 N
   **Answer: B** — Friction = mu mg = 0.3x6x10 = 18 N.

63. [Waves and Sound] For revision practice, a source emitting 750 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A. 833.30 Hz
   B. 1667.00 Hz
   C. 1000.00 Hz
   D. 1250.00 Hz
   **Answer: A** — f' = f v/(v-vs) = 750x340/306 = 833.333 Hz.

64. [Dynamics and Newton's Laws] A 3 kg crate is pushed with 40 N against 10 N friction. What is its acceleration?
   A. 5.00 m/s^2
   B. 10.00 m/s^2
   C. 7.50 m/s^2
   D. 12.50 m/s^2
   **Answer: B** — Net force = 40-10 = 30 N; a = 30/3 = 10 m/s^2.

65. [Rotational Motion] A solid disc and hoop of same mass and radius roll down same incline. Which reaches bottom first?
   A. both together, with same acceleration
   B. the solid disc, with smaller moment of inertia
   C. neither, both slide without rolling
   D. the hoop, with larger moment of inertia
   **Answer: B** — Smaller I means more energy into translation, faster descent.

66. [Units and Measurement] A laboratory bench is 250 cm long. What is its length in metres?
   A. 3.750 m
   B. 1.875 m
   C. 3.125 m
   D. 2.500 m
   **Answer: D** — Divide centimetres by 100: 250/100 = 2.5 m.

67. [Fluids] In a class test, an object displaces 0.04 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A. 240 N
   B. 560 N
   C. 400 N
   D. 720 N
   **Answer: C** — Upthrust = rho V g = 1000x0.04x10 = 400 N.

68. [Electricity and Magnetism Basics] Earth wire in a plug is a safety feature that:
   A. increases voltage supplied to appliance
   B. carries fault current safely to ground
   C. stores charge for appliance use
   D. carries normal current to appliance
   **Answer: B** — Earth wire provides low-resistance fault path to ground.

69. [Fluids] Water density 1000 kg/m^3 speeds from 2 m/s to 4 m/s at same height in pipe sample 1. By how much does pressure fall?
   A. 9000 Pa
   B. 4500 Pa
   C. 6000 Pa
   D. 7500 Pa
   **Answer: C** — Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(4^2-2^2) = 6000 Pa.

70. [Fluids] What extra pressure does water density 1000 kg/m^3 give at depth 2 m, g = 10 m/s^2?
   A. 5000.0 Pa
   B. 1.0e+04 Pa
   C. 3.0e+04 Pa
   D. 2.0e+04 Pa
   **Answer: D** — delta P = rho g h = 1000x10x2 = 20000 Pa.

71. [Units and Measurement] In a class test, a delivery vehicle travels at 126 km/h on a straight road. What is this speed in m/s?
   A. 52.5 m/s
   B. 35.0 m/s
   C. 70.0 m/s
   D. 17.5 m/s
   **Answer: B** — Divide by 3.6: 126/3.6 = 35 m/s.

72. [Thermodynamics Basics] A steel rod length 20 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A. 18.0 mm
   B. 13.2 mm
   C. 12.0 mm
   D. 15.0 mm
   **Answer: C** — delta L = alpha L delta T = 12x10^-6x20x50 m = 12 mm.

73. [Gravitation] In a class test, a satellite orbit radius becomes 4 times larger around same planet; original period was 5 hours. What is new period?
   A. 40 hours
   B. 32 hours
   C. 36 hours
   D. 48 hours
   **Answer: A** — T proportional to r^(3/2): factor 4^1.5 = 8, period = 5x8 = 40 hours.

74. [Thermodynamics Basics] A gas volume 7 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A. 11.550 litres
   B. 13.650 litres
   C. 9.450 litres
   D. 10.500 litres
   **Answer: D** — Charles: V2 = V1T2/T1 = 7x450/300 = 10.5 litres.

75. [Thermodynamics Basics] In a class test, a gas at pressure 120 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A. 240.0 kPa
   B. 192.0 kPa
   C. 96.0 kPa
   D. 144.0 kPa
   **Answer: A** — Boyle: P2 = P1V1/V2 = 120x4/2 = 240 kPa.

76. [Gravitation] In a class test, a 8 kg instrument is taken to a planet where g = 6 m/s^2. What is its weight there?
   A. 19.2 N
   B. 28.8 N
   C. 38.4 N
   D. 48.0 N
   **Answer: D** — Weight = mg = 8x6 = 48 N; mass stays 8 kg.

77. [Kinematics] In projectile motion with no air resistance, the horizontal component of velocity:
   A. decreases to zero at the top point
   B. stays constant throughout the flight
   C. changes direction at the top point
   D. increases because of gravity acting
   **Answer: B** — No horizontal force acts, so horizontal velocity is constant.

78. [Optics Basics] Shadows form because light:
   A. reflects from every surface equally
   B. bends around every object easily
   C. travels in straight lines in uniform medium
   D. is absorbed by air completely
   **Answer: C** — Rectilinear propagation causes shadows.

79. [Work, Energy and Power] When a ball falls and air resistance is ignored, its mechanical energy:
   A. increases while potential energy falls
   B. stays constant while KE increases
   C. decreases while kinetic energy rises
   D. becomes zero at the ground level
   **Answer: B** — GPE converts to KE; total mechanical energy is conserved.

80. [Optics Basics] Light wavelength in vacuum is 500 nm in measurement 6; c = 3.0x10^8 m/s. What is frequency?
   A. 4.5e+14 Hz
   B. 6.0e+14 Hz
   C. 7.5e+14 Hz
   D. 3.0e+14 Hz
   **Answer: B** — f = c/lambda = 3.0x10^8/(500x10^-9) = 6e+14 Hz.

81. [Work, Energy and Power] A 3 kg object falls 45 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A. 30 m/s
   B. 36 m/s
   C. 24 m/s
   D. 27 m/s
   **Answer: A** — mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x45) = 30 m/s.

82. [Electricity and Magnetism Basics] In a class test, distance between two point charges in setup 1 is divided by 2, charges unchanged. Electrostatic force becomes:
   A. 2 times original force
   B. 1/2 of original force
   C. 4 times original force
   D. 1/4 of original force
   **Answer: C** — Coulomb inverse square law: factor 2^2 = 4.

83. [Rotational Motion] A point 0.5 m from axis has angular acceleration 16 rad/s^2. What is tangential acceleration?
   A. 11.20 m/s^2
   B. 14.40 m/s^2
   C. 4.80 m/s^2
   D. 8.00 m/s^2
   **Answer: D** — a_t = r alpha = 0.5x16 = 8 m/s^2.

84. [Gravitation] For revision practice, a 2 kg instrument is taken to a planet where g = 4 m/s^2. What is its weight there?
   A. 6.4 N
   B. 3.2 N
   C. 8.0 N
   D. 4.8 N
   **Answer: C** — Weight = mg = 2x4 = 8 N; mass stays 2 kg.

85. [Fluids] In a class test, what extra pressure does water density 1000 kg/m^3 give at depth 6 m, g = 10 m/s^2?
   A. 1.5e+04 Pa
   B. 3.0e+04 Pa
   C. 6.0e+04 Pa
   D. 9.0e+04 Pa
   **Answer: C** — delta P = rho g h = 1000x10x6 = 60000 Pa.

86. [Units and Measurement] Two perpendicular forces of 15 N and 20 N act on a block. What is the size of their resultant force?
   A. 12.50 N
   B. 25.00 N
   C. 37.50 N
   D. 6.25 N
   **Answer: B** — Resultant = sqrt(15^2+20^2) = 25 N by Pythagoras.

87. [Rotational Motion] For revision practice, a shaft rotates at 6 revolutions per second. What is angular velocity, using pi = 3.14?
   A. 45.22 rad/s
   B. 30.14 rad/s
   C. 33.91 rad/s
   D. 37.68 rad/s
   **Answer: D** — omega = 2 pi f = 2x3.14x6 = 37.68 rad/s.

88. [Thermodynamics Basics] Specific heat capacity of a substance is energy needed to:
   A. melt 1 kg at melting point
   B. raise 1 kg by 1 kelvin temperature
   C. raise 1 gram by 100 kelvin
   D. boil 1 kg at boiling point
   **Answer: B** — c is energy per kg per kelvin.

89. [Optics Basics] For a gem sample trial 7, refractive index to air is 2.0. Using sin(c)=1/n, what is critical angle?
   A. 30 degrees
   B. 15 degrees
   C. 45 degrees
   D. 60 degrees
   **Answer: A** — sin(c) = 1/2.0, giving c = 30 degrees.

90. [Thermodynamics Basics] In a class test, a gas volume 3 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A. 5.85 litres
   B. 4.05 litres
   C. 4.95 litres
   D. 4.50 litres
   **Answer: D** — Charles: V2 = V1T2/T1 = 3x450/300 = 4.5 litres.

91. [Rotational Motion] A solid disc mass 4 kg radius 1 m rotates about centre. What is its moment of inertia?
   A. 0.8 kg m^2
   B. 2.0 kg m^2
   C. 1.2 kg m^2
   D. 1.6 kg m^2
   **Answer: B** — I = (1/2)MR^2 = 0.5x4x1^2 = 2 kg m^2.

92. [Electricity and Magnetism Basics] For revision practice, distance between two point charges in setup 2 is divided by 3, charges unchanged. Electrostatic force becomes:
   A. 1/3 of original force
   B. 1/9 of original force
   C. 3 times original force
   D. 9 times original force
   **Answer: D** — Coulomb inverse square law: factor 3^2 = 9.

93. [Optics Basics] A lens focal length is 20 cm. What is its power in dioptres?
   A. 9 dioptres
   B. 3 dioptres
   C. 5 dioptres
   D. 7 dioptres
   **Answer: C** — P = 1/f in metres = 1/0.2 = 5 dioptres.

94. [Kinematics] In a class test, a projectile is launched with vertical component 10 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A. 2 m
   B. 5 m
   C. 3 m
   D. 4 m
   **Answer: B** — Height = u_y^2/(2g) = 10^2/20 = 5 m.

95. [Rotational Motion] A flywheel has moment of inertia 3 kg m^2 and angular velocity 6 rad/s. What is rotational kinetic energy?
   A. 54.00 J
   B. 81.00 J
   C. 108.00 J
   D. 64.80 J
   **Answer: A** — E = (1/2)I omega^2 = 0.5x3x6^2 = 54 J.

96. [Work, Energy and Power] In a class test, a spring constant 300 N/m is compressed 0.2 m. How much elastic potential energy is stored?
   A. 12.00 J
   B. 7.20 J
   C. 9.00 J
   D. 6.00 J
   **Answer: D** — E = (1/2)kx^2 = 0.5x300x0.2^2 = 6 J.

97. [Work, Energy and Power] For revision practice, a spring constant 200 N/m is compressed 0.1 m. How much elastic potential energy is stored?
   A. 1.2 J
   B. 1.5 J
   C. 2.0 J
   D. 1.0 J
   **Answer: D** — E = (1/2)kx^2 = 0.5x200x0.1^2 = 1 J.

98. [Kinematics] A student asks: a bus starts at 6 m/s and accelerates at 4 m/s^2 for 5 s. What is its final speed?
   A. 19.5 m/s
   B. 32.5 m/s
   C. 26.0 m/s
   D. 13.0 m/s
   **Answer: C** — v = u+at = 6+4x5 = 26 m/s.

99. [Momentum] Momentum is a vector quantity because it depends on:
   A. energy and mass with direction
   B. mass and speed with no direction
   C. mass and velocity with its direction
   D. force and time with no direction
   **Answer: C** — p = mv and velocity has direction.

100. [Fluids] For revision practice, an object displaces 0.06 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A. 360.0 N
   B. 840.0 N
   C. 1080.0 N
   D. 600.0 N
   **Answer: D** — Upthrust = rho V g = 1000x0.06x10 = 600 N.

101. [Work, Energy and Power] A 5 kg load is lifted 6 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A. 375 J
   B. 300 J
   C. 450 J
   D. 330 J
   **Answer: B** — GPE = mgh = 5x10x6 = 300 J.

102. [Momentum] A gun recoils backward when fired because:
   A. total momentum must remain conserved
   B. air resistance pushes gun backward
   C. powder pushes gun backward directly
   D. bullet pulls gun backward by gravity
   **Answer: A** — Bullet forward momentum is balanced by gun backward momentum.

103. [Dynamics and Newton's Laws] A rider moves in a circle of radius 5 m at 12 m/s. What is centripetal acceleration?
   A. 28.80 m/s^2
   B. 11.52 m/s^2
   C. 17.28 m/s^2
   D. 23.04 m/s^2
   **Answer: A** — a = v^2/r = 12^2/5 = 28.8 m/s^2 toward centre.

104. [Work, Energy and Power] A student asks: a spring constant 600 N/m is compressed 0.1 m. How much elastic potential energy is stored?
   A. 3.0 J
   B. 4.5 J
   C. 6.0 J
   D. 3.6 J
   **Answer: A** — E = (1/2)kx^2 = 0.5x600x0.1^2 = 3 J.

105. [Gravitation] For revision practice, planet sample 1 has 4 times Earth mass and 2 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A. 20.0 m/s^2
   B. 5.0 m/s^2
   C. 15.0 m/s^2
   D. 10.0 m/s^2
   **Answer: D** — g scales as M/R^2: 10x4/2^2 = 10 m/s^2.

106. [Thermodynamics Basics] In a class test, a steel rod length 30 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A. 19.8 mm
   B. 18.0 mm
   C. 22.5 mm
   D. 27.0 mm
   **Answer: B** — delta L = alpha L delta T = 12x10^-6x30x50 m = 18 mm.

107. [Dynamics and Newton's Laws] For revision practice, a 9 kg box slides on a floor with kinetic friction coefficient 0.2, g = 10 m/s^2. What is friction force?
   A. 27.0 N
   B. 36.0 N
   C. 9.0 N
   D. 18.0 N
   **Answer: D** — Friction = mu mg = 0.2x9x10 = 18 N.

108. [Electricity and Magnetism Basics] Capacitor in a circuit mainly:
   A. increases resistance of whole circuit
   B. creates electric charge from nothing
   C. converts AC to DC by itself
   D. stores electric charge and energy
   **Answer: D** — Capacitors store charge separated by insulator.

109. [Dynamics and Newton's Laws] What net force accelerates a 6 kg sledge at 3 m/s^2?
   A. 18.0 N
   B. 10.8 N
   C. 25.2 N
   D. 32.4 N
   **Answer: A** — F = ma = 6x3 = 18 N.

110. [Gravitation] Circular orbit speed at a planet surface is 6000 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A. 8484.000 m/s
   B. 1.27e+04 m/s
   C. 1.70e+04 m/s
   D. 1.02e+04 m/s
   **Answer: A** — v_escape = sqrt(2) v_orbit = 1.414x6000 = 8484 m/s.

111. [Momentum] A 2 kg trolley speeds up from 8 m/s to 13 m/s in same direction. What is its momentum change size?
   A. 15.0 kg m/s
   B. 2.50 kg m/s
   C. 5.00 kg m/s
   D. 10.0 kg m/s
   **Answer: D** — Delta p = m(v-u) = 2x5 = 10 kg m/s.

112. [Optics Basics] An object height 3 cm forms image with magnification 3. What is image height?
   A. 8.10 cm
   B. 9.90 cm
   C. 9.00 cm
   D. 11.70 cm
   **Answer: C** — Image height = magnification x object height = 3x3 = 9 cm.

113. [Optics Basics] In a class test, an object height 6 cm forms image with magnification 3. What is image height?
   A. 19.8 cm
   B. 18.0 cm
   C. 23.4 cm
   D. 16.2 cm
   **Answer: B** — Image height = magnification x object height = 3x6 = 18 cm.

114. [Rotational Motion] In a class test, a flywheel has moment of inertia 2 kg m^2 and angular velocity 12 rad/s. What is rotational kinetic energy?
   A. 144.0 J
   B. 288.0 J
   C. 172.8 J
   D. 216.0 J
   **Answer: A** — E = (1/2)I omega^2 = 0.5x2x12^2 = 144 J.

115. [Rotational Motion] A wheel angular velocity rises from 3 rad/s to 15 rad/s in 3 s. What is angular acceleration?
   A. 4.0 rad/s^2
   B. 3.6 rad/s^2
   C. 4.4 rad/s^2
   D. 5.2 rad/s^2
   **Answer: A** — alpha = (15-3)/3 = 4 rad/s^2.

116. [Work, Energy and Power] A person holds a heavy bag still at arm's length. Work done by the person on the bag is:
   A. equal to the weight of the bag
   B. zero, because the bag does not move
   C. negative, because arms get tired
   D. large, because the bag is heavy
   **Answer: B** — Work needs displacement; no movement means no work on the bag.

117. [Thermodynamics Basics] For revision practice, a gas volume 4 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A. 6.0 litres
   B. 7.8 litres
   C. 5.4 litres
   D. 6.6 litres
   **Answer: A** — Charles: V2 = V1T2/T1 = 4x450/300 = 6 litres.

118. [Dynamics and Newton's Laws] In a class test, a rider moves in a circle of radius 5 m at 10 m/s. What is centripetal acceleration?
   A. 20.0 m/s^2
   B. 8.0 m/s^2
   C. 12.0 m/s^2
   D. 16.0 m/s^2
   **Answer: A** — a = v^2/r = 10^2/5 = 20 m/s^2 toward centre.

119. [Units and Measurement] Two perpendicular forces of 12 N and 16 N act on a trolley. What is the size of their resultant force?
   A. 10.0 N
   B. 30.0 N
   C. 5.0 N
   D. 20.0 N
   **Answer: D** — Resultant = sqrt(12^2+16^2) = 20 N by Pythagoras.

120. [Dynamics and Newton's Laws] A student asks: a 5 kg box slides on a floor with kinetic friction coefficient 0.2, g = 10 m/s^2. What is friction force?
   A. 20.0 N
   B. 5.0 N
   C. 15.0 N
   D. 10.0 N
   **Answer: D** — Friction = mu mg = 0.2x5x10 = 10 N.

121. [Units and Measurement] Density is best defined as:
   A. weight contained in each unit area
   B. mass contained in each unit volume
   C. volume contained in each unit mass
   D. force contained in each unit volume
   **Answer: B** — Density rho = m/V, mass per unit volume.

122. [Fluids] A student asks: an object displaces 0.07 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A. 700.0 N
   B. 980.0 N
   C. 1260.0 N
   D. 420.0 N
   **Answer: A** — Upthrust = rho V g = 1000x0.07x10 = 700 N.

123. [Momentum] In a class test, a 6 kg trolley at 6 m/s sticks to a 2 kg trolley moving at -3 m/s. What is common velocity?
   A. 6.75 m/s
   B. 2.25 m/s
   C. 3.75 m/s
   D. 5.25 m/s
   **Answer: C** — Momentum conserved: v = (6x6+2x-3)/8 = 3.75 m/s.

124. [Gravitation] Kepler's third law states that orbital period squared is proportional to:
   A. orbit radius squared for same body
   B. orbit radius cubed for same central body
   C. planet mass cubed for same orbit
   D. satellite mass squared for orbit
   **Answer: B** — T^2 proportional to r^3 around the same body.

125. [Units and Measurement] In a class test, a laboratory bench is 200 cm long. What is its length in metres?
   A. 2.0 m
   B. 2.5 m
   C. 3.0 m
   D. 1.5 m
   **Answer: A** — Divide centimetres by 100: 200/100 = 2 m.

126. [Kinematics] A cyclist covers 70 m in 7 s at steady speed. What is the cyclist's speed?
   A. 10.0 m/s
   B. 18.0 m/s
   C. 6.0 m/s
   D. 14.0 m/s
   **Answer: A** — Speed = distance/time = 70/7 = 10 m/s.

127. [Rotational Motion] Rolling without slipping means the contact point of wheel:
   A. moves backward fastest on ground
   B. moves forward at twice centre speed
   C. is instantaneously at rest on ground
   D. slides forward over the ground
   **Answer: C** — No slipping: contact point instant velocity is zero.

128. [Fluids] In a class test, water flows at 2 m/s in a pipe, then pipe area becomes 1/2 of original. What is new speed?
   A. 5.0 m/s
   B. 6.0 m/s
   C. 4.0 m/s
   D. 4.4 m/s
   **Answer: C** — Continuity Av constant: area divided by 2, speed multiplied by 2: 4 m/s.

129. [Work, Energy and Power] In a class test, a 3 kg load is lifted 4 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A. 180 J
   B. 132 J
   C. 150 J
   D. 120 J
   **Answer: D** — GPE = mgh = 3x10x4 = 120 J.

130. [Work, Energy and Power] For revision practice, a 6 kg load is lifted 7 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A. 462 J
   B. 525 J
   C. 630 J
   D. 420 J
   **Answer: D** — GPE = mgh = 6x10x7 = 420 J.

131. [Fluids] For revision practice, what extra pressure does water density 1000 kg/m^3 give at depth 8 m, g = 10 m/s^2?
   A. 8.0e+04 Pa
   B. 4.0e+04 Pa
   C. 1.2e+05 Pa
   D. 2.0e+04 Pa
   **Answer: A** — delta P = rho g h = 1000x10x8 = 80000 Pa.

132. [Fluids] A force of 350 N acts on area 0.5 m^2. What pressure is produced?
   A. 910 Pa
   B. 630 Pa
   C. 700 Pa
   D. 770 Pa
   **Answer: C** — P = F/A = 350/0.5 = 700 Pa.

133. [Work, Energy and Power] Power is best defined as:
   A. total work done by a machine
   B. rate at which work is done
   C. force multiplied by distance moved
   D. energy stored in a moving body
   **Answer: B** — Power = work/time, the rate of doing work.

134. [Thermodynamics Basics] When a gas expands and does work with no heat input, its internal energy:
   A. stays same, temperature constant
   B. decreases, so temperature falls
   C. becomes zero immediately after
   D. increases, so temperature rises
   **Answer: B** — First law: delta U = Q - W; Q=0, W positive, U falls.

135. [Thermodynamics Basics] A black rough surface is generally a better:
   A. preventer of convection currents
   B. reflector and insulator of radiation
   C. conductor of heat through solid
   D. absorber and emitter of radiation
   **Answer: D** — Dark rough surfaces absorb and emit radiation well.

136. [Fluids] Water flows at 5 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A. 0.050 m^3/s
   B. 0.100 m^3/s
   C. 0.075 m^3/s
   D. 0.125 m^3/s
   **Answer: B** — Q = Av = 0.02x5 = 0.1 m^3/s.

137. [Fluids] In a class test, a force of 300 N acts on area 0.5 m^2. What pressure is produced?
   A. 600 Pa
   B. 660 Pa
   C. 780 Pa
   D. 540 Pa
   **Answer: A** — P = F/A = 300/0.5 = 600 Pa.

138. [Work, Energy and Power] A motor does 1800 J of work in 3 s. What is its power?
   A. 750 W
   B. 300 W
   C. 450 W
   D. 600 W
   **Answer: D** — P = W/t = 1800/3 = 600 W.

139. [Electricity and Magnetism Basics] Resistors 3 ohm and 4 ohm are in series. What is total resistance?
   A. 4.20 ohm
   B. 9.80 ohm
   C. 7.00 ohm
   D. 12.60 ohm
   **Answer: C** — Series resistances add: 3+4 = 7 ohm.

140. [Rotational Motion] Angular velocity is measured in:
   A. revolutions per metre of travel
   B. newtons per metre of torque
   C. metres per second of travel
   D. radians per second of rotation
   **Answer: D** — omega = angle/time, in rad/s.

141. [Waves and Sound] A student asks: a source emitting 450 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A. 500.0 Hz
   B. 1000.0 Hz
   C. 600.0 Hz
   D. 750.0 Hz
   **Answer: A** — f' = f v/(v-vs) = 450x340/306 = 500 Hz.

142. [Kinematics] A vehicle accelerates at 2 m/s^2 from 3 m/s over 18 m. What is its final speed?
   A. 6.750 m/s
   B. 9.000 m/s
   C. 11.250 m/s
   D. 13.500 m/s
   **Answer: B** — v^2 = u^2+2as = 3^2+2x2x18 = 81, so v = 9 m/s.

143. [Waves and Sound] Try this practice item: a source emitting 500 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A. 833.30 Hz
   B. 1111.00 Hz
   C. 666.70 Hz
   D. 555.60 Hz
   **Answer: D** — f' = f v/(v-vs) = 500x340/306 = 555.556 Hz.

144. [Work, Energy and Power] For revision practice, an engine exerts 175 N while moving at 4 m/s in force direction. What power does it deliver?
   A. 1400.0 W
   B. 350.0 W
   C. 700.0 W
   D. 1050.0 W
   **Answer: C** — P = Fv = 175x4 = 700 W.

145. [Kinematics] Average speed for a whole journey is calculated as:
   A. final speed divided by total time
   B. total displacement divided by speed
   C. sum of speeds divided by distance
   D. total distance divided by total time
   **Answer: D** — Average speed = total distance / total time.

146. [Fluids] A student asks: what extra pressure does water density 1000 kg/m^3 give at depth 5 m, g = 10 m/s^2?
   A. 2.50e+04 Pa
   B. 7.50e+04 Pa
   C. 5.00e+04 Pa
   D. 1.25e+04 Pa
   **Answer: C** — delta P = rho g h = 1000x10x5 = 50000 Pa.

147. [Rotational Motion] In a class test, a solid disc mass 10 kg radius 1 m rotates about centre. What is its moment of inertia?
   A. 4 kg m^2
   B. 5 kg m^2
   C. 2 kg m^2
   D. 3 kg m^2
   **Answer: B** — I = (1/2)MR^2 = 0.5x10x1^2 = 5 kg m^2.

148. [Waves and Sound] A wave frequency is 20 Hz and wavelength 0.5 m. What is wave speed?
   A. 5.00 m/s
   B. 10.00 m/s
   C. 7.50 m/s
   D. 12.50 m/s
   **Answer: B** — v = f lambda = 20x0.5 = 10 m/s.

149. [Electricity and Magnetism Basics] A 12 V battery is connected across a 3 ohm resistor. What current flows?
   A. 4.4 A
   B. 5.2 A
   C. 3.6 A
   D. 4.0 A
   **Answer: D** — I = V/R = 12/3 = 4 A.

150. [Work, Energy and Power] In a class test, a 4 kg object falls 80 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A. 48 m/s
   B. 40 m/s
   C. 32 m/s
   D. 36 m/s
   **Answer: B** — mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x80) = 40 m/s.

151. [Kinematics] Sample 7: a ball is dropped from rest for 3 s, g = 10 m/s^2. How far does it fall?
   A. 54.0 m
   B. 67.5 m
   C. 45.0 m
   D. 90.0 m
   **Answer: C** — Distance = (1/2)gt^2 = 0.5x10x3^2 = 45 m.

152. [Momentum] In an explosion of a stationary object into two parts, the parts move:
   A. in opposite directions with equal speeds always
   B. only the lighter part moves away
   C. in same direction with equal speeds
   D. in opposite directions with equal momentum sizes
   **Answer: D** — Total momentum stays zero, so momenta are equal and opposite.

153. [Kinematics] For revision practice, a stone is dropped from rest, g = 10 m/s^2. What is its speed after 6 s, ignoring air resistance?
   A. 72 m/s
   B. 60 m/s
   C. 48 m/s
   D. 54 m/s
   **Answer: B** — v = gt = 10x6 = 60 m/s.

154. [Dynamics and Newton's Laws] In a class test, what is the weight of a 11 kg machine on Earth, taking g = 10 m/s^2?
   A. 110.0 N
   B. 121.0 N
   C. 137.5 N
   D. 165.0 N
   **Answer: A** — Weight = mg = 11x10 = 110 N.

155. [Units and Measurement] A metal sample has mass 7 kg and volume 0.5 m^3. What is its density?
   A. 14.0 kg/m^3
   B. 12.6 kg/m^3
   C. 16.8 kg/m^3
   D. 11.2 kg/m^3
   **Answer: A** — Density = m/V = 7/0.5 = 14 kg/m^3.

156. [Dynamics and Newton's Laws] A 2 kg mass moves in a circle radius 4 m at 16 m/s. What net centripetal force is needed?
   A. 166.4 N
   B. 115.2 N
   C. 140.8 N
   D. 128.0 N
   **Answer: D** — F = mv^2/r = 2x16^2/4 = 128 N.

157. [Rotational Motion] In a class test, a wheel angular velocity rises from 7 rad/s to 19 rad/s in 3 s. What is angular acceleration?
   A. 3.6 rad/s^2
   B. 4.0 rad/s^2
   C. 4.4 rad/s^2
   D. 5.2 rad/s^2
   **Answer: B** — alpha = (19-7)/3 = 4 rad/s^2.

158. [Work, Energy and Power] For revision practice, a 6 kg object falls 20 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A. 20 m/s
   B. 18 m/s
   C. 24 m/s
   D. 16 m/s
   **Answer: A** — mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x20) = 20 m/s.

159. [Kinematics] In a class test, two trains approach each other at 12 m/s and 5 m/s. What is their relative speed of approach?
   A. 17.00 m/s
   B. 25.50 m/s
   C. 4.25 m/s
   D. 8.50 m/s
   **Answer: A** — Approaching speeds add: 12+5 = 17 m/s.

160. [Thermodynamics Basics] How much heat raises 1 kg of liquid specific heat 4000 J/kg K by 20 K?
   A. 6.4e+04 J
   B. 7.2e+04 J
   C. 9.6e+04 J
   D. 8.0e+04 J
   **Answer: D** — Q = mc delta T = 1x4000x20 = 80000 J.

161. [Electricity and Magnetism Basics] In a class test, resistors 2 ohm and 4 ohm are in series. What is total resistance?
   A. 8.40 ohm
   B. 10.80 ohm
   C. 3.60 ohm
   D. 6.00 ohm
   **Answer: D** — Series resistances add: 2+4 = 6 ohm.

162. [Units and Measurement] In engineering physics, which quantity is a vector?
   A. energy used by a bus engine
   B. speed of a bus on a road
   C. mass of a bus with passengers
   D. velocity of a bus heading north
   **Answer: D** — Velocity has magnitude and direction, so it is a vector.

163. [Dynamics and Newton's Laws] Try this practice item: a 10 kg box slides on a floor with kinetic friction coefficient 0.3, g = 10 m/s^2. What is friction force?
   A. 15 N
   B. 30 N
   C. 45 N
   D. 60 N
   **Answer: B** — Friction = mu mg = 0.3x10x10 = 30 N.

164. [Work, Energy and Power] A force of 70 N pulls a vehicle 8 m at 60 degrees to displacement. How much work is done?
   A. 140.0 J
   B. 280.0 J
   C. 420.0 J
   D. 70.0 J
   **Answer: B** — W = Fs cos60 = 70x8x0.5 = 280 J.

165. [Electricity and Magnetism Basics] In a class test, a capacitor of 50 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A. 500 microcoulombs
   B. 300 microcoulombs
   C. 375 microcoulombs
   D. 250 microcoulombs
   **Answer: D** — Q = CV = 50x5 = 250 microcoulombs.

166. [Work, Energy and Power] A hydroelectric dam mainly converts:
   A. electrical energy to gravitational potential
   B. gravitational potential energy to electrical energy
   C. chemical energy to sound energy only
   D. nuclear energy to light energy only
   **Answer: B** — Falling water turns GPE into KE then electrical energy.

167. [Units and Measurement] A length whose true value is 90 cm is measured as 92 cm. What is the percentage error?
   A. 12.220 %
   B. 27.220 %
   C. 2.222 %
   D. 7.222 %
   **Answer: C** — Percentage error = 2/90 x 100 = 2.22222%.

168. [Electricity and Magnetism Basics] In a class test, a 18 V battery is connected across a 3 ohm resistor. What current flows?
   A. 7.8 A
   B. 6.0 A
   C. 5.4 A
   D. 6.6 A
   **Answer: B** — I = V/R = 18/3 = 6 A.

169. [Momentum] For revision practice, a 3 kg trolley at 8 m/s sticks to a 1 kg trolley moving at -3 m/s. What is common velocity?
   A. 3.15 m/s
   B. 7.35 m/s
   C. 9.45 m/s
   D. 5.25 m/s
   **Answer: D** — Momentum conserved: v = (3x8+1x-3)/4 = 5.25 m/s.

170. [Rotational Motion] A force of 20 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A. 10 N m
   B. 15 N m
   C. 20 N m
   D. 5.0 N m
   **Answer: A** — Torque = Fr = 20x0.5 = 10 N m.

171. [Dynamics and Newton's Laws] A 3 kg sledge is on a 30 degree slope, g = 10 m/s^2. What is weight component down slope, using sin30 = 0.5?
   A. 18.0 N
   B. 12.0 N
   C. 15.0 N
   D. 13.5 N
   **Answer: C** — Component = mg sin(theta) = 3x10x0.5 = 15 N.

172. [Fluids] Try this practice item: what extra pressure does water density 1000 kg/m^3 give at depth 4 m, g = 10 m/s^2?
   A. 1.0e+04 Pa
   B. 2.0e+04 Pa
   C. 6.0e+04 Pa
   D. 4.0e+04 Pa
   **Answer: D** — delta P = rho g h = 1000x10x4 = 40000 Pa.

173. [Rotational Motion] In a class test, a force of 15 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A. 7.500 N m
   B. 11.25 N m
   C. 15.00 N m
   D. 3.750 N m
   **Answer: A** — Torque = Fr = 15x0.5 = 7.5 N m.

174. [Units and Measurement] In a class test, how many significant figures are in the measurement 3.40 m?
   A. 5 significant figures
   B. 2 significant figures
   C. 3 significant figures
   D. 4 significant figures
   **Answer: C** — Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

175. [Work, Energy and Power] A force of 40 N pulls a trolley 5 m at 60 degrees to displacement. How much work is done?
   A. 25.0 J
   B. 50.0 J
   C. 100.0 J
   D. 150.0 J
   **Answer: C** — W = Fs cos60 = 40x5x0.5 = 100 J.

176. [Kinematics] For revision practice, a projectile is launched with vertical component 20 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A. 20.0 m
   B. 12.0 m
   C. 16.0 m
   D. 8.0 m
   **Answer: A** — Height = u_y^2/(2g) = 20^2/20 = 20 m.

177. [Waves and Sound] For revision practice, a vibrating source makes 6 cycles per second. What is its period?
   A. 0.16670 s
   B. 0.33330 s
   C. 0.08333 s
   D. 0.25000 s
   **Answer: A** — T = 1/f = 1/6 = 0.166667 s.

178. [Kinematics] In a class test, sample 2: a ball is dropped from rest for 3 s, g = 10 m/s^2. How far does it fall?
   A. 54.0 m
   B. 67.5 m
   C. 90.0 m
   D. 45.0 m
   **Answer: D** — Distance = (1/2)gt^2 = 0.5x10x3^2 = 45 m.

179. [Work, Energy and Power] A machine receives 300 J and gives 210 J useful output. What is its efficiency?
   A. 70 %
   B. 80 %
   C. 90 %
   D. 60 %
   **Answer: A** — Efficiency = 210/300 x 100 = 70%.

180. [Kinematics] A student asks: a projectile is launched with vertical component 35 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A. 49.00 m
   B. 61.25 m
   C. 24.50 m
   D. 36.75 m
   **Answer: B** — Height = u_y^2/(2g) = 35^2/20 = 61.25 m.

181. [Gravitation] A student asks: planet sample 3 has 2 times Earth mass and 1 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A. 10 m/s^2
   B. 20 m/s^2
   C. 30 m/s^2
   D. 40 m/s^2
   **Answer: B** — g scales as M/R^2: 10x2/1^2 = 20 m/s^2.

182. [Kinematics] Try this practice item: a bus starts at 9 m/s and accelerates at 3 m/s^2 for 5 s. What is its final speed?
   A. 18 m/s
   B. 24 m/s
   C. 30 m/s
   D. 12 m/s
   **Answer: B** — v = u+at = 9+3x5 = 24 m/s.

183. [Fluids] Try this practice item: an object displaces 0.03 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A. 300 N
   B. 540 N
   C. 180 N
   D. 420 N
   **Answer: A** — Upthrust = rho V g = 1000x0.03x10 = 300 N.

184. [Units and Measurement] In a class test, a length whose true value is 60 cm is measured as 63 cm. What is the percentage error?
   A. 10.0 %
   B. 15.0 %
   C. 30.0 %
   D. 5.0 %
   **Answer: D** — Percentage error = 3/60 x 100 = 5%.

185. [Gravitation] Two masses of 35 kg and 40 kg have separation multiplied by 4, masses unchanged. New gravitational force is:
   A. 4 times original force
   B. 16 times original force
   C. 1/4 of original force
   D. 1/16 of original force
   **Answer: D** — Inverse square law: factor 1/4^2 = 1/16.

186. [Kinematics] For revision practice, two trains approach each other at 11 m/s and 4 m/s. What is their relative speed of approach?
   A. 15.00 m/s
   B. 22.50 m/s
   C. 3.75 m/s
   D. 7.50 m/s
   **Answer: A** — Approaching speeds add: 11+4 = 15 m/s.

187. [Gravitation] In a class test, circular orbit speed at a planet surface is 5500 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A. 9332.000 m/s
   B. 1.17e+04 m/s
   C. 1.56e+04 m/s
   D. 7777.000 m/s
   **Answer: D** — v_escape = sqrt(2) v_orbit = 1.414x5500 = 7777 m/s.

188. [Units and Measurement] A liquid has density 0.8 g/cm^3. What is this density in kg/m^3?
   A. 480 kg/m^3
   B. 640 kg/m^3
   C. 800 kg/m^3
   D. 320 kg/m^3
   **Answer: C** — Multiply g/cm^3 by 1000: 0.8 x 1000 = 800 kg/m^3.

189. [Dynamics and Newton's Laws] For revision practice, what is the weight of a 5 kg machine on Earth, taking g = 10 m/s^2?
   A. 75.0 N
   B. 55.0 N
   C. 50.0 N
   D. 62.5 N
   **Answer: C** — Weight = mg = 5x10 = 50 N.

190. [Work, Energy and Power] Try this practice item: a spring constant 700 N/m is compressed 0.2 m. How much elastic potential energy is stored?
   A. 16.8 J
   B. 21.0 J
   C. 28.0 J
   D. 14.0 J
   **Answer: D** — E = (1/2)kx^2 = 0.5x700x0.2^2 = 14 J.

191. [Units and Measurement] In a class test, a liquid has density 1.0 g/cm^3. What is this density in kg/m^3?
   A. 1000.0 kg/m^3
   B. 600.0 kg/m^3
   C. 800.0 kg/m^3
   D. 400.0 kg/m^3
   **Answer: A** — Multiply g/cm^3 by 1000: 1.0 x 1000 = 1000 kg/m^3.

192. [Dynamics and Newton's Laws] What net force accelerates a 7 kg vehicle at 4 m/s^2?
   A. 28.0 N
   B. 50.4 N
   C. 16.8 N
   D. 39.2 N
   **Answer: A** — F = ma = 7x4 = 28 N.

193. [Kinematics] In a class test, a vehicle accelerates at 2 m/s^2 from 6 m/s over 27 m. What is its final speed?
   A. 9.0 m/s
   B. 15.0 m/s
   C. 18.0 m/s
   D. 12.0 m/s
   **Answer: D** — v^2 = u^2+2as = 6^2+2x2x27 = 144, so v = 12 m/s.

194. [Work, Energy and Power] In a class test, a machine receives 600 J and gives 360 J useful output. What is its efficiency?
   A. 70 %
   B. 80 %
   C. 60 %
   D. 50 %
   **Answer: C** — Efficiency = 360/600 x 100 = 60%.

195. [Units and Measurement] For revision practice, how many significant figures are in the measurement 0.070 m?
   A. 4 significant figures
   B. 2 significant figures
   C. 1 significant figures
   D. 3 significant figures
   **Answer: B** — Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

196. [Optics Basics] Light speed in material sample 6 is 2.0 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A. 0.375
   B. 0.750
   C. 2.250
   D. 1.500
   **Answer: D** — n = c/v = 3.0/2.0 = 1.5, no unit.

197. [Momentum] What is momentum of a 3 kg crate moving at 4 m/s?
   A. 7.20 kg m/s
   B. 9.60 kg m/s
   C. 4.80 kg m/s
   D. 12.0 kg m/s
   **Answer: D** — p = mv = 3x4 = 12 kg m/s.

198. [Momentum] Impulse on an object equals:
   A. kinetic energy change of object
   B. momentum multiplied by time taken
   C. force divided by time interval
   D. change in momentum of the object
   **Answer: D** — Impulse F delta t = delta p.

199. [Momentum] A 2 kg projectile leaves a stationary 15 kg launcher at 22 m/s. What is launcher recoil speed?
   A. 3.00 m/s
   B. 3.30 m/s
   C. 3.75 m/s
   D. 4.50 m/s
   **Answer: A** — Zero total momentum: recoil = 2x22/15 = 3 m/s opposite direction.

200. [Rotational Motion] A point on a wheel rim radius 2 m moves at 14 m/s. What is angular velocity?
   A. 8.75 rad/s
   B. 10.50 rad/s
   C. 5.25 rad/s
   D. 7.00 rad/s
   **Answer: D** — omega = v/r = 14/2 = 7 rad/s.

201. [Rotational Motion] In a class test, a point on a wheel rim radius 2 m moves at 16 m/s. What is angular velocity?
   A. 12.0 rad/s
   B. 8.0 rad/s
   C. 6.0 rad/s
   D. 10.0 rad/s
   **Answer: B** — omega = v/r = 16/2 = 8 rad/s.

202. [Electricity and Magnetism Basics] A current of 4 A flows for 90 s. How much charge passes?
   A. 180 C
   B. 270 C
   C. 360 C
   D. 450 C
   **Answer: C** — Q = It = 4x90 = 360 C.

203. [Thermodynamics Basics] In a class test, a substance latent heat is 200 kJ/kg. How much heat melts 1.5 kg at melting point?
   A. 450 kJ
   B. 300 kJ
   C. 600 kJ
   D. 360 kJ
   **Answer: B** — Q = mL = 1.5x200 = 300 kJ.

204. [Optics Basics] In a class test, a convex lens focal length 10 cm has object 20 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A. 16.0 cm
   B. 8.0 cm
   C. 20.0 cm
   D. 12.0 cm
   **Answer: C** — 1/v = 1/10-1/20, so v = 20 cm.

205. [Momentum] In a class test, a 2 kg projectile leaves a stationary 10 kg launcher at 10 m/s. What is launcher recoil speed?
   A. 2.2 m/s
   B. 2.0 m/s
   C. 2.5 m/s
   D. 3.0 m/s
   **Answer: B** — Zero total momentum: recoil = 2x10/10 = 2 m/s opposite direction.

206. [Waves and Sound] In a class test, a wave frequency is 30 Hz and wavelength 0.5 m. What is wave speed?
   A. 11.250 m/s
   B. 18.750 m/s
   C. 7.500 m/s
   D. 15.000 m/s
   **Answer: D** — v = f lambda = 30x0.5 = 15 m/s.

207. [Electricity and Magnetism Basics] For revision practice, resistors 6 ohm and 4 ohm are in series. What is total resistance?
   A. 18.0 ohm
   B. 6.0 ohm
   C. 10.0 ohm
   D. 14.0 ohm
   **Answer: C** — Series resistances add: 6+4 = 10 ohm.

208. [Rotational Motion] For revision practice, a flywheel has moment of inertia 5 kg m^2 and angular velocity 10 rad/s. What is rotational kinetic energy?
   A. 250 J
   B. 300 J
   C. 375 J
   D. 500 J
   **Answer: A** — E = (1/2)I omega^2 = 0.5x5x10^2 = 250 J.

209. [Work, Energy and Power] A student asks: an engine exerts 50 N while moving at 4 m/s in force direction. What power does it deliver?
   A. 300 W
   B. 400 W
   C. 100 W
   D. 200 W
   **Answer: D** — P = Fv = 50x4 = 200 W.

210. [Electricity and Magnetism Basics] In a class test, a current of 4 A flows for 50 s. How much charge passes?
   A. 250 C
   B. 200 C
   C. 100 C
   D. 150 C
   **Answer: B** — Q = It = 4x50 = 200 C.

211. [Gravitation] Orbital speed of a satellite depends on:
   A. planet mass and orbit radius only
   B. satellite mass and planet mass
   C. satellite mass and orbit radius
   D. planet radius and satellite mass
   **Answer: A** — v = sqrt(GM/r), independent of satellite mass.

212. [Optics Basics] For revision practice, an object height 8 cm forms image with magnification 2. What is image height?
   A. 17.6 cm
   B. 20.8 cm
   C. 16.0 cm
   D. 14.4 cm
   **Answer: C** — Image height = magnification x object height = 2x8 = 16 cm.

213. [Optics Basics] In a class test, light wavelength in vacuum is 750 nm in measurement 4; c = 3.0x10^8 m/s. What is frequency?
   A. 5.0e+14 Hz
   B. 2.0e+14 Hz
   C. 3.0e+14 Hz
   D. 4.0e+14 Hz
   **Answer: D** — f = c/lambda = 3.0x10^8/(750x10^-9) = 4e+14 Hz.

214. [Dynamics and Newton's Laws] Mass and weight differ because weight:
   A. depends on gravitational field strength
   B. is measured in kilograms everywhere
   C. stays same on Moon and Earth
   D. measures amount of matter present
   **Answer: A** — Weight = mg changes with g; mass is amount of matter.

215. [Thermodynamics Basics] For revision practice, a substance latent heat is 200 kJ/kg. How much heat melts 1 kg at melting point?
   A. 200 kJ
   B. 300 kJ
   C. 400 kJ
   D. 240 kJ
   **Answer: A** — Q = mL = 1x200 = 200 kJ.

216. [Kinematics] Try this practice item: a projectile is launched with vertical component 15 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A. 11.250 m
   B. 9.000 m
   C. 4.500 m
   D. 6.750 m
   **Answer: A** — Height = u_y^2/(2g) = 15^2/20 = 11.25 m.

217. [Electricity and Magnetism Basics] In a class test, resistors 18 ohm and 9 ohm are in parallel. What is equivalent resistance?
   A. 6.6 ohm
   B. 7.5 ohm
   C. 9.0 ohm
   D. 6.0 ohm
   **Answer: D** — 1/R = 1/18+1/9, so R = 6 ohm.

218. [Units and Measurement] In a class test, a metal sample has mass 8 kg and volume 0.5 m^3. What is its density?
   A. 14.4 kg/m^3
   B. 19.2 kg/m^3
   C. 12.8 kg/m^3
   D. 16.0 kg/m^3
   **Answer: D** — Density = m/V = 8/0.5 = 16 kg/m^3.

219. [Dynamics and Newton's Laws] A 6 kg block rests on a 30 degree incline, g = 10 m/s^2. What is normal force, using cos30 = 0.866?
   A. 77.94 N
   B. 51.96 N
   C. 38.97 N
   D. 64.95 N
   **Answer: B** — N = mg cos(theta) = 6x10x0.866 = 51.96 N.

220. [Thermodynamics Basics] Absolute zero is the temperature at which:
   A. water freezes at standard pressure
   B. all gases become solid instantly
   C. particles have minimum possible kinetic energy
   D. heat flow becomes infinitely fast
   **Answer: C** — 0 K is the lowest possible temperature.

221. [Electricity and Magnetism Basics] Magnetic field lines outside a bar magnet go from:
   A. north pole around to south pole
   B. both poles outward to infinity
   C. centre of magnet to both poles
   D. south pole around to north pole
   **Answer: A** — Outside magnet, lines run N to S.

222. [Thermodynamics Basics] For revision practice, a steel rod length 40 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A. 24.0 mm
   B. 36.0 mm
   C. 26.4 mm
   D. 30.0 mm
   **Answer: A** — delta L = alpha L delta T = 12x10^-6x40x50 m = 24 mm.

223. [Electricity and Magnetism Basics] For revision practice, a current of 3 A flows for 80 s. How much charge passes?
   A. 120 C
   B. 180 C
   C. 240 C
   D. 300 C
   **Answer: C** — Q = It = 3x80 = 240 C.

224. [Electricity and Magnetism Basics] In a class test, a wire length 0.4 m carrying 7 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A. 1.75 N
   B. 1.40 N
   C. 2.10 N
   D. 1.05 N
   **Answer: B** — F = BIL = 0.5x7x0.4 = 1.4 N.

225. [Kinematics] A vehicle starts at 7 m/s, accelerates at 2 m/s^2 for 4 s. How far does it travel?
   A. 44 m
   B. 88 m
   C. 22 m
   D. 66 m
   **Answer: A** — s = ut+(1/2)at^2 = 7x4+0.5x2x4^2 = 44 m.

226. [Momentum] For revision practice, a 4 kg ball at 15 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A. 7.333 m/s
   B. 14.670 m/s
   C. 11.000 m/s
   D. 18.330 m/s
   **Answer: B** — Momentum: 4x15 = 4x4+3v2, so v2 = 14.6667 m/s.

227. [Fluids] A hydraulic press small piston force is 200 N and large piston area is 4 times small area. What force does large piston exert?
   A. 1200.0 N
   B. 1600.0 N
   C. 800.0 N
   D. 400.0 N
   **Answer: C** — Same pressure: F2 = F1 x area ratio = 200x4 = 800 N.

228. [Rotational Motion] Hard item: a hoop mass 8 kg radius 0.20 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A. 2.500 m/s^2
   B. 3.750 m/s^2
   C. 2.750 m/s^2
   D. 3.125 m/s^2
   **Answer: A** — For this shape a = 0.5 g sin30 = 0.5x10x0.5 = 2.5 m/s^2.

229. [Optics Basics] For revision practice, a convex lens focal length 10 cm has object 30 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A. 6.0 cm
   B. 9.0 cm
   C. 15.0 cm
   D. 12.0 cm
   **Answer: C** — 1/v = 1/10-1/30, so v = 15 cm.

230. [Fluids] For revision practice, water flows at 4 m/s in a pipe, then pipe area becomes 1/4 of original. What is new speed?
   A. 20.0 m/s
   B. 16.0 m/s
   C. 24.0 m/s
   D. 17.6 m/s
   **Answer: B** — Continuity Av constant: area divided by 4, speed multiplied by 4: 16 m/s.

231. [Optics Basics] For a glass block trial 4, refractive index to air is 2.0. Using sin(c)=1/n, what is critical angle?
   A. 45 degrees
   B. 30 degrees
   C. 60 degrees
   D. 15 degrees
   **Answer: B** — sin(c) = 1/2.0, giving c = 30 degrees.

232. [Gravitation] In a class test, two masses of 20 kg and 25 kg have separation multiplied by 4, masses unchanged. New gravitational force is:
   A. 1/4 of original force
   B. 4 times original force
   C. 16 times original force
   D. 1/16 of original force
   **Answer: D** — Inverse square law: factor 1/4^2 = 1/16.

233. [Units and Measurement] For revision practice, a liquid has density 2.0 g/cm^3. What is this density in kg/m^3?
   A. 2000.0 kg/m^3
   B. 1200.0 kg/m^3
   C. 1600.0 kg/m^3
   D. 800.0 kg/m^3
   **Answer: A** — Multiply g/cm^3 by 1000: 2.0 x 1000 = 2000 kg/m^3.

234. [Work, Energy and Power] In a class test, a motor does 900 J of work in 4 s. What is its power?
   A. 281.2 W
   B. 112.5 W
   C. 225.0 W
   D. 168.8 W
   **Answer: C** — P = W/t = 900/4 = 225 W.

235. [Waves and Sound] In a class test, an echo returns 4 s after a shout, sound speed 340 m/s, trial 3. How far away is reflecting wall?
   A. 510.0 m
   B. 850.0 m
   C. 1020.0 m
   D. 680.0 m
   **Answer: D** — Distance = vt/2 = 340x4/2 = 680 m.

236. [Work, Energy and Power] For revision practice, a machine receives 700 J and gives 490 J useful output. What is its efficiency?
   A. 80 %
   B. 90 %
   C. 70 %
   D. 60 %
   **Answer: C** — Efficiency = 490/700 x 100 = 70%.

237. [Fluids] In a class test, water flows at 6 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A. 0.15 m^3/s
   B. 0.12 m^3/s
   C. 0.06 m^3/s
   D. 0.09 m^3/s
   **Answer: B** — Q = Av = 0.02x6 = 0.12 m^3/s.

238. [Momentum] A force of 70 N acts on a ball for 0.5 s. What impulse is given?
   A. 31.5 N s
   B. 35.0 N s
   C. 38.5 N s
   D. 45.5 N s
   **Answer: B** — Impulse = Ft = 70x0.5 = 35 N s.

239. [Thermodynamics Basics] For revision practice, a gas at pressure 180 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A. 216 kPa
   B. 288 kPa
   C. 360 kPa
   D. 144 kPa
   **Answer: C** — Boyle: P2 = P1V1/V2 = 180x4/2 = 360 kPa.

240. [Dynamics and Newton's Laws] A 5 kg block is pushed with 60 N against 10 N friction. What is its acceleration?
   A. 12.50 m/s^2
   B. 10.00 m/s^2
   C. 5.00 m/s^2
   D. 7.50 m/s^2
   **Answer: B** — Net force = 60-10 = 50 N; a = 50/5 = 10 m/s^2.

241. [Gravitation] A student asks: a 5 kg instrument is taken to a planet where g = 7 m/s^2. What is its weight there?
   A. 35 N
   B. 14 N
   C. 21 N
   D. 28 N
   **Answer: A** — Weight = mg = 5x7 = 35 N; mass stays 5 kg.

242. [Dynamics and Newton's Laws] In a class test, a spring of constant 300 N/m is stretched by 0.2 m. What force does it exert?
   A. 90.0 N
   B. 60.0 N
   C. 120.0 N
   D. 72.0 N
   **Answer: B** — F = kx = 300x0.2 = 60 N.

243. [Dynamics and Newton's Laws] A passenger lurches forward when a bus brakes suddenly because:
   A. air pressure pushes from behind seat
   B. the brakes push the passenger forward
   C. gravity suddenly increases inside bus
   D. the passenger's body tends to keep moving
   **Answer: D** — Inertia: the body continues forward while the bus slows.

244. [Electricity and Magnetism Basics] For revision practice, resistors 36 ohm and 18 ohm are in parallel. What is equivalent resistance?
   A. 12.0 ohm
   B. 13.2 ohm
   C. 15.0 ohm
   D. 18.0 ohm
   **Answer: A** — 1/R = 1/36+1/18, so R = 12 ohm.

245. [Kinematics] In a class test, a cyclist covers 42 m in 7 s at steady speed. What is the cyclist's speed?
   A. 8.40 m/s
   B. 6.00 m/s
   C. 10.80 m/s
   D. 3.60 m/s
   **Answer: B** — Speed = distance/time = 42/7 = 6 m/s.

246. [Kinematics] The slope of a displacement-time graph gives:
   A. the force acting on the object
   B. the acceleration of the object
   C. the velocity of the moving object
   D. the distance travelled in total
   **Answer: C** — Velocity is rate of change of displacement, the graph slope.

247. [Fluids] A sharp knife cuts easily because its small edge area gives:
   A. small pressure for a given force
   B. large pressure for a given force
   C. large force for a given pressure
   D. small force for a given area
   **Answer: B** — P = F/A; smaller area gives larger pressure.

248. [Electricity and Magnetism Basics] A student asks: resistors 12 ohm and 6 ohm are in parallel. What is equivalent resistance?
   A. 5.0 ohm
   B. 4.0 ohm
   C. 6.0 ohm
   D. 4.4 ohm
   **Answer: B** — 1/R = 1/12+1/6, so R = 4 ohm.

249. [Gravitation] Try this practice item: a 4 kg instrument is taken to a planet where g = 6 m/s^2. What is its weight there?
   A. 19.20 N
   B. 9.60 N
   C. 14.40 N
   D. 24.00 N
   **Answer: D** — Weight = mg = 4x6 = 24 N; mass stays 4 kg.

250. [Kinematics] For revision practice, a vehicle accelerates at 2 m/s^2 from 8 m/s over 33 m. What is its final speed?
   A. 10.5 m/s
   B. 17.5 m/s
   C. 14.0 m/s
   D. 21.0 m/s
   **Answer: C** — v^2 = u^2+2as = 8^2+2x2x33 = 196, so v = 14 m/s.

251. [Waves and Sound] Pitch of a sound is determined mainly by its:
   A. frequency of vibration of source
   B. speed through the surrounding air
   C. wavelength in a vacuum only
   D. amplitude of vibration of source
   **Answer: A** — Higher frequency means higher pitch.

252. [Thermodynamics Basics] In a class test, a Carnot engine works between 600 K and 300 K. What is maximum efficiency?
   A. 65 %
   B. 35 %
   C. 50 %
   D. 55 %
   **Answer: C** — Efficiency = (1-Tc/Th)x100 = (1-300/600)x100 = 50%.

253. [Thermodynamics Basics] A student asks: a gas at pressure 220 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A. 176 kPa
   B. 264 kPa
   C. 440 kPa
   D. 352 kPa
   **Answer: C** — Boyle: P2 = P1V1/V2 = 220x4/2 = 440 kPa.

254. [Thermodynamics Basics] A student asks: a steel rod length 35 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A. 21.00 mm
   B. 26.25 mm
   C. 31.50 mm
   D. 23.10 mm
   **Answer: A** — delta L = alpha L delta T = 12x10^-6x35x50 m = 21 mm.

255. [Gravitation] For revision practice, two masses of 15 kg and 20 kg have separation multiplied by 3, masses unchanged. New gravitational force is:
   A. 9 times original force
   B. 1/3 of original force
   C. 1/9 of original force
   D. 3 times original force
   **Answer: C** — Inverse square law: factor 1/3^2 = 1/9.

256. [Gravitation] A student asks: two masses of 30 kg and 35 kg have separation multiplied by 3, masses unchanged. New gravitational force is:
   A. 1/3 of original force
   B. 3 times original force
   C. 9 times original force
   D. 1/9 of original force
   **Answer: D** — Inverse square law: factor 1/3^2 = 1/9.

257. [Optics Basics] A student asks: a convex lens focal length 10 cm has object 60 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A. 12.00 cm
   B. 7.20 cm
   C. 9.60 cm
   D. 4.80 cm
   **Answer: A** — 1/v = 1/10-1/60, so v = 12 cm.

258. [Electricity and Magnetism Basics] For revision practice, an ideal transformer primary 450 turns, secondary 150 turns, primary voltage 220 V. What is secondary voltage?
   A. 88.00 V
   B. 58.67 V
   C. 66.00 V
   D. 73.33 V
   **Answer: D** — Vs/Vp = Ns/Np = 1/3, so Vs = 220/3 = 73.3333 V.

259. [Momentum] For revision practice, a 2 kg projectile leaves a stationary 25 kg launcher at 62 m/s. What is launcher recoil speed?
   A. 5.50 m/s
   B. 5.00 m/s
   C. 6.25 m/s
   D. 7.50 m/s
   **Answer: B** — Zero total momentum: recoil = 2x62/25 = 5 m/s opposite direction.

260. [Waves and Sound] For revision practice, two tuning forks frequencies 470 Hz and 476 Hz sound together. What is beat frequency?
   A. 5.4 Hz
   B. 7.2 Hz
   C. 6.0 Hz
   D. 4.8 Hz
   **Answer: C** — Beat frequency = |476-470| = 6 Hz.

261. [Gravitation] In an exam-style question, a 7 kg instrument is taken to a planet where g = 5 m/s^2. What is its weight there?
   A. 28 N
   B. 14 N
   C. 35 N
   D. 21 N
   **Answer: C** — Weight = mg = 7x5 = 35 N; mass stays 7 kg.

262. [Momentum] What is momentum of a 6 kg sledge moving at 7 m/s?
   A. 16.8 kg m/s
   B. 25.2 kg m/s
   C. 42.0 kg m/s
   D. 33.6 kg m/s
   **Answer: C** — p = mv = 6x7 = 42 kg m/s.

263. [Thermodynamics Basics] A student asks: a gas volume 8 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A. 13.2 litres
   B. 12.0 litres
   C. 15.6 litres
   D. 10.8 litres
   **Answer: B** — Charles: V2 = V1T2/T1 = 8x450/300 = 12 litres.

264. [Waves and Sound] A student asks: two tuning forks frequencies 480 Hz and 483 Hz sound together. What is beat frequency?
   A. 3.6 Hz
   B. 2.4 Hz
   C. 3.0 Hz
   D. 2.7 Hz
   **Answer: C** — Beat frequency = |483-480| = 3 Hz.

265. [Work, Energy and Power] A student asks: a machine receives 200 J and gives 120 J useful output. What is its efficiency?
   A. 50 %
   B. 70 %
   C. 60 %
   D. 80 %
   **Answer: C** — Efficiency = 120/200 x 100 = 60%.

266. [Gravitation] Try this practice item: two masses of 40 kg and 45 kg have separation multiplied by 2, masses unchanged. New gravitational force is:
   A. 2 times original force
   B. 1/4 of original force
   C. 4 times original force
   D. 1/2 of original force
   **Answer: B** — Inverse square law: factor 1/2^2 = 1/4.

267. [Electricity and Magnetism Basics] For revision practice, a 21 V battery is connected across a 3 ohm resistor. What current flows?
   A. 7.0 A
   B. 9.1 A
   C. 6.3 A
   D. 7.7 A
   **Answer: A** — I = V/R = 21/3 = 7 A.

268. [Optics Basics] In a class test, a lens focal length is 25 cm. What is its power in dioptres?
   A. 2.4 dioptres
   B. 4.0 dioptres
   C. 5.6 dioptres
   D. 7.2 dioptres
   **Answer: B** — P = 1/f in metres = 1/0.25 = 4 dioptres.

269. [Momentum] What is momentum of a 8 kg box moving at 4 m/s?
   A. 19.2 kg m/s
   B. 25.6 kg m/s
   C. 12.8 kg m/s
   D. 32.0 kg m/s
   **Answer: D** — p = mv = 8x4 = 32 kg m/s.

270. [Gravitation] On the Moon, an object's mass compared with Earth is:
   A. larger, while weight is smaller
   B. the same, while weight is smaller
   C. smaller, while weight is same
   D. the same, while weight is larger
   **Answer: B** — Mass is unchanged; Moon g is smaller so weight falls.

271. [Dynamics and Newton's Laws] A student asks: what is the weight of a 7 kg machine on Earth, taking g = 10 m/s^2?
   A. 77.00 N
   B. 87.50 N
   C. 70.00 N
   D. 105.00 N
   **Answer: C** — Weight = mg = 7x10 = 70 N.

272. [Optics Basics] For revision practice, light wavelength in vacuum is 400 nm in measurement 5; c = 3.0x10^8 m/s. What is frequency?
   A. 7.50e+14 Hz
   B. 5.62e+14 Hz
   C. 9.37e+14 Hz
   D. 3.75e+14 Hz
   **Answer: A** — f = c/lambda = 3.0x10^8/(400x10^-9) = 7.5e+14 Hz.

273. [Electricity and Magnetism Basics] A student asks: distance between two point charges in setup 7 is divided by 2, charges unchanged. Electrostatic force becomes:
   A. 4 times original force
   B. 1/4 of original force
   C. 2 times original force
   D. 1/2 of original force
   **Answer: A** — Coulomb inverse square law: factor 2^2 = 4.

274. [Electricity and Magnetism Basics] In a parallel circuit, which quantity is the same across branches?
   A. current through each branch
   B. power used by each branch
   C. resistance of each branch
   D. voltage across each branch
   **Answer: D** — Parallel branches share the same voltage.

275. [Work, Energy and Power] A student asks: a 5 kg object falls 5 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A. 9.0 m/s
   B. 10.0 m/s
   C. 12.0 m/s
   D. 8.0 m/s
   **Answer: B** — mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x5) = 10 m/s.

276. [Momentum] In a class test, a force of 80 N acts on a ball for 0.5 s. What impulse is given?
   A. 52 N s
   B. 36 N s
   C. 40 N s
   D. 44 N s
   **Answer: C** — Impulse = Ft = 80x0.5 = 40 N s.

277. [Optics Basics] A student asks: an object height 4 cm forms image with magnification 4. What is image height?
   A. 14.4 cm
   B. 17.6 cm
   C. 16.0 cm
   D. 20.8 cm
   **Answer: C** — Image height = magnification x object height = 4x4 = 16 cm.

278. [Fluids] Bernoulli's principle says faster moving fluid has:
   A. same pressure as slower fluid
   B. no pressure on pipe walls
   C. lower pressure than slower fluid
   D. higher pressure than slower fluid
   **Answer: C** — Along a streamline, higher speed means lower pressure.

279. [Kinematics] A runner completes one full lap of a circular track and stops at the start. Which statement is correct?
   A. distance is the lap length, displacement is zero
   B. both equal the track diameter
   C. distance is zero, displacement is lap length
   D. both distance and displacement are zero
   **Answer: A** — Path length is the lap; start and finish coincide so displacement is zero.

280. [Waves and Sound] Interference of two waves can produce:
   A. always larger amplitude than either wave
   B. larger or smaller amplitude depending on phase
   C. always smaller amplitude than either
   D. a wave with no energy at all
   **Answer: B** — Constructive or destructive interference depends on phase.

281. [Momentum] What is momentum of a 7 kg vehicle moving at 3 m/s?
   A. 12.6 kg m/s
   B. 16.8 kg m/s
   C. 21.0 kg m/s
   D. 8.40 kg m/s
   **Answer: C** — p = mv = 7x3 = 21 kg m/s.

282. [Thermodynamics Basics] In a class test, how much heat raises 2 kg of liquid specific heat 4000 J/kg K by 25 K?
   A. 2.0e+05 J
   B. 2.4e+05 J
   C. 1.6e+05 J
   D. 1.8e+05 J
   **Answer: A** — Q = mc delta T = 2x4000x25 = 200000 J.

283. [Dynamics and Newton's Laws] In a class test, a 2 kg mass moves in a circle radius 4 m at 8 m/s. What net centripetal force is needed?
   A. 28.8 N
   B. 35.2 N
   C. 32.0 N
   D. 41.6 N
   **Answer: C** — F = mv^2/r = 2x8^2/4 = 32 N.

284. [Units and Measurement] A student asks: a liquid has density 1.2 g/cm^3. What is this density in kg/m^3?
   A. 1200.0 kg/m^3
   B. 720.0 kg/m^3
   C. 960.0 kg/m^3
   D. 480.0 kg/m^3
   **Answer: A** — Multiply g/cm^3 by 1000: 1.2 x 1000 = 1200 kg/m^3.

285. [Gravitation] Try this practice item: planet sample 6 has 16 times Earth mass and 4 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A. 20.0 m/s^2
   B. 5.0 m/s^2
   C. 10.0 m/s^2
   D. 15.0 m/s^2
   **Answer: C** — g scales as M/R^2: 10x16/4^2 = 10 m/s^2.

286. [Rotational Motion] In a class test, what net torque gives a rotor of moment of inertia 9 kg m^2 angular acceleration 4 rad/s^2?
   A. 9.0 N m
   B. 36 N m
   C. 18 N m
   D. 54 N m
   **Answer: B** — tau = I alpha = 9x4 = 36 N m.

287. [Waves and Sound] For revision practice, an echo returns 5 s after a shout, sound speed 340 m/s, trial 4. How far away is reflecting wall?
   A. 1062.00 m
   B. 1275.00 m
   C. 850.00 m
   D. 637.50 m
   **Answer: C** — Distance = vt/2 = 340x5/2 = 850 m.

288. [Momentum] A student asks: a 2 kg ball at 13 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A. 7.5 m/s
   B. 6.0 m/s
   C. 3.0 m/s
   D. 4.5 m/s
   **Answer: B** — Momentum: 2x13 = 2x4+3v2, so v2 = 6 m/s.

289. [Dynamics and Newton's Laws] Try this practice item: what is the weight of a 9 kg machine on Earth, taking g = 10 m/s^2?
   A. 90.00 N
   B. 99.00 N
   C. 112.50 N
   D. 135.00 N
   **Answer: A** — Weight = mg = 9x10 = 90 N.

290. [Thermodynamics Basics] Try this practice item: a gas volume 6 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A. 9.00 litres
   B. 9.90 litres
   C. 11.70 litres
   D. 8.10 litres
   **Answer: A** — Charles: V2 = V1T2/T1 = 6x450/300 = 9 litres.

291. [Thermodynamics Basics] An ideal gas has n = 2 mol, T = 300 K, V = 0.11 m^3, R = 8.3 J/mol K. What is pressure?
   A. 4.53e+04 Pa
   B. 6.79e+04 Pa
   C. 1.13e+04 Pa
   D. 2.26e+04 Pa
   **Answer: A** — P = nRT/V = 2x8.3x300/0.11 = 45272.7 Pa.

292. [Gravitation] In a class test, for a circular orbit, GM/r = 6250000 m^2/s^2. What is orbital speed?
   A. 1875 m/s
   B. 3125 m/s
   C. 3750 m/s
   D. 2500 m/s
   **Answer: D** — v = sqrt(GM/r) = sqrt(6250000) = 2500 m/s.

293. [Units and Measurement] Try this practice item: a liquid has density 1.4 g/cm^3. What is this density in kg/m^3?
   A. 840.0 kg/m^3
   B. 1120.0 kg/m^3
   C. 560.0 kg/m^3
   D. 1400.0 kg/m^3
   **Answer: D** — Multiply g/cm^3 by 1000: 1.4 x 1000 = 1400 kg/m^3.

294. [Optics Basics] A concave lens always forms an image that is:
   A. virtual, inverted and smaller object
   B. virtual, upright and smaller than object
   C. real, inverted and larger than object
   D. real, upright and same size object
   **Answer: B** — Diverging lens gives virtual upright diminished image.

295. [Rotational Motion] Hard item: a solid cylinder mass 2 kg radius 0.20 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A. 3.333 m/s^2
   B. 3.667 m/s^2
   C. 4.167 m/s^2
   D. 5.000 m/s^2
   **Answer: A** — For this shape a = 0.667 g sin30 = 0.667x10x0.5 = 3.33333 m/s^2.

296. [Dynamics and Newton's Laws] A stretched spring is pulled beyond its elastic limit. When released it will:
   A. not return fully to original length
   B. become shorter than original length
   C. lose all of its mass at once
   D. return exactly to original length
   **Answer: A** — Beyond the elastic limit deformation becomes permanent.

297. [Dynamics and Newton's Laws] What net force accelerates a 3 kg crate at 4 m/s^2?
   A. 21.60 N
   B. 7.20 N
   C. 16.80 N
   D. 12.00 N
   **Answer: D** — F = ma = 3x4 = 12 N.

298. [Kinematics] In an exam-style question, a projectile is launched with vertical component 30 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A. 18 m
   B. 27 m
   C. 36 m
   D. 45 m
   **Answer: D** — Height = u_y^2/(2g) = 30^2/20 = 45 m.

299. [Dynamics and Newton's Laws] In a class test, a 6 kg sledge is on a 60 degree slope, g = 10 m/s^2. What is weight component down slope, using sin60 = 0.866?
   A. 51.96 N
   B. 46.76 N
   C. 62.35 N
   D. 41.57 N
   **Answer: A** — Component = mg sin(theta) = 6x10x0.866 = 51.96 N.

300. [Work, Energy and Power] In a class test, what is kinetic energy of a 4 kg ball moving at 16 m/s?
   A. 512.0 J
   B. 921.6 J
   C. 307.2 J
   D. 716.8 J
   **Answer: A** — KE = (1/2)mv^2 = 0.5x4x16^2 = 512 J.

301. [Kinematics] A student asks: a vehicle accelerates at 2 m/s^2 from 9 m/s over 36 m. What is its final speed?
   A. 11.25 m/s
   B. 18.75 m/s
   C. 15.00 m/s
   D. 22.50 m/s
   **Answer: C** — v^2 = u^2+2as = 9^2+2x2x36 = 225, so v = 15 m/s.

302. [Kinematics] An object moves with constant velocity. Its acceleration is:
   A. increasing by the same amount yearly
   B. zero, because velocity is not changing
   C. directed opposite to its velocity
   D. equal to its velocity each second
   **Answer: B** — Constant velocity means no change in velocity, so acceleration is zero.

303. [Electricity and Magnetism Basics] For revision practice, a capacitor of 30 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A. 300 microcoulombs
   B. 180 microcoulombs
   C. 225 microcoulombs
   D. 150 microcoulombs
   **Answer: D** — Q = CV = 30x5 = 150 microcoulombs.

304. [Electricity and Magnetism Basics] A student asks: a 9 V battery is connected across a 3 ohm resistor. What current flows?
   A. 2.7 A
   B. 3.3 A
   C. 3.0 A
   D. 3.9 A
   **Answer: C** — I = V/R = 9/3 = 3 A.

305. [Gravitation] In an exam-style question, two masses of 10 kg and 15 kg have separation multiplied by 2, masses unchanged. New gravitational force is:
   A. 2 times original force
   B. 1/4 of original force
   C. 4 times original force
   D. 1/2 of original force
   **Answer: B** — Inverse square law: factor 1/2^2 = 1/4.

306. [Electricity and Magnetism Basics] A fuse protects a circuit by:
   A. cooling wires when current too large
   B. increasing voltage when current too large
   C. storing charge when current too large
   D. melting and breaking circuit when current too large
   **Answer: D** — Fuse wire melts at excess current, disconnecting circuit.

307. [Work, Energy and Power] A student asks: a 8 kg load is lifted 4 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A. 352 J
   B. 320 J
   C. 400 J
   D. 480 J
   **Answer: B** — GPE = mgh = 8x10x4 = 320 J.

308. [Rotational Motion] Moment of inertia depends on:
   A. speed only, never its mass
   B. torque only, never its radius
   C. mass and how mass is distributed
   D. mass only, never its distribution
   **Answer: C** — I depends on mass and distance of mass from axis.

309. [Dynamics and Newton's Laws] A 4 kg trolley is pushed with 50 N against 10 N friction. What is its acceleration?
   A. 10.00 m/s^2
   B. 12.50 m/s^2
   C. 5.00 m/s^2
   D. 7.50 m/s^2
   **Answer: A** — Net force = 50-10 = 40 N; a = 40/4 = 10 m/s^2.

310. [Kinematics] Try this practice item: a vehicle accelerates at 2 m/s^2 from 5 m/s over 24 m. What is its final speed?
   A. 8.250 m/s
   B. 13.750 m/s
   C. 11.000 m/s
   D. 16.500 m/s
   **Answer: C** — v^2 = u^2+2as = 5^2+2x2x24 = 121, so v = 11 m/s.

311. [Gravitation] An astronaut in orbit feels weightless because:
   A. astronaut and station fall together around Earth
   B. Earth's pull is balanced by air
   C. mass of astronaut becomes zero
   D. gravity is absent at that height
   **Answer: A** — Orbit is continuous free fall, so apparent weight is zero.

312. [Momentum] A ball bounces off a wall. Its momentum change is larger than if it sticks because:
   A. time of contact becomes longer
   B. mass of ball increases at wall
   C. velocity reverses direction after bounce
   D. wall adds mass to the ball
   **Answer: C** — Reversing velocity gives a bigger change in momentum.

313. [Gravitation] For revision practice, for a circular orbit, GM/r = 4000000 m^2/s^2. What is orbital speed?
   A. 1500 m/s
   B. 2500 m/s
   C. 3000 m/s
   D. 2000 m/s
   **Answer: D** — v = sqrt(GM/r) = sqrt(4000000) = 2000 m/s.

314. [Units and Measurement] For revision practice, a metal sample has mass 4 kg and volume 0.5 m^3. What is its density?
   A. 7.2 kg/m^3
   B. 9.6 kg/m^3
   C. 8.0 kg/m^3
   D. 6.4 kg/m^3
   **Answer: C** — Density = m/V = 4/0.5 = 8 kg/m^3.

315. [Waves and Sound] Echoes are used in sonar to measure:
   A. speed using emitted radio waves
   B. temperature using reflected light rays
   C. distance using reflected sound pulses
   D. density using absorbed sound waves
   **Answer: C** — Sonar times echo return to find distance.

316. [Waves and Sound] A student asks: an echo returns 4 s after a shout, sound speed 340 m/s, trial 7. How far away is reflecting wall?
   A. 510.0 m
   B. 850.0 m
   C. 680.0 m
   D. 1020.0 m
   **Answer: C** — Distance = vt/2 = 340x4/2 = 680 m.

317. [Electricity and Magnetism Basics] A student asks: resistors 8 ohm and 4 ohm are in series. What is total resistance?
   A. 16.80 ohm
   B. 21.60 ohm
   C. 7.20 ohm
   D. 12.00 ohm
   **Answer: D** — Series resistances add: 8+4 = 12 ohm.

318. [Work, Energy and Power] Two motors lift the same load to the same height, one faster. The faster motor has greater:
   A. force of gravity on load
   B. total work done on load
   C. power output during the lift
   D. potential energy given load
   **Answer: C** — Same work in less time means greater power.

319. [Optics Basics] A convex lens can form a real image because it:
   A. diverges parallel rays from focus
   B. reflects rays back on themselves
   C. absorbs rays at its centre
   D. converges parallel rays to a focus
   **Answer: D** — Convex lens converges light to a real focus.

320. [Momentum] For revision practice, a force of 50 N acts on a ball for 0.5 s. What impulse is given?
   A. 27.5 N s
   B. 25.0 N s
   C. 32.5 N s
   D. 22.5 N s
   **Answer: B** — Impulse = Ft = 50x0.5 = 25 N s.

321. [Optics Basics] In a class test, light speed in material sample 7 is 2.5 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A. 1.8
   B. 0.3
   C. 0.6
   D. 1.2
   **Answer: D** — n = c/v = 3.0/2.5 = 1.2, no unit.

322. [Waves and Sound] A louder sound wave generally has larger:
   A. frequency of vibration of source
   B. wavelength in the same medium
   C. amplitude of vibration of particles
   D. speed through the same medium
   **Answer: C** — Loudness relates to amplitude and intensity.

323. [Thermodynamics Basics] Try this practice item: a steel rod length 15 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A. 9.000 mm
   B. 11.250 mm
   C. 13.500 mm
   D. 9.900 mm
   **Answer: A** — delta L = alpha L delta T = 12x10^-6x15x50 m = 9 mm.

324. [Dynamics and Newton's Laws] A 2 kg cart is pushed with 30 N against 10 N friction. What is its acceleration?
   A. 12.50 m/s^2
   B. 5.00 m/s^2
   C. 7.50 m/s^2
   D. 10.00 m/s^2
   **Answer: D** — Net force = 30-10 = 20 N; a = 20/2 = 10 m/s^2.

325. [Dynamics and Newton's Laws] In an exam-style question, what is the weight of a 13 kg machine on Earth, taking g = 10 m/s^2?
   A. 143.0 N
   B. 162.5 N
   C. 130.0 N
   D. 195.0 N
   **Answer: C** — Weight = mg = 13x10 = 130 N.

326. [Rotational Motion] A student asks: a flywheel has moment of inertia 4 kg m^2 and angular velocity 16 rad/s. What is rotational kinetic energy?
   A. 768.00 J
   B. 512.00 J
   C. 1024.00 J
   D. 614.40 J
   **Answer: B** — E = (1/2)I omega^2 = 0.5x4x16^2 = 512 J.

327. [Work, Energy and Power] For revision practice, what is kinetic energy of a 2 kg ball moving at 12 m/s?
   A. 259.20 J
   B. 86.40 J
   C. 144.00 J
   D. 201.60 J
   **Answer: C** — KE = (1/2)mv^2 = 0.5x2x12^2 = 144 J.

328. [Waves and Sound] In an exam-style question, a source emitting 650 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A. 866.70 Hz
   B. 1083.00 Hz
   C. 722.20 Hz
   D. 1444.00 Hz
   **Answer: C** — f' = f v/(v-vs) = 650x340/306 = 722.222 Hz.

329. [Work, Energy and Power] Try this practice item: a 2 kg object falls 20 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A. 18 m/s
   B. 24 m/s
   C. 16 m/s
   D. 20 m/s
   **Answer: D** — mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x20) = 20 m/s.

330. [Electricity and Magnetism Basics] Try this practice item: resistors 42 ohm and 21 ohm are in parallel. What is equivalent resistance?
   A. 21.0 ohm
   B. 15.4 ohm
   C. 14.0 ohm
   D. 17.5 ohm
   **Answer: C** — 1/R = 1/42+1/21, so R = 14 ohm.

331. [Units and Measurement] A zero error on a vernier caliper mainly harms a measurement by:
   A. making readings vary randomly each time
   B. changing the unit of the reading
   C. increasing the mass of the object
   D. shifting every reading by a fixed amount
   **Answer: D** — Zero error is systematic: it offsets all readings by the same amount.

332. [Thermodynamics Basics] For revision practice, how much heat raises 3 kg of liquid specific heat 4000 J/kg K by 15 K?
   A. 1.80e+05 J
   B. 1.62e+05 J
   C. 2.16e+05 J
   D. 1.44e+05 J
   **Answer: A** — Q = mc delta T = 3x4000x15 = 180000 J.

333. [Momentum] Momentum conservation in a collision requires that:
   A. net external impulse is negligible
   B. no forces act during collision
   C. kinetic energy is also conserved
   D. objects must stick together after
   **Answer: A** — Internal forces cancel; external impulse must be small.

334. [Electricity and Magnetism Basics] In a class test, an appliance on 12 V supply draws 4 A. What electrical power does it use?
   A. 12 W
   B. 48 W
   C. 24 W
   D. 72 W
   **Answer: B** — P = VI = 12x4 = 48 W.

335. [Gravitation] Work this out: a 6 kg instrument is taken to a planet where g = 4 m/s^2. What is its weight there?
   A. 14.40 N
   B. 19.20 N
   C. 9.60 N
   D. 24.00 N
   **Answer: D** — Weight = mg = 6x4 = 24 N; mass stays 6 kg.

336. [Thermodynamics Basics] In an exam-style question, a steel rod length 25 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A. 22.50 mm
   B. 16.50 mm
   C. 15.00 mm
   D. 18.75 mm
   **Answer: C** — delta L = alpha L delta T = 12x10^-6x25x50 m = 15 mm.

337. [Units and Measurement] Two perpendicular forces of 6 N and 8 N act on a cart. What is the size of their resultant force?
   A. 2.50 N
   B. 5.00 N
   C. 10.00 N
   D. 15.00 N
   **Answer: C** — Resultant = sqrt(6^2+8^2) = 10 N by Pythagoras.

338. [Dynamics and Newton's Laws] For revision practice, a 3 kg mass moves in a circle radius 4 m at 10 m/s. What net centripetal force is needed?
   A. 75.0 N
   B. 82.5 N
   C. 97.5 N
   D. 67.5 N
   **Answer: A** — F = mv^2/r = 3x10^2/4 = 75 N.

339. [Waves and Sound] A student asks: a vibrating source makes 10 cycles per second. What is its period?
   A. 0.20 s
   B. 0.05 s
   C. 0.15 s
   D. 0.10 s
   **Answer: D** — T = 1/f = 1/10 = 0.1 s.

340. [Optics Basics] A student asks: light wavelength in vacuum is 600 nm in measurement 3; c = 3.0x10^8 m/s. What is frequency?
   A. 2.50e+14 Hz
   B. 3.75e+14 Hz
   C. 5.00e+14 Hz
   D. 6.25e+14 Hz
   **Answer: C** — f = c/lambda = 3.0x10^8/(600x10^-9) = 5e+14 Hz.

341. [Optics Basics] Light bends toward normal when entering:
   A. a vacuum from glass medium
   B. any medium at normal incidence
   C. a denser medium where it slows down
   D. a less dense medium where speeds up
   **Answer: C** — Slowing down in denser medium bends ray toward normal.

342. [Thermodynamics Basics] Try this practice item: a gas at pressure 100 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A. 200.0 kPa
   B. 160.0 kPa
   C. 80.0 kPa
   D. 120.0 kPa
   **Answer: A** — Boyle: P2 = P1V1/V2 = 100x4/2 = 200 kPa.

343. [Thermodynamics Basics] A student asks: how much heat raises 1 kg of liquid specific heat 4000 J/kg K by 35 K?
   A. 1.40e+05 J
   B. 1.12e+05 J
   C. 1.26e+05 J
   D. 1.68e+05 J
   **Answer: A** — Q = mc delta T = 1x4000x35 = 140000 J.

344. [Dynamics and Newton's Laws] A student asks: a 3 kg mass moves in a circle radius 4 m at 18 m/s. What net centripetal force is needed?
   A. 267.3 N
   B. 315.9 N
   C. 243.0 N
   D. 218.7 N
   **Answer: C** — F = mv^2/r = 3x18^2/4 = 243 N.

345. [Kinematics] A student asks: two trains approach each other at 9 m/s and 7 m/s. What is their relative speed of approach?
   A. 24.0 m/s
   B. 16.0 m/s
   C. 4.0 m/s
   D. 8.0 m/s
   **Answer: B** — Approaching speeds add: 9+7 = 16 m/s.

346. [Fluids] In a class test, water density 1000 kg/m^3 speeds from 2 m/s to 5 m/s at same height in pipe sample 7. By how much does pressure fall?
   A. 7875.000 Pa
   B. 1.05e+04 Pa
   C. 1.31e+04 Pa
   D. 1.58e+04 Pa
   **Answer: B** — Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(5^2-2^2) = 10500 Pa.

347. [Electricity and Magnetism Basics] Try this practice item: a 15 V battery is connected across a 3 ohm resistor. What current flows?
   A. 5.5 A
   B. 6.5 A
   C. 5.0 A
   D. 4.5 A
   **Answer: C** — I = V/R = 15/3 = 5 A.

348. [Units and Measurement] A student asks: how many significant figures are in the measurement 120.0 m?
   A. 4 significant figures
   B. 6 significant figures
   C. 3 significant figures
   D. 5 significant figures
   **Answer: A** — Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

349. [Momentum] A student asks: a 2 kg projectile leaves a stationary 40 kg launcher at 60 m/s. What is launcher recoil speed?
   A. 3.30 m/s
   B. 3.75 m/s
   C. 4.50 m/s
   D. 3.00 m/s
   **Answer: D** — Zero total momentum: recoil = 2x60/40 = 3 m/s opposite direction.

350. [Rotational Motion] A student asks: a shaft rotates at 5 revolutions per second. What is angular velocity, using pi = 3.14?
   A. 28.26 rad/s
   B. 37.68 rad/s
   C. 31.40 rad/s
   D. 25.12 rad/s
   **Answer: C** — omega = 2 pi f = 2x3.14x5 = 31.4 rad/s.

351. [Dynamics and Newton's Laws] What net force accelerates a 8 kg box at 5 m/s^2?
   A. 72 N
   B. 24 N
   C. 40 N
   D. 56 N
   **Answer: C** — F = ma = 8x5 = 40 N.

352. [Units and Measurement] For revision practice, a delivery vehicle travels at 72 km/h on a straight road. What is this speed in m/s?
   A. 20 m/s
   B. 10 m/s
   C. 30 m/s
   D. 40 m/s
   **Answer: A** — Divide by 3.6: 72/3.6 = 20 m/s.

353. [Fluids] In a class test, a hydraulic press small piston force is 50 N and large piston area is 4 times small area. What force does large piston exert?
   A. 300 N
   B. 400 N
   C. 100 N
   D. 200 N
   **Answer: D** — Same pressure: F2 = F1 x area ratio = 50x4 = 200 N.

354. [Dynamics and Newton's Laws] A 2 kg sledge is pushed with 70 N against 10 N friction. What is its acceleration?
   A. 37.5 m/s^2
   B. 15.0 m/s^2
   C. 22.5 m/s^2
   D. 30.0 m/s^2
   **Answer: D** — Net force = 70-10 = 60 N; a = 60/2 = 30 m/s^2.

355. [Units and Measurement] A student asks: a delivery vehicle travels at 144 km/h on a straight road. What is this speed in m/s?
   A. 20 m/s
   B. 60 m/s
   C. 40 m/s
   D. 80 m/s
   **Answer: C** — Divide by 3.6: 144/3.6 = 40 m/s.

356. [Work, Energy and Power] Try this practice item: a machine receives 500 J and gives 450 J useful output. What is its efficiency?
   A. 100.0 %
   B. 70.0 %
   C. 80.0 %
   D. 90.0 %
   **Answer: D** — Efficiency = 450/500 x 100 = 90%.

357. [Dynamics and Newton's Laws] For revision practice, a spring of constant 200 N/m is stretched by 0.2 m. What force does it exert?
   A. 40 N
   B. 80 N
   C. 48 N
   D. 60 N
   **Answer: A** — F = kx = 200x0.2 = 40 N.

358. [Rotational Motion] For revision practice, a point on a wheel rim radius 2 m moves at 18 m/s. What is angular velocity?
   A. 9.000 rad/s
   B. 6.750 rad/s
   C. 11.250 rad/s
   D. 13.500 rad/s
   **Answer: A** — omega = v/r = 18/2 = 9 rad/s.

359. [Fluids] For revision practice, water density 1000 kg/m^3 speeds from 2 m/s to 7 m/s at same height in pipe sample 4. By how much does pressure fall?
   A. 2.81e+04 Pa
   B. 3.38e+04 Pa
   C. 1.69e+04 Pa
   D. 2.25e+04 Pa
   **Answer: D** — Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(7^2-2^2) = 22500 Pa.

360. [Rotational Motion] For revision practice, a force of 30 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A. 30.0 N m
   B. 7.50 N m
   C. 22.5 N m
   D. 15.0 N m
   **Answer: D** — Torque = Fr = 30x0.5 = 15 N m.

361. [Momentum] In a class test, a 2 kg trolley speeds up from 5 m/s to 10 m/s in same direction. What is its momentum change size?
   A. 2.50 kg m/s
   B. 5.00 kg m/s
   C. 10.0 kg m/s
   D. 15.0 kg m/s
   **Answer: C** — Delta p = m(v-u) = 2x5 = 10 kg m/s.

362. [Dynamics and Newton's Laws] What net force accelerates a 5 kg block at 6 m/s^2?
   A. 42 N
   B. 54 N
   C. 18 N
   D. 30 N
   **Answer: D** — F = ma = 5x6 = 30 N.

363. [Units and Measurement] Try this practice item: a delivery vehicle travels at 108 km/h on a straight road. What is this speed in m/s?
   A. 60 m/s
   B. 30 m/s
   C. 15 m/s
   D. 45 m/s
   **Answer: B** — Divide by 3.6: 108/3.6 = 30 m/s.

364. [Work, Energy and Power] A student asks: what is kinetic energy of a 4 kg ball moving at 8 m/s?
   A. 76.80 J
   B. 179.20 J
   C. 128.00 J
   D. 230.40 J
   **Answer: C** — KE = (1/2)mv^2 = 0.5x4x8^2 = 128 J.

365. [Gravitation] For revision practice, circular orbit speed at a planet surface is 4000 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A. 8484.000 m/s
   B. 5656.000 m/s
   C. 1.13e+04 m/s
   D. 6787.000 m/s
   **Answer: B** — v_escape = sqrt(2) v_orbit = 1.414x4000 = 5656 m/s.

366. [Fluids] A student asks: water flows at 7 m/s in a pipe, then pipe area becomes 1/3 of original. What is new speed?
   A. 31.50 m/s
   B. 23.10 m/s
   C. 26.25 m/s
   D. 21.00 m/s
   **Answer: D** — Continuity Av constant: area divided by 3, speed multiplied by 3: 21 m/s.

367. [Fluids] Upthrust on a submerged object depends on:
   A. fluid density and displaced volume
   B. object density and object weight
   C. depth only, never displaced volume
   D. object colour and surface texture
   **Answer: A** — Upthrust = rho_fluid V_displaced g.

368. [Optics Basics] Try this practice item: light wavelength in vacuum is 500 nm in measurement 2; c = 3.0x10^8 m/s. What is frequency?
   A. 4.5e+14 Hz
   B. 6.0e+14 Hz
   C. 7.5e+14 Hz
   D. 3.0e+14 Hz
   **Answer: B** — f = c/lambda = 3.0x10^8/(500x10^-9) = 6e+14 Hz.

369. [Optics Basics] For revision practice, a lens focal length is 50 cm. What is its power in dioptres?
   A. 3.6 dioptres
   B. 2.0 dioptres
   C. 1.2 dioptres
   D. 2.8 dioptres
   **Answer: B** — P = 1/f in metres = 1/0.5 = 2 dioptres.

370. [Work, Energy and Power] In an exam-style question, a machine receives 800 J and gives 640 J useful output. What is its efficiency?
   A. 80.0 %
   B. 70.0 %
   C. 90.0 %
   D. 100.0 %
   **Answer: A** — Efficiency = 640/800 x 100 = 80%.

371. [Waves and Sound] A string length 0.75 m fixed both ends has wave speed 220 m/s. What is fundamental frequency?
   A. 146.70 Hz
   B. 88.00 Hz
   C. 117.30 Hz
   D. 58.67 Hz
   **Answer: A** — f = v/(2L) = 220/(2x0.75) = 146.667 Hz.

372. [Rotational Motion] For revision practice, a wheel angular velocity rises from 2 rad/s to 14 rad/s in 3 s. What is angular acceleration?
   A. 4.0 rad/s^2
   B. 5.2 rad/s^2
   C. 3.6 rad/s^2
   D. 4.4 rad/s^2
   **Answer: A** — alpha = (14-2)/3 = 4 rad/s^2.

373. [Momentum] A student asks: a 3 kg trolley at 10 m/s sticks to a 1 kg trolley moving at -4 m/s. What is common velocity?
   A. 3.90 m/s
   B. 6.50 m/s
   C. 9.10 m/s
   D. 11.70 m/s
   **Answer: B** — Momentum conserved: v = (3x10+1x-4)/4 = 6.5 m/s.

374. [Units and Measurement] For revision practice, a laboratory bench is 225 cm long. What is its length in metres?
   A. 2.250 m
   B. 2.812 m
   C. 3.375 m
   D. 1.688 m
   **Answer: A** — Divide centimetres by 100: 225/100 = 2.25 m.

375. [Dynamics and Newton's Laws] In a class test, a 5 kg block rests on a 60 degree incline, g = 10 m/s^2. What is normal force, using cos60 = 0.5?
   A. 37.50 N
   B. 18.75 N
   C. 31.25 N
   D. 25.00 N
   **Answer: D** — N = mg cos(theta) = 5x10x0.5 = 25 N.

376. [Gravitation] If distance between two masses doubles, gravitational force becomes:
   A. one half of its original value
   B. two times its original value
   C. four times its original value
   D. one quarter of its original value
   **Answer: D** — Inverse square law: 1/2^2 = 1/4.

377. [Waves and Sound] Work this out: a source emitting 550 Hz moves toward stationary observer at 34 m/s, sound speed 340 m/s. What frequency is heard?
   A. 916.70 Hz
   B. 1222.00 Hz
   C. 611.10 Hz
   D. 733.30 Hz
   **Answer: C** — f' = f v/(v-vs) = 550x340/306 = 611.111 Hz.

378. [Fluids] For revision practice, a force of 150 N acts on area 0.5 m^2. What pressure is produced?
   A. 300 Pa
   B. 390 Pa
   C. 270 Pa
   D. 330 Pa
   **Answer: A** — P = F/A = 150/0.5 = 300 Pa.

379. [Rotational Motion] Try this practice item: a flywheel has moment of inertia 4 kg m^2 and angular velocity 8 rad/s. What is rotational kinetic energy?
   A. 153.6 J
   B. 192.0 J
   C. 128.0 J
   D. 256.0 J
   **Answer: C** — E = (1/2)I omega^2 = 0.5x4x8^2 = 128 J.

380. [Rotational Motion] In an exam-style question, a flywheel has moment of inertia 3 kg m^2 and angular velocity 14 rad/s. What is rotational kinetic energy?
   A. 294.0 J
   B. 441.0 J
   C. 588.0 J
   D. 352.8 J
   **Answer: A** — E = (1/2)I omega^2 = 0.5x3x14^2 = 294 J.

381. [Rotational Motion] A student asks: a wheel angular velocity rises from 4 rad/s to 16 rad/s in 3 s. What is angular acceleration?
   A. 5.2 rad/s^2
   B. 3.6 rad/s^2
   C. 4.4 rad/s^2
   D. 4.0 rad/s^2
   **Answer: D** — alpha = (16-4)/3 = 4 rad/s^2.

382. [Electricity and Magnetism Basics] A student asks: a current of 2 A flows for 70 s. How much charge passes?
   A. 70.0 C
   B. 105.0 C
   C. 140.0 C
   D. 175.0 C
   **Answer: C** — Q = It = 2x70 = 140 C.

383. [Fluids] For revision practice, a hydraulic press small piston force is 175 N and large piston area is 6 times small area. What force does large piston exert?
   A. 1575.0 N
   B. 2100.0 N
   C. 525.0 N
   D. 1050.0 N
   **Answer: D** — Same pressure: F2 = F1 x area ratio = 175x6 = 1050 N.

384. [Optics Basics] Try this practice item: an object height 2 cm forms image with magnification 2. What is image height?
   A. 5.2 cm
   B. 4.0 cm
   C. 3.6 cm
   D. 4.4 cm
   **Answer: B** — Image height = magnification x object height = 2x2 = 4 cm.

385. [Electricity and Magnetism Basics] For revision practice, an appliance on 12 V supply draws 5 A. What electrical power does it use?
   A. 15 W
   B. 60 W
   C. 30 W
   D. 90 W
   **Answer: B** — P = VI = 12x5 = 60 W.

386. [Rotational Motion] A student asks: a point on a wheel rim radius 2 m moves at 10 m/s. What is angular velocity?
   A. 6.25 rad/s
   B. 7.50 rad/s
   C. 3.75 rad/s
   D. 5.00 rad/s
   **Answer: D** — omega = v/r = 10/2 = 5 rad/s.

387. [Waves and Sound] Try this practice item: a vibrating source makes 14 cycles per second. What is its period?
   A. 0.14290 s
   B. 0.07143 s
   C. 0.03571 s
   D. 0.10710 s
   **Answer: B** — T = 1/f = 1/14 = 0.0714286 s.

388. [Fluids] A student asks: a hydraulic press small piston force is 125 N and large piston area is 4 times small area. What force does large piston exert?
   A. 250.0 N
   B. 750.0 N
   C. 500.0 N
   D. 1000.0 N
   **Answer: C** — Same pressure: F2 = F1 x area ratio = 125x4 = 500 N.

389. [Electricity and Magnetism Basics] Try this practice item: resistors 4 ohm and 4 ohm are in series. What is total resistance?
   A. 8.00 ohm
   B. 11.20 ohm
   C. 14.40 ohm
   D. 4.80 ohm
   **Answer: A** — Series resistances add: 4+4 = 8 ohm.

390. [Rotational Motion] In a class test, a point 0.5 m from axis has angular acceleration 14 rad/s^2. What is tangential acceleration?
   A. 7.00 m/s^2
   B. 12.60 m/s^2
   C. 4.20 m/s^2
   D. 9.80 m/s^2
   **Answer: A** — a_t = r alpha = 0.5x14 = 7 m/s^2.

391. [Kinematics] For revision practice, sample 4: a ball is dropped from rest for 5 s, g = 10 m/s^2. How far does it fall?
   A. 150.0 m
   B. 187.5 m
   C. 250.0 m
   D. 125.0 m
   **Answer: D** — Distance = (1/2)gt^2 = 0.5x10x5^2 = 125 m.

392. [Dynamics and Newton's Laws] For revision practice, a 8 kg block rests on a 30 degree incline, g = 10 m/s^2. What is normal force, using cos30 = 0.866?
   A. 69.28 N
   B. 86.60 N
   C. 103.90 N
   D. 51.96 N
   **Answer: A** — N = mg cos(theta) = 8x10x0.866 = 69.28 N.

393. [Electricity and Magnetism Basics] Like electric charges:
   A. cancel each other's mass out
   B. repel each other with a force
   C. attract each other with force
   D. have no effect on each other
   **Answer: B** — Like charges repel; unlike charges attract.

394. [Electricity and Magnetism Basics] A student asks: an ideal transformer primary 800 turns, secondary 200 turns, primary voltage 220 V. What is secondary voltage?
   A. 44.0 V
   B. 49.5 V
   C. 66.0 V
   D. 55.0 V
   **Answer: D** — Vs/Vp = Ns/Np = 1/4, so Vs = 220/4 = 55 V.

395. [Dynamics and Newton's Laws] A student asks: a spring of constant 150 N/m is stretched by 0.2 m. What force does it exert?
   A. 45 N
   B. 60 N
   C. 36 N
   D. 30 N
   **Answer: D** — F = kx = 150x0.2 = 30 N.

396. [Kinematics] A sledge starts at 6 m/s, accelerates at 2 m/s^2 for 3 s. How far does it travel?
   A. 54.0 m
   B. 27.0 m
   C. 13.5 m
   D. 40.5 m
   **Answer: B** — s = ut+(1/2)at^2 = 6x3+0.5x2x3^2 = 27 m.

397. [Units and Measurement] In an exam-style question, a liquid has density 1.6 g/cm^3. What is this density in kg/m^3?
   A. 640.0 kg/m^3
   B. 960.0 kg/m^3
   C. 1600.0 kg/m^3
   D. 1280.0 kg/m^3
   **Answer: C** — Multiply g/cm^3 by 1000: 1.6 x 1000 = 1600 kg/m^3.

398. [Rotational Motion] Angular momentum is conserved when:
   A. moment of inertia stays constant
   B. angular velocity stays constant
   C. net external force is zero only
   D. net external torque is zero
   **Answer: D** — No external torque means L = I omega is conserved.

399. [Optics Basics] A student asks: a lens focal length is 35 cm. What is its power in dioptres?
   A. 5.143 dioptres
   B. 1.714 dioptres
   C. 2.857 dioptres
   D. 4.000 dioptres
   **Answer: C** — P = 1/f in metres = 1/0.35 = 2.85714 dioptres.

400. [Work, Energy and Power] In an exam-style question, a spring constant 500 N/m is compressed 0.4 m. How much elastic potential energy is stored?
   A. 40 J
   B. 48 J
   C. 60 J
   D. 80 J
   **Answer: A** — E = (1/2)kx^2 = 0.5x500x0.4^2 = 40 J.

401. [Kinematics] For revision practice, a cyclist covers 20 m in 5 s at steady speed. What is the cyclist's speed?
   A. 4.0 m/s
   B. 5.6 m/s
   C. 7.2 m/s
   D. 2.4 m/s
   **Answer: A** — Speed = distance/time = 20/5 = 4 m/s.

402. [Rotational Motion] For revision practice, a point 0.5 m from axis has angular acceleration 12 rad/s^2. What is tangential acceleration?
   A. 10.80 m/s^2
   B. 3.60 m/s^2
   C. 8.40 m/s^2
   D. 6.00 m/s^2
   **Answer: D** — a_t = r alpha = 0.5x12 = 6 m/s^2.

403. [Optics Basics] Try this practice item: a lens focal length is 40 cm. What is its power in dioptres?
   A. 2.5 dioptres
   B. 1.5 dioptres
   C. 3.5 dioptres
   D. 4.5 dioptres
   **Answer: A** — P = 1/f in metres = 1/0.4 = 2.5 dioptres.

404. [Dynamics and Newton's Laws] For revision practice, a rider moves in a circle of radius 5 m at 20 m/s. What is centripetal acceleration?
   A. 48 m/s^2
   B. 80 m/s^2
   C. 64 m/s^2
   D. 32 m/s^2
   **Answer: B** — a = v^2/r = 20^2/5 = 80 m/s^2 toward centre.

405. [Dynamics and Newton's Laws] A student asks: a 7 kg block rests on a 60 degree incline, g = 10 m/s^2. What is normal force, using cos60 = 0.5?
   A. 52.50 N
   B. 26.25 N
   C. 35.00 N
   D. 43.75 N
   **Answer: C** — N = mg cos(theta) = 7x10x0.5 = 35 N.

406. [Waves and Sound] Intensity of sound from a point source falls with distance as:
   A. inverse square of the distance
   B. direct proportion to distance
   C. inverse proportion to distance cubed
   D. square of the distance travelled
   **Answer: A** — Intensity spreads over sphere area 4 pi r^2.

407. [Thermodynamics Basics] In a class test, an ideal gas has n = 2 mol, T = 300 K, V = 0.08 m^3, R = 8.3 J/mol K. What is pressure?
   A. 6.22e+04 Pa
   B. 3.11e+04 Pa
   C. 9.34e+04 Pa
   D. 1.56e+04 Pa
   **Answer: A** — P = nRT/V = 2x8.3x300/0.08 = 62250 Pa.

408. [Gravitation] In an exam-style question, planet sample 2 has 9 times Earth mass and 3 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A. 20.0 m/s^2
   B. 5.0 m/s^2
   C. 15.0 m/s^2
   D. 10.0 m/s^2
   **Answer: D** — g scales as M/R^2: 10x9/3^2 = 10 m/s^2.

409. [Electricity and Magnetism Basics] In an exam-style question, resistors 6 ohm and 3 ohm are in parallel. What is equivalent resistance?
   A. 2.2 ohm
   B. 2.5 ohm
   C. 3.0 ohm
   D. 2.0 ohm
   **Answer: D** — 1/R = 1/6+1/3, so R = 2 ohm.

410. [Units and Measurement] A student asks: a laboratory bench is 125 cm long. What is its length in metres?
   A. 1.5620 m
   B. 1.8750 m
   C. 1.2500 m
   D. 0.9375 m
   **Answer: C** — Divide centimetres by 100: 125/100 = 1.25 m.

411. [Units and Measurement] For revision practice, a length whose true value is 80 cm is measured as 85 cm. What is the percentage error?
   A. 31.250 %
   B. 1.250 %
   C. 16.250 %
   D. 6.250 %
   **Answer: D** — Percentage error = 5/80 x 100 = 6.25%.

412. [Fluids] A student asks: a force of 100 N acts on area 0.5 m^2. What pressure is produced?
   A. 180 Pa
   B. 200 Pa
   C. 220 Pa
   D. 260 Pa
   **Answer: B** — P = F/A = 100/0.5 = 200 Pa.

413. [Momentum] Try this practice item: a 6 kg trolley at 8 m/s sticks to a 2 kg trolley moving at -4 m/s. What is common velocity?
   A. 7 m/s
   B. 9 m/s
   C. 3 m/s
   D. 5 m/s
   **Answer: D** — Momentum conserved: v = (6x8+2x-4)/8 = 5 m/s.

414. [Dynamics and Newton's Laws] What net force accelerates a 4 kg trolley at 5 m/s^2?
   A. 36 N
   B. 12 N
   C. 20 N
   D. 28 N
   **Answer: C** — F = ma = 4x5 = 20 N.

415. [Kinematics] Try this practice item: two trains approach each other at 10 m/s and 8 m/s. What is their relative speed of approach?
   A. 4.50 m/s
   B. 9.00 m/s
   C. 27.00 m/s
   D. 18.00 m/s
   **Answer: D** — Approaching speeds add: 10+8 = 18 m/s.

416. [Kinematics] For revision practice, a projectile is launched at 16 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A. 28.16 m
   B. 33.28 m
   C. 25.60 m
   D. 23.04 m
   **Answer: C** — Range = u^2 sin90/g = 16^2/10 = 25.6 m.

417. [Kinematics] The area under a velocity-time graph gives:
   A. the final speed at that time
   B. the acceleration during that time
   C. the average force during that time
   D. the displacement during that time
   **Answer: D** — Displacement is velocity accumulated over time, the graph area.

418. [Rotational Motion] Centripetal acceleration in circular motion is directed:
   A. along tangent, changing speed size
   B. away from centre, changing radius
   C. upward, balancing weight always
   D. toward centre, changing velocity direction
   **Answer: D** — Centripetal acceleration points to the centre.

419. [Work, Energy and Power] Work this out: a machine receives 400 J and gives 320 J useful output. What is its efficiency?
   A. 90.0 %
   B. 100.0 %
   C. 80.0 %
   D. 70.0 %
   **Answer: C** — Efficiency = 320/400 x 100 = 80%.

420. [Rotational Motion] Try this practice item: a point on a wheel rim radius 2 m moves at 8 m/s. What is angular velocity?
   A. 6 rad/s
   B. 3 rad/s
   C. 4 rad/s
   D. 5 rad/s
   **Answer: C** — omega = v/r = 8/2 = 4 rad/s.

421. [Electricity and Magnetism Basics] A student asks: an appliance on 12 V supply draws 6 A. What electrical power does it use?
   A. 18.0 W
   B. 72.0 W
   C. 36.0 W
   D. 108.0 W
   **Answer: B** — P = VI = 12x6 = 72 W.

422. [Gravitation] A student asks: circular orbit speed at a planet surface is 4500 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A. 6363.000 m/s
   B. 9544.000 m/s
   C. 1.27e+04 m/s
   D. 7636.000 m/s
   **Answer: A** — v_escape = sqrt(2) v_orbit = 1.414x4500 = 6363 m/s.

423. [Gravitation] Try this practice item: circular orbit speed at a planet surface is 3500 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A. 9898 m/s
   B. 4949 m/s
   C. 5939 m/s
   D. 7424 m/s
   **Answer: B** — v_escape = sqrt(2) v_orbit = 1.414x3500 = 4949 m/s.

424. [Kinematics] A vehicle speeds up from 7 m/s to 31 m/s in 6 s. What is its acceleration?
   A. 4.4 m/s^2
   B. 5.0 m/s^2
   C. 6.0 m/s^2
   D. 4.0 m/s^2
   **Answer: D** — a = (v-u)/t = (31-7)/6 = 4 m/s^2.

425. [Kinematics] In an exam-style question, a bus starts at 7 m/s and accelerates at 1 m/s^2 for 5 s. What is its final speed?
   A. 9.0 m/s
   B. 15.0 m/s
   C. 12.0 m/s
   D. 6.0 m/s
   **Answer: C** — v = u+at = 7+1x5 = 12 m/s.

426. [Momentum] For revision practice, a 4 kg trolley speeds up from 7 m/s to 12 m/s in same direction. What is its momentum change size?
   A. 20 kg m/s
   B. 30 kg m/s
   C. 5.0 kg m/s
   D. 10 kg m/s
   **Answer: A** — Delta p = m(v-u) = 4x5 = 20 kg m/s.

427. [Work, Energy and Power] In an exam-style question, a 1 kg object falls 5 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A. 10.0 m/s
   B. 8.0 m/s
   C. 9.0 m/s
   D. 12.0 m/s
   **Answer: A** — mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x5) = 10 m/s.

428. [Fluids] In a pipe that narrows, for steady incompressible flow the fluid speed:
   A. stays same in every section
   B. increases in the narrow section
   C. becomes zero in narrow section
   D. decreases in the narrow section
   **Answer: B** — Continuity Av constant: smaller A means larger v.

429. [Kinematics] A car slows down while moving forward. Its acceleration vector points:
   A. downward, along its weight
   B. forward, along its velocity
   C. upward, against its weight
   D. backward, opposite to its velocity
   **Answer: D** — Slowing down means acceleration opposes the velocity direction.

430. [Units and Measurement] Two perpendicular forces act on a point. Their resultant is found by:
   A. adding the two force sizes directly
   B. subtracting the smaller from the larger
   C. using Pythagoras on the two force sizes
   D. multiplying the two force sizes
   **Answer: C** — Perpendicular vectors form a right triangle, so use Pythagoras.

431. [Gravitation] For revision practice, a satellite orbit radius becomes 16 times larger around same planet; original period was 4 hours. What is new period?
   A. 256.0 hours
   B. 230.4 hours
   C. 307.2 hours
   D. 204.8 hours
   **Answer: A** — T proportional to r^(3/2): factor 16^1.5 = 64, period = 4x64 = 256 hours.

432. [Momentum] A student asks: a force of 30 N acts on a ball for 0.5 s. What impulse is given?
   A. 19.5 N s
   B. 13.5 N s
   C. 16.5 N s
   D. 15.0 N s
   **Answer: D** — Impulse = Ft = 30x0.5 = 15 N s.

433. [Rotational Motion] Work this out: a flywheel has moment of inertia 2 kg m^2 and angular velocity 4 rad/s. What is rotational kinetic energy?
   A. 19.2 J
   B. 24.0 J
   C. 16.0 J
   D. 32.0 J
   **Answer: C** — E = (1/2)I omega^2 = 0.5x2x4^2 = 16 J.

434. [Units and Measurement] A student repeats a length reading and gets almost the same value each time, but it is far from the true length. The readings are best described as:
   A. both accurate and precise
   B. precise but not accurate
   C. neither accurate nor precise
   D. accurate but not precise
   **Answer: B** — Precision is repeatability; accuracy is closeness to the true value.

435. [Rotational Motion] For revision practice, a solid disc mass 6 kg radius 1 m rotates about centre. What is its moment of inertia?
   A. 3.0 kg m^2
   B. 2.4 kg m^2
   C. 1.2 kg m^2
   D. 1.8 kg m^2
   **Answer: A** — I = (1/2)MR^2 = 0.5x6x1^2 = 3 kg m^2.

436. [Thermodynamics Basics] A student asks: a substance latent heat is 200 kJ/kg. How much heat melts 3 kg at melting point?
   A. 600.0 kJ
   B. 720.0 kJ
   C. 900.0 kJ
   D. 1200.0 kJ
   **Answer: A** — Q = mL = 3x200 = 600 kJ.

437. [Momentum] The SI unit of momentum is:
   A. newton per second of time
   B. joule per second of time
   C. kilogram metre per second
   D. kilogram metre per second squared
   **Answer: C** — p = mv gives kg m/s.

438. [Waves and Sound] Sound cannot travel through a vacuum because it needs:
   A. electric charge to move it
   B. light to carry its energy
   C. gravity to pull it forward
   D. a material medium to vibrate
   **Answer: D** — Sound is mechanical wave needing particles.

439. [Gravitation] Gravitational potential energy of two masses increases when they are:
   A. moved closer together by attraction
   B. kept at same separation distance
   C. moved farther apart against attraction
   D. given smaller masses at same place
   **Answer: C** — Work must be done against gravity to separate masses.

440. [Optics Basics] In an exam-style question, a lens focal length is 45 cm. What is its power in dioptres?
   A. 3.111 dioptres
   B. 2.222 dioptres
   C. 4.000 dioptres
   D. 1.333 dioptres
   **Answer: B** — P = 1/f in metres = 1/0.45 = 2.22222 dioptres.

441. [Thermodynamics Basics] For revision practice, an ideal gas has n = 2 mol, T = 300 K, V = 0.06 m^3, R = 8.3 J/mol K. What is pressure?
   A. 1.24e+05 Pa
   B. 8.30e+04 Pa
   C. 2.08e+04 Pa
   D. 4.15e+04 Pa
   **Answer: B** — P = nRT/V = 2x8.3x300/0.06 = 83000 Pa.

442. [Rotational Motion] For revision practice, what net torque gives a rotor of moment of inertia 7 kg m^2 angular acceleration 2 rad/s^2?
   A. 3.50 N m
   B. 7.00 N m
   C. 14.0 N m
   D. 21.0 N m
   **Answer: C** — tau = I alpha = 7x2 = 14 N m.

443. [Electricity and Magnetism Basics] In an exam-style question, resistors 5 ohm and 4 ohm are in series. What is total resistance?
   A. 9.00 ohm
   B. 12.60 ohm
   C. 16.20 ohm
   D. 5.40 ohm
   **Answer: A** — Series resistances add: 5+4 = 9 ohm.

444. [Dynamics and Newton's Laws] In uniform circular motion, the net force points:
   A. along the direction of travel
   B. toward the centre of the circle
   C. along the tangent to the circle
   D. away from centre of the circle
   **Answer: B** — Centripetal force is directed toward the centre.

445. [Rotational Motion] A student asks: a point 0.5 m from axis has angular acceleration 10 rad/s^2. What is tangential acceleration?
   A. 5 m/s^2
   B. 3 m/s^2
   C. 7 m/s^2
   D. 9 m/s^2
   **Answer: A** — a_t = r alpha = 0.5x10 = 5 m/s^2.

446. [Waves and Sound] Try this practice item: an echo returns 3 s after a shout, sound speed 340 m/s, trial 6. How far away is reflecting wall?
   A. 637.5 m
   B. 765.0 m
   C. 382.5 m
   D. 510.0 m
   **Answer: D** — Distance = vt/2 = 340x3/2 = 510 m.

447. [Gravitation] Gravitational field strength g is defined as:
   A. energy per unit distance travelled
   B. gravitational force per unit mass
   C. gravitational force per unit area
   D. mass per unit gravitational force
   **Answer: B** — g = F/m, in N/kg.

448. [Gravitation] A student asks: for a circular orbit, GM/r = 9000000 m^2/s^2. What is orbital speed?
   A. 2250 m/s
   B. 3750 m/s
   C. 3000 m/s
   D. 4500 m/s
   **Answer: C** — v = sqrt(GM/r) = sqrt(9000000) = 3000 m/s.

449. [Fluids] Atmospheric pressure is caused by:
   A. weight of air above the surface
   B. heat from Sun pressing on ground
   C. magnetism of Earth pulling air
   D. rotation of Earth pushing air down
   **Answer: A** — Air has weight, pressing on surfaces below.

450. [Thermodynamics Basics] Heat and temperature differ because heat is:
   A. stored inside a cold object only
   B. average kinetic energy of particles
   C. measured only in kelvin units
   D. energy transferred due to temperature difference
   **Answer: D** — Heat is transfer of energy; temperature relates to particle KE.

451. [Kinematics] A trolley speeds up from 4 m/s to 28 m/s in 6 s. What is its acceleration?
   A. 4.4 m/s^2
   B. 5.0 m/s^2
   C. 6.0 m/s^2
   D. 4.0 m/s^2
   **Answer: D** — a = (v-u)/t = (28-4)/6 = 4 m/s^2.

452. [Electricity and Magnetism Basics] For revision practice, a wire length 0.4 m carrying 2 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A. 0.5 N
   B. 0.6 N
   C. 0.4 N
   D. 0.3 N
   **Answer: C** — F = BIL = 0.5x2x0.4 = 0.4 N.

453. [Dynamics and Newton's Laws] A student asks: a rider moves in a circle of radius 5 m at 22 m/s. What is centripetal acceleration?
   A. 77.44 m/s^2
   B. 38.72 m/s^2
   C. 96.80 m/s^2
   D. 58.08 m/s^2
   **Answer: C** — a = v^2/r = 22^2/5 = 96.8 m/s^2 toward centre.

454. [Work, Energy and Power] Try this practice item: an engine exerts 100 N while moving at 6 m/s in force direction. What power does it deliver?
   A. 600.0 W
   B. 300.0 W
   C. 900.0 W
   D. 1200.0 W
   **Answer: A** — P = Fv = 100x6 = 600 W.

455. [Waves and Sound] In a class test, a string length 1 m fixed both ends has wave speed 240 m/s. What is fundamental frequency?
   A. 72.0 Hz
   B. 120.0 Hz
   C. 96.0 Hz
   D. 48.0 Hz
   **Answer: B** — f = v/(2L) = 240/(2x1) = 120 Hz.

456. [Work, Energy and Power] A force of 50 N pulls a block 6 m at 60 degrees to displacement. How much work is done?
   A. 225.00 J
   B. 150.00 J
   C. 37.50 J
   D. 75.00 J
   **Answer: B** — W = Fs cos60 = 50x6x0.5 = 150 J.

457. [Electricity and Magnetism Basics] In an exam-style question, a 6 V battery is connected across a 3 ohm resistor. What current flows?
   A. 1.8 A
   B. 2.2 A
   C. 2.0 A
   D. 2.6 A
   **Answer: C** — I = V/R = 6/3 = 2 A.

458. [Dynamics and Newton's Laws] Try this practice item: a 4 kg mass moves in a circle radius 4 m at 12 m/s. What net centripetal force is needed?
   A. 158.4 N
   B. 144.0 N
   C. 187.2 N
   D. 129.6 N
   **Answer: B** — F = mv^2/r = 4x12^2/4 = 144 N.

459. [Thermodynamics Basics] For revision practice, a Carnot engine works between 500 K and 300 K. What is maximum efficiency?
   A. 55 %
   B. 25 %
   C. 45 %
   D. 40 %
   **Answer: D** — Efficiency = (1-Tc/Th)x100 = (1-300/500)x100 = 40%.

460. [Kinematics] A student asks: a projectile is launched at 20 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A. 36 m
   B. 44 m
   C. 40 m
   D. 52 m
   **Answer: C** — Range = u^2 sin90/g = 20^2/10 = 40 m.

461. [Waves and Sound] For revision practice, a string length 0.75 m fixed both ends has wave speed 300 m/s. What is fundamental frequency?
   A. 120.0 Hz
   B. 160.0 Hz
   C. 200.0 Hz
   D. 80.0 Hz
   **Answer: C** — f = v/(2L) = 300/(2x0.75) = 200 Hz.

462. [Optics Basics] In an exam-style question, an object height 5 cm forms image with magnification 2. What is image height?
   A. 10.0 cm
   B. 13.0 cm
   C. 9.0 cm
   D. 11.0 cm
   **Answer: A** — Image height = magnification x object height = 2x5 = 10 cm.

463. [Units and Measurement] Try this practice item: a laboratory bench is 275 cm long. What is its length in metres?
   A. 2.750 m
   B. 2.062 m
   C. 3.438 m
   D. 4.125 m
   **Answer: A** — Divide centimetres by 100: 275/100 = 2.75 m.

464. [Rotational Motion] A figure skater spins faster when pulling arms inward because:
   A. moment of inertia decreases, angular momentum conserved
   B. mass decreases, angular momentum increases
   C. friction decreases, weight decreases
   D. moment of inertia increases, torque increases
   **Answer: A** — L = I omega constant; smaller I gives larger omega.

465. [Optics Basics] For revision practice, light speed in material sample 5 is 1.5 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A. 3.0
   B. 0.5
   C. 2.0
   D. 1.0
   **Answer: C** — n = c/v = 3.0/1.5 = 2, no unit.

466. [Optics Basics] Try this practice item: a convex lens focal length 10 cm has object 15 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A. 12 cm
   B. 30 cm
   C. 18 cm
   D. 24 cm
   **Answer: B** — 1/v = 1/10-1/15, so v = 30 cm.

467. [Electricity and Magnetism Basics] A wire carrying current in a magnetic field experiences force when current is:
   A. zero in the conducting wire
   B. not parallel to magnetic field lines
   C. flowing through an insulator only
   D. parallel to magnetic field lines
   **Answer: B** — F = BIL sin(theta), zero when parallel.

468. [Dynamics and Newton's Laws] A 3 kg vehicle is pushed with 80 N against 10 N friction. What is its acceleration?
   A. 29.17 m/s^2
   B. 11.67 m/s^2
   C. 17.50 m/s^2
   D. 23.33 m/s^2
   **Answer: D** — Net force = 80-10 = 70 N; a = 70/3 = 23.3333 m/s^2.

469. [Work, Energy and Power] Work this out: a spring constant 400 N/m is compressed 0.3 m. How much elastic potential energy is stored?
   A. 21.6 J
   B. 27.0 J
   C. 36.0 J
   D. 18.0 J
   **Answer: D** — E = (1/2)kx^2 = 0.5x400x0.3^2 = 18 J.

470. [Optics Basics] In an exam-style question, a convex lens focal length 15 cm has object 22.5 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A. 27 cm
   B. 36 cm
   C. 45 cm
   D. 18 cm
   **Answer: C** — 1/v = 1/15-1/22.5, so v = 45 cm.

471. [Units and Measurement] A graph of extension against load is a straight line through the origin. This shows the two quantities are:
   A. directly proportional to each other
   B. unrelated to each other
   C. inversely proportional to each other
   D. equal in size at every point
   **Answer: A** — A straight line through the origin means direct proportion.

472. [Electricity and Magnetism Basics] Try this practice item: a current of 2 A flows for 30 s. How much charge passes?
   A. 30 C
   B. 60 C
   C. 45 C
   D. 75 C
   **Answer: B** — Q = It = 2x30 = 60 C.

473. [Units and Measurement] Try this practice item: how many significant figures are in the measurement 0.500 m?
   A. 4 significant figures
   B. 3 significant figures
   C. 5 significant figures
   D. 2 significant figures
   **Answer: B** — Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

474. [Units and Measurement] A student asks: a length whose true value is 100 cm is measured as 103 cm. What is the percentage error?
   A. 28.0 %
   B. 8.0 %
   C. 13.0 %
   D. 3.0 %
   **Answer: D** — Percentage error = 3/100 x 100 = 3%.

475. [Fluids] For revision practice, water flows at 3 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A. 0.030 m^3/s
   B. 0.045 m^3/s
   C. 0.075 m^3/s
   D. 0.060 m^3/s
   **Answer: D** — Q = Av = 0.02x3 = 0.06 m^3/s.

476. [Waves and Sound] In an exam-style question, an echo returns 2 s after a shout, sound speed 340 m/s, trial 5. How far away is reflecting wall?
   A. 425 m
   B. 510 m
   C. 255 m
   D. 340 m
   **Answer: D** — Distance = vt/2 = 340x2/2 = 340 m.

477. [Rotational Motion] A student asks: a force of 10 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A. 10.0 N m
   B. 2.50 N m
   C. 5.00 N m
   D. 7.50 N m
   **Answer: C** — Torque = Fr = 10x0.5 = 5 N m.

478. [Dynamics and Newton's Laws] A free-body diagram should show:
   A. forces the object exerts on others
   B. only forces acting on the chosen object
   C. every force in the whole system
   D. only the largest force acting
   **Answer: B** — A free-body diagram isolates one object and forces on it.

479. [Momentum] Airbags reduce injury in a crash mainly by:
   A. reducing momentum change to zero
   B. increasing stopping time, reducing force
   C. removing inertia from the body
   D. increasing stopping force on body
   **Answer: B** — Impulse fixed: longer time means smaller average force.

480. [Kinematics] A student asks: a stone is dropped from rest, g = 10 m/s^2. What is its speed after 4 s, ignoring air resistance?
   A. 40 m/s
   B. 48 m/s
   C. 32 m/s
   D. 36 m/s
   **Answer: A** — v = gt = 10x4 = 40 m/s.

481. [Kinematics] A student asks: a cyclist covers 56 m in 8 s at steady speed. What is the cyclist's speed?
   A. 4.20 m/s
   B. 9.80 m/s
   C. 12.60 m/s
   D. 7.00 m/s
   **Answer: D** — Speed = distance/time = 56/8 = 7 m/s.

482. [Dynamics and Newton's Laws] For revision practice, a 4 kg sledge is on a 60 degree slope, g = 10 m/s^2. What is weight component down slope, using sin60 = 0.866?
   A. 34.64 N
   B. 31.18 N
   C. 41.57 N
   D. 27.71 N
   **Answer: A** — Component = mg sin(theta) = 4x10x0.866 = 34.64 N.

483. [Kinematics] A box speeds up from 8 m/s to 16 m/s in 4 s. What is its acceleration?
   A. 3.0 m/s^2
   B. 2.0 m/s^2
   C. 2.2 m/s^2
   D. 2.5 m/s^2
   **Answer: B** — a = (v-u)/t = (16-8)/4 = 2 m/s^2.

484. [Fluids] In an exam-style question, an object displaces 0.08 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A. 480.0 N
   B. 1120.0 N
   C. 800.0 N
   D. 1440.0 N
   **Answer: C** — Upthrust = rho V g = 1000x0.08x10 = 800 N.

485. [Electricity and Magnetism Basics] A student asks: a wire length 0.4 m carrying 5 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A. 1.00 N
   B. 1.25 N
   C. 1.50 N
   D. 0.75 N
   **Answer: A** — F = BIL = 0.5x5x0.4 = 1 N.

486. [Thermodynamics Basics] In an exam-style question, a gas at pressure 160 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A. 256 kPa
   B. 128 kPa
   C. 320 kPa
   D. 192 kPa
   **Answer: C** — Boyle: P2 = P1V1/V2 = 160x4/2 = 320 kPa.

487. [Units and Measurement] Two perpendicular forces of 24 N and 32 N act on a box. What is the size of their resultant force?
   A. 10 N
   B. 20 N
   C. 40 N
   D. 60 N
   **Answer: C** — Resultant = sqrt(24^2+32^2) = 40 N by Pythagoras.

488. [Electricity and Magnetism Basics] A student asks: a capacitor of 70 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A. 525 microcoulombs
   B. 350 microcoulombs
   C. 700 microcoulombs
   D. 420 microcoulombs
   **Answer: B** — Q = CV = 70x5 = 350 microcoulombs.

489. [Dynamics and Newton's Laws] Static friction is generally:
   A. greater than kinetic friction for same surfaces
   B. independent of normal force size
   C. smaller than kinetic friction always
   D. equal to the weight of the object
   **Answer: A** — Limiting static friction usually exceeds kinetic friction.

490. [Dynamics and Newton's Laws] Try this practice item: a 4 kg block rests on a 30 degree incline, g = 10 m/s^2. What is normal force, using cos30 = 0.866?
   A. 25.98 N
   B. 43.30 N
   C. 34.64 N
   D. 51.96 N
   **Answer: C** — N = mg cos(theta) = 4x10x0.866 = 34.64 N.

491. [Electricity and Magnetism Basics] Try this practice item: distance between two point charges in setup 5 is divided by 2, charges unchanged. Electrostatic force becomes:
   A. 1/2 of original force
   B. 4 times original force
   C. 1/4 of original force
   D. 2 times original force
   **Answer: B** — Coulomb inverse square law: factor 2^2 = 4.

492. [Momentum] A student asks: a 3 kg trolley speeds up from 3 m/s to 8 m/s in same direction. What is its momentum change size?
   A. 22.5 kg m/s
   B. 15.0 kg m/s
   C. 3.75 kg m/s
   D. 7.50 kg m/s
   **Answer: B** — Delta p = m(v-u) = 3x5 = 15 kg m/s.

493. [Dynamics and Newton's Laws] Try this practice item: a spring of constant 350 N/m is stretched by 0.2 m. What force does it exert?
   A. 84.0 N
   B. 105.0 N
   C. 70.0 N
   D. 140.0 N
   **Answer: C** — F = kx = 350x0.2 = 70 N.

494. [Dynamics and Newton's Laws] In an exam-style question, a 1 kg mass moves in a circle radius 4 m at 6 m/s. What net centripetal force is needed?
   A. 9.00 N
   B. 9.90 N
   C. 11.70 N
   D. 8.10 N
   **Answer: A** — F = mv^2/r = 1x6^2/4 = 9 N.

495. [Units and Measurement] Which prefix means one millionth of a unit?
   A. nano, written with the symbol for 10^-9
   B. milli, written with the symbol for 10^-3
   C. mega, written with the symbol for 10^6
   D. micro, written with the symbol for 10^-6
   **Answer: D** — Micro means 10^-6, one millionth.

496. [Fluids] Try this practice item: water flows at 3 m/s in a pipe, then pipe area becomes 1/3 of original. What is new speed?
   A. 9.000 m/s
   B. 9.900 m/s
   C. 11.250 m/s
   D. 13.500 m/s
   **Answer: A** — Continuity Av constant: area divided by 3, speed multiplied by 3: 9 m/s.

497. [Kinematics] Try this practice item: a projectile is launched at 14 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A. 21.56 m
   B. 25.48 m
   C. 17.64 m
   D. 19.60 m
   **Answer: D** — Range = u^2 sin90/g = 14^2/10 = 19.6 m.

498. [Electricity and Magnetism Basics] A transformer works only with alternating current because it needs:
   A. no magnetic field in core
   B. changing magnetic flux in its core
   C. steady magnetic flux in core
   D. direct current in secondary coil
   **Answer: B** — Induction requires changing flux, so AC is needed.

499. [Electricity and Magnetism Basics] Try this practice item: a capacitor of 20 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A. 120 microcoulombs
   B. 150 microcoulombs
   C. 100 microcoulombs
   D. 200 microcoulombs
   **Answer: C** — Q = CV = 20x5 = 100 microcoulombs.

500. [Dynamics and Newton's Laws] A student asks: a 9 kg sledge is on a 30 degree slope, g = 10 m/s^2. What is weight component down slope, using sin30 = 0.5?
   A. 40.5 N
   B. 54.0 N
   C. 36.0 N
   D. 45.0 N
   **Answer: D** — Component = mg sin(theta) = 9x10x0.5 = 45 N.

501. [Momentum] Try this practice item: a 3 kg trolley speeds up from 6 m/s to 11 m/s in same direction. What is its momentum change size?
   A. 15.0 kg m/s
   B. 22.5 kg m/s
   C. 3.75 kg m/s
   D. 7.50 kg m/s
   **Answer: A** — Delta p = m(v-u) = 3x5 = 15 kg m/s.

502. [Thermodynamics Basics] During melting of ice at constant pressure, temperature:
   A. rises steadily while ice melts
   B. falls steadily while ice melts
   C. stays constant while latent heat is absorbed
   D. rises then falls during melting
   **Answer: C** — Energy breaks bonds during phase change, temperature constant.

503. [Waves and Sound] For revision practice, a wave frequency is 50 Hz and wavelength 0.5 m. What is wave speed?
   A. 25.00 m/s
   B. 18.75 m/s
   C. 31.25 m/s
   D. 12.50 m/s
   **Answer: A** — v = f lambda = 50x0.5 = 25 m/s.

504. [Waves and Sound] A student asks: a string length 1 m fixed both ends has wave speed 320 m/s. What is fundamental frequency?
   A. 128.0 Hz
   B. 160.0 Hz
   C. 64.0 Hz
   D. 96.0 Hz
   **Answer: B** — f = v/(2L) = 320/(2x1) = 160 Hz.

505. [Fluids] Try this practice item: a force of 250 N acts on area 0.5 m^2. What pressure is produced?
   A. 450 Pa
   B. 500 Pa
   C. 550 Pa
   D. 650 Pa
   **Answer: B** — P = F/A = 250/0.5 = 500 Pa.

506. [Fluids] A student asks: water flows at 9 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A. 0.135 m^3/s
   B. 0.225 m^3/s
   C. 0.180 m^3/s
   D. 0.090 m^3/s
   **Answer: C** — Q = Av = 0.02x9 = 0.18 m^3/s.

507. [Thermodynamics Basics] Try this practice item: a substance latent heat is 200 kJ/kg. How much heat melts 3.5 kg at melting point?
   A. 1400.0 kJ
   B. 840.0 kJ
   C. 700.0 kJ
   D. 1050.0 kJ
   **Answer: C** — Q = mL = 3.5x200 = 700 kJ.

508. [Rotational Motion] Try this practice item: a point 0.5 m from axis has angular acceleration 8 rad/s^2. What is tangential acceleration?
   A. 4.0 m/s^2
   B. 2.4 m/s^2
   C. 5.6 m/s^2
   D. 7.2 m/s^2
   **Answer: A** — a_t = r alpha = 0.5x8 = 4 m/s^2.

509. [Kinematics] Two objects fall from rest in vacuum from the same height, one much heavier. They reach the ground:
   A. lighter first, with larger acceleration
   B. together, with the same acceleration
   C. together, but with different speeds
   D. heavier first, with larger acceleration
   **Answer: B** — In vacuum all objects fall with acceleration g regardless of mass.

510. [Momentum] Try this practice item: a 3 kg ball at 11 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A. 7.00 m/s
   B. 8.75 m/s
   C. 3.50 m/s
   D. 5.25 m/s
   **Answer: A** — Momentum: 3x11 = 3x4+3v2, so v2 = 7 m/s.

511. [Work, Energy and Power] Try this practice item: what is kinetic energy of a 2 kg ball moving at 4 m/s?
   A. 9.60 J
   B. 16.00 J
   C. 22.40 J
   D. 28.80 J
   **Answer: B** — KE = (1/2)mv^2 = 0.5x2x4^2 = 16 J.

512. [Rotational Motion] Try this practice item: a shaft rotates at 4 revolutions per second. What is angular velocity, using pi = 3.14?
   A. 22.61 rad/s
   B. 30.14 rad/s
   C. 20.10 rad/s
   D. 25.12 rad/s
   **Answer: D** — omega = 2 pi f = 2x3.14x4 = 25.12 rad/s.

513. [Gravitation] Escape speed from a planet is:
   A. half of the surface orbit speed
   B. square root of two times surface orbit speed
   C. two times the surface orbit speed
   D. equal to the surface orbit speed
   **Answer: B** — v_escape = sqrt(2GM/r) = sqrt(2) v_orbit.

514. [Momentum] In an exam-style question, a 2 kg ball at 10 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A. 4 m/s
   B. 2 m/s
   C. 3 m/s
   D. 5 m/s
   **Answer: A** — Momentum: 2x10 = 2x4+3v2, so v2 = 4 m/s.

515. [Fluids] A student asks: water density 1000 kg/m^3 speeds from 2 m/s to 4 m/s at same height in pipe sample 6. By how much does pressure fall?
   A. 6000 Pa
   B. 7500 Pa
   C. 9000 Pa
   D. 4500 Pa
   **Answer: A** — Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(4^2-2^2) = 6000 Pa.

516. [Dynamics and Newton's Laws] In an exam-style question, a 2 kg block rests on a 30 degree incline, g = 10 m/s^2. What is normal force, using cos30 = 0.866?
   A. 17.32 N
   B. 25.98 N
   C. 12.99 N
   D. 21.65 N
   **Answer: A** — N = mg cos(theta) = 2x10x0.866 = 17.32 N.

517. [Electricity and Magnetism Basics] Try this practice item: a wire length 0.4 m carrying 3 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A. 0.45 N
   B. 0.75 N
   C. 0.60 N
   D. 0.90 N
   **Answer: C** — F = BIL = 0.5x3x0.4 = 0.6 N.

518. [Fluids] Try this practice item: water flows at 4 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A. 0.06 m^3/s
   B. 0.08 m^3/s
   C. 0.10 m^3/s
   D. 0.04 m^3/s
   **Answer: B** — Q = Av = 0.02x4 = 0.08 m^3/s.

519. [Units and Measurement] A student asks: a metal sample has mass 3 kg and volume 0.5 m^3. What is its density?
   A. 7.2 kg/m^3
   B. 4.8 kg/m^3
   C. 6.0 kg/m^3
   D. 5.4 kg/m^3
   **Answer: C** — Density = m/V = 3/0.5 = 6 kg/m^3.

520. [Work, Energy and Power] Try this practice item: a 2 kg load is lifted 3 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A. 66 J
   B. 75 J
   C. 60 J
   D. 90 J
   **Answer: C** — GPE = mgh = 2x10x3 = 60 J.

521. [Optics Basics] White light splits into colours in a prism because:
   A. colours travel at same speed in glass
   B. prism reflects colours separately always
   C. prism adds colour to white light
   D. different colours refract by different amounts
   **Answer: D** — Dispersion: refractive index depends on wavelength.

522. [Thermodynamics Basics] A student asks: an ideal gas has n = 2 mol, T = 300 K, V = 0.07 m^3, R = 8.3 J/mol K. What is pressure?
   A. 1.07e+05 Pa
   B. 1.78e+04 Pa
   C. 3.56e+04 Pa
   D. 7.11e+04 Pa
   **Answer: D** — P = nRT/V = 2x8.3x300/0.07 = 71142.9 Pa.

523. [Momentum] Try this practice item: a 2 kg projectile leaves a stationary 35 kg launcher at 35 m/s. What is launcher recoil speed?
   A. 2.2 m/s
   B. 2.5 m/s
   C. 3.0 m/s
   D. 2.0 m/s
   **Answer: D** — Zero total momentum: recoil = 2x35/35 = 2 m/s opposite direction.

524. [Rotational Motion] In an exam-style question, a point on a wheel rim radius 2 m moves at 6 m/s. What is angular velocity?
   A. 3.00 rad/s
   B. 3.75 rad/s
   C. 4.50 rad/s
   D. 2.25 rad/s
   **Answer: A** — omega = v/r = 6/2 = 3 rad/s.

525. [Units and Measurement] Two perpendicular forces of 18 N and 24 N act on a sledge. What is the size of their resultant force?
   A. 30.00 N
   B. 45.00 N
   C. 7.50 N
   D. 15.00 N
   **Answer: A** — Resultant = sqrt(18^2+24^2) = 30 N by Pythagoras.

526. [Momentum] In an exam-style question, a 2 kg trolley speeds up from 2 m/s to 7 m/s in same direction. What is its momentum change size?
   A. 10.0 kg m/s
   B. 2.50 kg m/s
   C. 5.00 kg m/s
   D. 15.0 kg m/s
   **Answer: A** — Delta p = m(v-u) = 2x5 = 10 kg m/s.

527. [Optics Basics] Image in a plane mirror is:
   A. virtual, inverted and larger than object
   B. real, upright and same size object
   C. real, inverted and smaller than object
   D. virtual, upright and same size as object
   **Answer: D** — Plane mirror image is virtual, upright, same size.

528. [Optics Basics] Total internal reflection is used in:
   A. prisms splitting white light colours
   B. plane mirrors forming virtual images
   C. optical fibres carrying light signals
   D. convex lenses focusing sunlight rays
   **Answer: C** — Fibres guide light by repeated total internal reflection.

529. [Units and Measurement] Work this out: a liquid has density 1.8 g/cm^3. What is this density in kg/m^3?
   A. 720.0 kg/m^3
   B. 1080.0 kg/m^3
   C. 1440.0 kg/m^3
   D. 1800.0 kg/m^3
   **Answer: D** — Multiply g/cm^3 by 1000: 1.8 x 1000 = 1800 kg/m^3.

530. [Kinematics] In an exam-style question, two trains approach each other at 8 m/s and 6 m/s. What is their relative speed of approach?
   A. 7.00 m/s
   B. 21.00 m/s
   C. 3.50 m/s
   D. 14.00 m/s
   **Answer: D** — Approaching speeds add: 8+6 = 14 m/s.

531. [Kinematics] A crate starts at 3 m/s, accelerates at 2 m/s^2 for 4 s. How far does it travel?
   A. 56 m
   B. 14 m
   C. 28 m
   D. 42 m
   **Answer: C** — s = ut+(1/2)at^2 = 3x4+0.5x2x4^2 = 28 m.

532. [Work, Energy and Power] In an exam-style question, what is kinetic energy of a 3 kg ball moving at 14 m/s?
   A. 294.0 J
   B. 176.4 J
   C. 411.6 J
   D. 529.2 J
   **Answer: A** — KE = (1/2)mv^2 = 0.5x3x14^2 = 294 J.

533. [Electricity and Magnetism Basics] In an exam-style question, distance between two point charges in setup 3 is divided by 2, charges unchanged. Electrostatic force becomes:
   A. 4 times original force
   B. 1/2 of original force
   C. 1/4 of original force
   D. 2 times original force
   **Answer: A** — Coulomb inverse square law: factor 2^2 = 4.

534. [Waves and Sound] A transverse wave vibrates:
   A. only at the source of wave
   B. parallel to direction of travel
   C. in circles around travel direction
   D. perpendicular to direction of travel
   **Answer: D** — Transverse vibration is perpendicular to propagation.

535. [Units and Measurement] Try this practice item: a length whose true value is 110 cm is measured as 114 cm. What is the percentage error?
   A. 3.636 %
   B. 8.636 %
   C. 13.640 %
   D. 28.640 %
   **Answer: A** — Percentage error = 4/110 x 100 = 3.63636%.

536. [Fluids] Try this practice item: a hydraulic press small piston force is 100 N and large piston area is 6 times small area. What force does large piston exert?
   A. 900.0 N
   B. 600.0 N
   C. 1200.0 N
   D. 300.0 N
   **Answer: B** — Same pressure: F2 = F1 x area ratio = 100x6 = 600 N.

537. [Optics Basics] Work this out: a lens focal length is 30 cm. What is its power in dioptres?
   A. 6.000 dioptres
   B. 2.000 dioptres
   C. 4.667 dioptres
   D. 3.333 dioptres
   **Answer: D** — P = 1/f in metres = 1/0.3 = 3.33333 dioptres.

538. [Rotational Motion] In an exam-style question, a point 0.5 m from axis has angular acceleration 18 rad/s^2. What is tangential acceleration?
   A. 5.40 m/s^2
   B. 12.60 m/s^2
   C. 16.20 m/s^2
   D. 9.00 m/s^2
   **Answer: D** — a_t = r alpha = 0.5x18 = 9 m/s^2.

539. [Momentum] Work this out: a 4 kg trolley speeds up from 4 m/s to 9 m/s in same direction. What is its momentum change size?
   A. 10 kg m/s
   B. 30 kg m/s
   C. 20 kg m/s
   D. 5.0 kg m/s
   **Answer: C** — Delta p = m(v-u) = 4x5 = 20 kg m/s.

540. [Thermodynamics Basics] The second law of thermodynamics implies a heat engine:
   A. creates energy from nothing freely
   B. can convert all heat into work
   C. cannot convert all heat into work
   D. needs no cold reservoir at all
   **Answer: C** — Some heat must be rejected to a cold reservoir.

541. [Rotational Motion] Work this out: a point 0.5 m from axis has angular acceleration 6 rad/s^2. What is tangential acceleration?
   A. 1.8 m/s^2
   B. 3.0 m/s^2
   C. 4.2 m/s^2
   D. 5.4 m/s^2
   **Answer: B** — a_t = r alpha = 0.5x6 = 3 m/s^2.

542. [Work, Energy and Power] For revision practice, a motor does 600 J of work in 3 s. What is its power?
   A. 150 W
   B. 250 W
   C. 100 W
   D. 200 W
   **Answer: D** — P = W/t = 600/3 = 200 W.

543. [Electricity and Magnetism Basics] Try this practice item: an appliance on 12 V supply draws 3 A. What electrical power does it use?
   A. 54.0 W
   B. 36.0 W
   C. 9.0 W
   D. 18.0 W
   **Answer: B** — P = VI = 12x3 = 36 W.

544. [Rotational Motion] A student asks: what net torque gives a rotor of moment of inertia 4 kg m^2 angular acceleration 3 rad/s^2?
   A. 3.0 N m
   B. 6.0 N m
   C. 18 N m
   D. 12 N m
   **Answer: D** — tau = I alpha = 4x3 = 12 N m.

545. [Fluids] A steel ship floats although steel is denser than water because:
   A. hull displaces large volume of water
   B. water pressure pushes ship upward only
   C. gravity acts less on ships at sea
   D. steel becomes less dense in water
   **Answer: A** — Average density including air spaces is low; displaced water weight balances ship.

546. [Units and Measurement] In an exam-style question, a length whose true value is 50 cm is measured as 52 cm. What is the percentage error?
   A. 29.0 %
   B. 9.0 %
   C. 14.0 %
   D. 4.0 %
   **Answer: D** — Percentage error = 2/50 x 100 = 4%.

547. [Kinematics] A block speeds up from 5 m/s to 13 m/s in 4 s. What is its acceleration?
   A. 2.2 m/s^2
   B. 2.5 m/s^2
   C. 2.0 m/s^2
   D. 3.0 m/s^2
   **Answer: C** — a = (v-u)/t = (13-5)/4 = 2 m/s^2.

548. [Kinematics] Try this practice item: a stone is dropped from rest, g = 10 m/s^2. What is its speed after 7 s, ignoring air resistance?
   A. 63 m/s
   B. 84 m/s
   C. 56 m/s
   D. 70 m/s
   **Answer: D** — v = gt = 10x7 = 70 m/s.

549. [Fluids] In an exam-style question, what extra pressure does water density 1000 kg/m^3 give at depth 3 m, g = 10 m/s^2?
   A. 4.5e+04 Pa
   B. 3.0e+04 Pa
   C. 7500.00 Pa
   D. 1.5e+04 Pa
   **Answer: B** — delta P = rho g h = 1000x10x3 = 30000 Pa.

550. [Rotational Motion] In an exam-style question, a shaft rotates at 7 revolutions per second. What is angular velocity, using pi = 3.14?
   A. 35.17 rad/s
   B. 39.56 rad/s
   C. 52.75 rad/s
   D. 43.96 rad/s
   **Answer: D** — omega = 2 pi f = 2x3.14x7 = 43.96 rad/s.

551. [Thermodynamics Basics] Try this practice item: an ideal gas has n = 2 mol, T = 300 K, V = 0.05 m^3, R = 8.3 J/mol K. What is pressure?
   A. 4.98e+04 Pa
   B. 1.49e+05 Pa
   C. 2.49e+04 Pa
   D. 9.96e+04 Pa
   **Answer: D** — P = nRT/V = 2x8.3x300/0.05 = 99600 Pa.

552. [Thermodynamics Basics] A student asks: a Carnot engine works between 550 K and 300 K. What is maximum efficiency?
   A. 60.45 %
   B. 45.45 %
   C. 30.45 %
   D. 50.45 %
   **Answer: B** — Efficiency = (1-Tc/Th)x100 = (1-300/550)x100 = 45.4545%.

553. [Fluids] Work this out: what extra pressure does water density 1000 kg/m^3 give at depth 7 m, g = 10 m/s^2?
   A. 1.75e+04 Pa
   B. 3.50e+04 Pa
   C. 7.00e+04 Pa
   D. 1.05e+05 Pa
   **Answer: C** — delta P = rho g h = 1000x10x7 = 70000 Pa.

554. [Momentum] Try this practice item: a force of 40 N acts on a ball for 0.5 s. What impulse is given?
   A. 20 N s
   B. 22 N s
   C. 26 N s
   D. 18 N s
   **Answer: A** — Impulse = Ft = 40x0.5 = 20 N s.

555. [Momentum] What is momentum of a 2 kg cart moving at 3 m/s?
   A. 4.8 kg m/s
   B. 6.0 kg m/s
   C. 2.4 kg m/s
   D. 3.6 kg m/s
   **Answer: B** — p = mv = 2x3 = 6 kg m/s.

556. [Rotational Motion] A student asks: a solid disc mass 12 kg radius 1 m rotates about centre. What is its moment of inertia?
   A. 2.4 kg m^2
   B. 6.0 kg m^2
   C. 3.6 kg m^2
   D. 4.8 kg m^2
   **Answer: B** — I = (1/2)MR^2 = 0.5x12x1^2 = 6 kg m^2.

557. [Optics Basics] For a gem sample trial 3, refractive index to air is 1.155. Using sin(c)=1/n, what is critical angle?
   A. 60 degrees
   B. 45 degrees
   C. 75 degrees
   D. 30 degrees
   **Answer: A** — sin(c) = 1/1.155, giving c = 60 degrees.

558. [Waves and Sound] Try this practice item: a string length 1.25 m fixed both ends has wave speed 260 m/s. What is fundamental frequency?
   A. 104.00 Hz
   B. 83.20 Hz
   C. 41.60 Hz
   D. 62.40 Hz
   **Answer: A** — f = v/(2L) = 260/(2x1.25) = 104 Hz.

559. [Rotational Motion] Try this practice item: a wheel angular velocity rises from 6 rad/s to 18 rad/s in 3 s. What is angular acceleration?
   A. 4.0 rad/s^2
   B. 3.6 rad/s^2
   C. 4.4 rad/s^2
   D. 5.2 rad/s^2
   **Answer: A** — alpha = (18-6)/3 = 4 rad/s^2.

560. [Thermodynamics Basics] In an exam-style question, a gas volume 9 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A. 14.85 litres
   B. 13.50 litres
   C. 17.55 litres
   D. 12.15 litres
   **Answer: B** — Charles: V2 = V1T2/T1 = 9x450/300 = 13.5 litres.

561. [Dynamics and Newton's Laws] In an exam-style question, a spring of constant 400 N/m is stretched by 0.2 m. What force does it exert?
   A. 80.0 N
   B. 160.0 N
   C. 96.0 N
   D. 120.0 N
   **Answer: A** — F = kx = 400x0.2 = 80 N.

562. [Thermodynamics Basics] In an exam-style question, an ideal gas has n = 2 mol, T = 300 K, V = 0.10 m^3, R = 8.3 J/mol K. What is pressure?
   A. 4.98e+04 Pa
   B. 1.24e+04 Pa
   C. 2.49e+04 Pa
   D. 7.47e+04 Pa
   **Answer: A** — P = nRT/V = 2x8.3x300/0.10 = 49800 Pa.

563. [Thermodynamics Basics] In an exam-style question, a substance latent heat is 200 kJ/kg. How much heat melts 4 kg at melting point?
   A. 800.0 kJ
   B. 1200.0 kJ
   C. 1600.0 kJ
   D. 960.0 kJ
   **Answer: A** — Q = mL = 4x200 = 800 kJ.

564. [Rotational Motion] Try this practice item: a solid disc mass 8 kg radius 1 m rotates about centre. What is its moment of inertia?
   A. 3.2 kg m^2
   B. 1.6 kg m^2
   C. 4.0 kg m^2
   D. 2.4 kg m^2
   **Answer: C** — I = (1/2)MR^2 = 0.5x8x1^2 = 4 kg m^2.

565. [Dynamics and Newton's Laws] Try this practice item: a 8 kg sledge is on a 60 degree slope, g = 10 m/s^2. What is weight component down slope, using sin60 = 0.866?
   A. 55.42 N
   B. 69.28 N
   C. 62.35 N
   D. 83.14 N
   **Answer: B** — Component = mg sin(theta) = 8x10x0.866 = 69.28 N.

566. [Electricity and Magnetism Basics] In an exam-style question, a current of 3 A flows for 40 s. How much charge passes?
   A. 90.0 C
   B. 120.0 C
   C. 150.0 C
   D. 60.0 C
   **Answer: B** — Q = It = 3x40 = 120 C.

567. [Electricity and Magnetism Basics] In a series circuit, which quantity is the same everywhere?
   A. current through each component
   B. resistance of each component
   C. voltage across each component
   D. power used by each component
   **Answer: A** — Series components share the same current.

568. [Waves and Sound] A student asks: a wave frequency is 40 Hz and wavelength 0.5 m. What is wave speed?
   A. 10 m/s
   B. 15 m/s
   C. 25 m/s
   D. 20 m/s
   **Answer: D** — v = f lambda = 40x0.5 = 20 m/s.

569. [Fluids] Try this practice item: water density 1000 kg/m^3 speeds from 2 m/s to 6 m/s at same height in pipe sample 3. By how much does pressure fall?
   A. 2.0e+04 Pa
   B. 1.6e+04 Pa
   C. 2.4e+04 Pa
   D. 1.2e+04 Pa
   **Answer: B** — Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(6^2-2^2) = 16000 Pa.

570. [Electricity and Magnetism Basics] Work this out: a current of 5 A flows for 60 s. How much charge passes?
   A. 300 C
   B. 375 C
   C. 150 C
   D. 225 C
   **Answer: A** — Q = It = 5x60 = 300 C.

571. [Kinematics] Try this practice item: a cyclist covers 30 m in 6 s at steady speed. What is the cyclist's speed?
   A. 3 m/s
   B. 7 m/s
   C. 5 m/s
   D. 9 m/s
   **Answer: C** — Speed = distance/time = 30/6 = 5 m/s.

572. [Momentum] Work this out: a 2 kg ball at 16 m/s hits a stationary 3 kg ball; first ball continues at 4 m/s same direction. What is second ball speed?
   A. 6.0 m/s
   B. 8.0 m/s
   C. 10.0 m/s
   D. 4.0 m/s
   **Answer: B** — Momentum: 2x16 = 2x4+3v2, so v2 = 8 m/s.

573. [Thermodynamics Basics] Work this out: a gas volume 5 litres at 300 K is heated at constant pressure to 450 K. What is new volume?
   A. 9.75 litres
   B. 6.75 litres
   C. 8.25 litres
   D. 7.50 litres
   **Answer: D** — Charles: V2 = V1T2/T1 = 5x450/300 = 7.5 litres.

574. [Gravitation] A planet farther from the Sun has an orbital period that is:
   A. shorter, moving more quickly around Sun
   B. longer, moving more slowly around Sun
   C. same, moving at same speed always
   D. longer, moving more quickly around Sun
   **Answer: B** — Kepler's law: larger orbit means longer period and slower speed.

575. [Dynamics and Newton's Laws] A book rests on a table. The reaction partner to Earth's pull on the book is:
   A. the book pushing downward on table
   B. the book pulling upward on Earth
   C. Earth pushing downward on table
   D. the table pushing upward on book
   **Answer: B** — Action-reaction pairs act on different objects: Earth-book and book-Earth.

576. [Units and Measurement] In an exam-style question, a laboratory bench is 175 cm long. What is its length in metres?
   A. 2.625 m
   B. 1.750 m
   C. 1.312 m
   D. 2.188 m
   **Answer: B** — Divide centimetres by 100: 175/100 = 1.75 m.

577. [Work, Energy and Power] A student asks: a motor does 1500 J of work in 6 s. What is its power?
   A. 125.0 W
   B. 187.5 W
   C. 312.5 W
   D. 250.0 W
   **Answer: D** — P = W/t = 1500/6 = 250 W.

578. [Dynamics and Newton's Laws] A spacecraft drifts at constant velocity far from planets with engines off. This is explained by:
   A. Newton's first law of motion
   B. Newton's third law of cooling
   C. the law of conservation of charge
   D. Newton's second law of heating
   **Answer: A** — With no net force, velocity stays constant by the first law.

579. [Work, Energy and Power] In an exam-style question, an engine exerts 75 N while moving at 5 m/s in force direction. What power does it deliver?
   A. 750.0 W
   B. 187.5 W
   C. 562.5 W
   D. 375.0 W
   **Answer: D** — P = Fv = 75x5 = 375 W.

580. [Work, Energy and Power] A force of 60 N pulls a sledge 7 m at 60 degrees to displacement. How much work is done?
   A. 210.00 J
   B. 52.50 J
   C. 105.00 J
   D. 315.00 J
   **Answer: A** — W = Fs cos60 = 60x7x0.5 = 210 J.

581. [Electricity and Magnetism Basics] Electric current is defined as:
   A. energy carried by each charge
   B. resistance offered to charge flow
   C. rate of flow of electric charge
   D. amount of charge stored in battery
   **Answer: C** — I = Q/t, charge per second.

582. [Optics Basics] Work this out: an object height 7 cm forms image with magnification 4. What is image height?
   A. 36.4 cm
   B. 25.2 cm
   C. 30.8 cm
   D. 28.0 cm
   **Answer: D** — Image height = magnification x object height = 4x7 = 28 cm.

583. [Waves and Sound] An ambulance siren sounds higher pitched as it approaches because:
   A. wavefronts are stretched ahead source
   B. sound speed increases toward observer
   C. wavefronts are compressed ahead of source
   D. amplitude increases toward observer
   **Answer: C** — Doppler effect compresses wavelength ahead of moving source.

584. [Thermodynamics Basics] Work this out: a substance latent heat is 200 kJ/kg. How much heat melts 2 kg at melting point?
   A. 400 kJ
   B. 600 kJ
   C. 800 kJ
   D. 480 kJ
   **Answer: A** — Q = mL = 2x200 = 400 kJ.

585. [Work, Energy and Power] Work this out: an engine exerts 125 N while moving at 7 m/s in force direction. What power does it deliver?
   A. 875.00 W
   B. 1750.00 W
   C. 437.50 W
   D. 1312.00 W
   **Answer: A** — P = Fv = 125x7 = 875 W.

586. [Thermodynamics Basics] Try this practice item: how much heat raises 1 kg of liquid specific heat 4000 J/kg K by 5 K?
   A. 2.0e+04 J
   B. 1.6e+04 J
   C. 1.8e+04 J
   D. 2.4e+04 J
   **Answer: A** — Q = mc delta T = 1x4000x5 = 20000 J.

587. [Kinematics] A block starts at 5 m/s, accelerates at 2 m/s^2 for 6 s. How far does it travel?
   A. 99.0 m
   B. 66.0 m
   C. 132.0 m
   D. 33.0 m
   **Answer: B** — s = ut+(1/2)at^2 = 5x6+0.5x2x6^2 = 66 m.

588. [Electricity and Magnetism Basics] Work this out: a 24 V battery is connected across a 3 ohm resistor. What current flows?
   A. 10.40 A
   B. 7.20 A
   C. 8.00 A
   D. 8.80 A
   **Answer: C** — I = V/R = 24/3 = 8 A.

589. [Rotational Motion] Torque is greatest when the applied force is:
   A. perpendicular to the lever arm
   B. parallel to the lever arm
   C. along the axis of rotation
   D. applied at the pivot point
   **Answer: A** — tau = Fr sin(theta), maximum at theta = 90 degrees.

590. [Units and Measurement] Try this practice item: a metal sample has mass 6 kg and volume 0.5 m^3. What is its density?
   A. 10.80 kg/m^3
   B. 14.40 kg/m^3
   C. 9.60 kg/m^3
   D. 12.00 kg/m^3
   **Answer: D** — Density = m/V = 6/0.5 = 12 kg/m^3.

591. [Kinematics] In an exam-style question, a projectile is launched at 18 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A. 42.12 m
   B. 32.40 m
   C. 29.16 m
   D. 35.64 m
   **Answer: B** — Range = u^2 sin90/g = 18^2/10 = 32.4 m.

592. [Units and Measurement] In an exam-style question, a metal sample has mass 2 kg and volume 0.5 m^3. What is its density?
   A. 3.2 kg/m^3
   B. 4.0 kg/m^3
   C. 3.6 kg/m^3
   D. 4.8 kg/m^3
   **Answer: B** — Density = m/V = 2/0.5 = 4 kg/m^3.

593. [Units and Measurement] Two perpendicular forces of 9 N and 12 N act on a crate. What is the size of their resultant force?
   A. 7.50 N
   B. 22.50 N
   C. 3.75 N
   D. 15.00 N
   **Answer: D** — Resultant = sqrt(9^2+12^2) = 15 N by Pythagoras.

594. [Momentum] What is momentum of a 5 kg block moving at 6 m/s?
   A. 24 kg m/s
   B. 12 kg m/s
   C. 18 kg m/s
   D. 30 kg m/s
   **Answer: D** — p = mv = 5x6 = 30 kg m/s.

595. [Waves and Sound] In an exam-style question, a vibrating source makes 16 cycles per second. What is its period?
   A. 0.03125 s
   B. 0.09375 s
   C. 0.06250 s
   D. 0.12500 s
   **Answer: C** — T = 1/f = 1/16 = 0.0625 s.

596. [Kinematics] Work this out: two trains approach each other at 7 m/s and 5 m/s. What is their relative speed of approach?
   A. 6.0 m/s
   B. 12.0 m/s
   C. 18.0 m/s
   D. 3.0 m/s
   **Answer: B** — Approaching speeds add: 7+5 = 12 m/s.

597. [Work, Energy and Power] A force of 20 N pulls a cart 3 m at 60 degrees to displacement. How much work is done?
   A. 45.00 J
   B. 7.50 J
   C. 30.00 J
   D. 15.00 J
   **Answer: C** — W = Fs cos60 = 20x3x0.5 = 30 J.

598. [Rotational Motion] Hard item: a hoop mass 4 kg radius 0.30 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A. 2.500 m/s^2
   B. 2.750 m/s^2
   C. 3.125 m/s^2
   D. 3.750 m/s^2
   **Answer: A** — For this shape a = 0.5 g sin30 = 0.5x10x0.5 = 2.5 m/s^2.

599. [Optics Basics] Angle of incidence in reflection is measured from:
   A. the reflected ray direction always
   B. the edge of the mirror frame
   C. the reflecting surface itself always
   D. the normal to the reflecting surface
   **Answer: D** — Optical angles are measured from the normal.

600. [Thermodynamics Basics] Thermal expansion of a metal bridge is allowed for by:
   A. fixing both ends rigidly always
   B. painting bridge a dark colour
   C. expansion gaps at ends of bridge
   D. making bridge from heavier metal
   **Answer: C** — Gaps let the bridge expand without buckling.

601. [Dynamics and Newton's Laws] A 4 kg box is pushed with 90 N against 10 N friction. What is its acceleration?
   A. 10 m/s^2
   B. 20 m/s^2
   C. 15 m/s^2
   D. 25 m/s^2
   **Answer: B** — Net force = 90-10 = 80 N; a = 80/4 = 20 m/s^2.

602. [Units and Measurement] Work this out: a laboratory bench is 150 cm long. What is its length in metres?
   A. 1.875 m
   B. 2.250 m
   C. 1.125 m
   D. 1.500 m
   **Answer: D** — Divide centimetres by 100: 150/100 = 1.5 m.

603. [Units and Measurement] In an exam-style question, a delivery vehicle travels at 90 km/h on a straight road. What is this speed in m/s?
   A. 50.0 m/s
   B. 12.5 m/s
   C. 25.0 m/s
   D. 37.5 m/s
   **Answer: C** — Divide by 3.6: 90/3.6 = 25 m/s.

604. [Waves and Sound] When a wave passes into a different medium, which stays constant?
   A. wavelength of the wave
   B. frequency set by the source
   C. speed of the wave
   D. amplitude of the wave
   **Answer: B** — Source sets frequency; speed and wavelength change.

605. [Momentum] In an exam-style question, a 3 kg trolley at 6 m/s sticks to a 1 kg trolley moving at -2 m/s. What is common velocity?
   A. 5.6 m/s
   B. 7.2 m/s
   C. 2.4 m/s
   D. 4.0 m/s
   **Answer: D** — Momentum conserved: v = (3x6+1x-2)/4 = 4 m/s.

606. [Gravitation] A student asks: a satellite orbit radius becomes 4 times larger around same planet; original period was 2 hours. What is new period?
   A. 19.2 hours
   B. 12.8 hours
   C. 16.0 hours
   D. 14.4 hours
   **Answer: C** — T proportional to r^(3/2): factor 4^1.5 = 8, period = 2x8 = 16 hours.

607. [Kinematics] A box starts at 8 m/s, accelerates at 2 m/s^2 for 5 s. How far does it travel?
   A. 32.50 m
   B. 97.50 m
   C. 130.00 m
   D. 65.00 m
   **Answer: D** — s = ut+(1/2)at^2 = 8x5+0.5x2x5^2 = 65 m.

608. [Kinematics] In an exam-style question, a cyclist covers 40 m in 5 s at steady speed. What is the cyclist's speed?
   A. 11.20 m/s
   B. 14.40 m/s
   C. 8.00 m/s
   D. 4.80 m/s
   **Answer: C** — Speed = distance/time = 40/5 = 8 m/s.

609. [Fluids] In an exam-style question, water density 1000 kg/m^3 speeds from 2 m/s to 8 m/s at same height in pipe sample 5. By how much does pressure fall?
   A. 4.50e+04 Pa
   B. 2.25e+04 Pa
   C. 3.00e+04 Pa
   D. 3.75e+04 Pa
   **Answer: C** — Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(8^2-2^2) = 30000 Pa.

610. [Electricity and Magnetism Basics] In an exam-style question, a capacitor of 40 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A. 200 microcoulombs
   B. 240 microcoulombs
   C. 300 microcoulombs
   D. 400 microcoulombs
   **Answer: A** — Q = CV = 40x5 = 200 microcoulombs.

611. [Gravitation] Try this practice item: for a circular orbit, GM/r = 12250000 m^2/s^2. What is orbital speed?
   A. 4375 m/s
   B. 3500 m/s
   C. 5250 m/s
   D. 2625 m/s
   **Answer: B** — v = sqrt(GM/r) = sqrt(12250000) = 3500 m/s.

612. [Kinematics] Work this out: a bus starts at 8 m/s and accelerates at 2 m/s^2 for 5 s. What is its final speed?
   A. 22.50 m/s
   B. 9.00 m/s
   C. 18.00 m/s
   D. 13.50 m/s
   **Answer: C** — v = u+at = 8+2x5 = 18 m/s.

613. [Optics Basics] For a optical fibre trial 5, refractive index to air is 1.414. Using sin(c)=1/n, what is critical angle?
   A. 15 degrees
   B. 45 degrees
   C. 30 degrees
   D. 60 degrees
   **Answer: B** — sin(c) = 1/1.414, giving c = 45 degrees.

614. [Momentum] In an exam-style question, a 2 kg projectile leaves a stationary 30 kg launcher at 90 m/s. What is launcher recoil speed?
   A. 7.5 m/s
   B. 9.0 m/s
   C. 6.0 m/s
   D. 6.6 m/s
   **Answer: C** — Zero total momentum: recoil = 2x90/30 = 6 m/s opposite direction.

615. [Waves and Sound] Try this practice item: a wave frequency is 80 Hz and wavelength 0.5 m. What is wave speed?
   A. 50 m/s
   B. 20 m/s
   C. 30 m/s
   D. 40 m/s
   **Answer: D** — v = f lambda = 80x0.5 = 40 m/s.

616. [Fluids] In an exam-style question, a hydraulic press small piston force is 150 N and large piston area is 5 times small area. What force does large piston exert?
   A. 750.0 N
   B. 375.0 N
   C. 1125.0 N
   D. 1500.0 N
   **Answer: A** — Same pressure: F2 = F1 x area ratio = 150x5 = 750 N.

617. [Kinematics] A sledge speeds up from 6 m/s to 21 m/s in 5 s. What is its acceleration?
   A. 3.75 m/s^2
   B. 3.00 m/s^2
   C. 4.50 m/s^2
   D. 3.30 m/s^2
   **Answer: B** — a = (v-u)/t = (21-6)/5 = 3 m/s^2.

618. [Electricity and Magnetism Basics] Work this out: a capacitor of 60 microfarads is charged to 5 V. How much charge is stored in microcoulombs?
   A. 600 microcoulombs
   B. 300 microcoulombs
   C. 360 microcoulombs
   D. 450 microcoulombs
   **Answer: B** — Q = CV = 60x5 = 300 microcoulombs.

619. [Optics Basics] A student asks: light speed in material sample 4 is 1.25 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A. 0.6
   B. 1.2
   C. 3.6
   D. 2.4
   **Answer: D** — n = c/v = 3.0/1.25 = 2.4, no unit.

620. [Rotational Motion] Try this practice item: a force of 40 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A. 20 N m
   B. 30 N m
   C. 40 N m
   D. 10 N m
   **Answer: A** — Torque = Fr = 40x0.5 = 20 N m.

621. [Dynamics and Newton's Laws] In an exam-style question, a 11 kg box slides on a floor with kinetic friction coefficient 0.4, g = 10 m/s^2. What is friction force?
   A. 44 N
   B. 88 N
   C. 22 N
   D. 66 N
   **Answer: A** — Friction = mu mg = 0.4x11x10 = 44 N.

622. [Optics Basics] Try this practice item: light speed in material sample 3 is 2.5 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A. 1.2
   B. 0.3
   C. 0.6
   D. 1.8
   **Answer: A** — n = c/v = 3.0/2.5 = 1.2, no unit.

623. [Kinematics] Work this out: a cyclist covers 54 m in 6 s at steady speed. What is the cyclist's speed?
   A. 12.60 m/s
   B. 9.00 m/s
   C. 16.20 m/s
   D. 5.40 m/s
   **Answer: B** — Speed = distance/time = 54/6 = 9 m/s.

624. [Rotational Motion] In an exam-style question, a solid disc mass 16 kg radius 1 m rotates about centre. What is its moment of inertia?
   A. 6.4 kg m^2
   B. 3.2 kg m^2
   C. 4.8 kg m^2
   D. 8.0 kg m^2
   **Answer: D** — I = (1/2)MR^2 = 0.5x16x1^2 = 8 kg m^2.

625. [Dynamics and Newton's Laws] Try this practice item: a rider moves in a circle of radius 5 m at 16 m/s. What is centripetal acceleration?
   A. 20.48 m/s^2
   B. 51.20 m/s^2
   C. 30.72 m/s^2
   D. 40.96 m/s^2
   **Answer: B** — a = v^2/r = 16^2/5 = 51.2 m/s^2 toward centre.

626. [Rotational Motion] Hard item: a solid sphere mass 3 kg radius 0.25 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A. 4.464 m/s^2
   B. 3.571 m/s^2
   C. 5.357 m/s^2
   D. 3.929 m/s^2
   **Answer: B** — For this shape a = 0.714 g sin30 = 0.714x10x0.5 = 3.57143 m/s^2.

627. [Waves and Sound] In an exam-style question, a string length 0.5 m fixed both ends has wave speed 280 m/s. What is fundamental frequency?
   A. 224 Hz
   B. 280 Hz
   C. 112 Hz
   D. 168 Hz
   **Answer: B** — f = v/(2L) = 280/(2x0.5) = 280 Hz.

628. [Gravitation] Work this out: two masses of 25 kg and 30 kg have separation multiplied by 2, masses unchanged. New gravitational force is:
   A. 1/4 of original force
   B. 1/2 of original force
   C. 2 times original force
   D. 4 times original force
   **Answer: A** — Inverse square law: factor 1/2^2 = 1/4.

629. [Gravitation] In an exam-style question, for a circular orbit, GM/r = 16000000 m^2/s^2. What is orbital speed?
   A. 5000 m/s
   B. 6000 m/s
   C. 3000 m/s
   D. 4000 m/s
   **Answer: D** — v = sqrt(GM/r) = sqrt(16000000) = 4000 m/s.

630. [Work, Energy and Power] Try this practice item: a motor does 2100 J of work in 4 s. What is its power?
   A. 656.2 W
   B. 262.5 W
   C. 525.0 W
   D. 393.8 W
   **Answer: C** — P = W/t = 2100/4 = 525 W.

631. [Thermodynamics Basics] Work this out: a gas at pressure 200 kPa volume 4 litres is compressed at constant temperature to 2 litres. What is new pressure?
   A. 160 kPa
   B. 240 kPa
   C. 400 kPa
   D. 320 kPa
   **Answer: C** — Boyle: P2 = P1V1/V2 = 200x4/2 = 400 kPa.

632. [Electricity and Magnetism Basics] Work this out: resistors 7 ohm and 4 ohm are in series. What is total resistance?
   A. 15.40 ohm
   B. 11.00 ohm
   C. 19.80 ohm
   D. 6.60 ohm
   **Answer: B** — Series resistances add: 7+4 = 11 ohm.

633. [Gravitation] Try this practice item: a satellite orbit radius becomes 9 times larger around same planet; original period was 3 hours. What is new period?
   A. 81.0 hours
   B. 97.2 hours
   C. 64.8 hours
   D. 72.9 hours
   **Answer: A** — T proportional to r^(3/2): factor 9^1.5 = 27, period = 3x27 = 81 hours.

634. [Work, Energy and Power] A compressed spring stores energy as:
   A. gravitational potential energy only
   B. elastic potential energy in the spring
   C. kinetic energy of the spring coils
   D. electrical energy in the metal
   **Answer: B** — Deformed elastic objects store elastic potential energy.

635. [Fluids] In an exam-style question, a force of 200 N acts on area 0.5 m^2. What pressure is produced?
   A. 400 Pa
   B. 440 Pa
   C. 520 Pa
   D. 360 Pa
   **Answer: A** — P = F/A = 200/0.5 = 400 Pa.

636. [Fluids] In an exam-style question, water flows at 8 m/s in a pipe, then pipe area becomes 1/4 of original. What is new speed?
   A. 48.0 m/s
   B. 32.0 m/s
   C. 35.2 m/s
   D. 40.0 m/s
   **Answer: B** — Continuity Av constant: area divided by 4, speed multiplied by 4: 32 m/s.

637. [Kinematics] Work this out: a projectile is launched with vertical component 25 m/s, g = 10 m/s^2. What maximum height does it reach above launch?
   A. 12.50 m
   B. 31.25 m
   C. 18.75 m
   D. 25.00 m
   **Answer: B** — Height = u_y^2/(2g) = 25^2/20 = 31.25 m.

638. [Fluids] Pressure in a liquid at a given depth acts:
   A. only upward toward the surface
   B. equally in all directions at that point
   C. only sideways against container walls
   D. only downward toward the bottom
   **Answer: B** — Fluid pressure acts equally in all directions.

639. [Fluids] Work this out: water density 1000 kg/m^3 speeds from 2 m/s to 5 m/s at same height in pipe sample 2. By how much does pressure fall?
   A. 1.58e+04 Pa
   B. 7875.000 Pa
   C. 1.31e+04 Pa
   D. 1.05e+04 Pa
   **Answer: D** — Bernoulli: delta P = (1/2)rho(v2^2-v1^2) = 500x(5^2-2^2) = 10500 Pa.

640. [Kinematics] A student asks: sample 5: a ball is dropped from rest for 6 s, g = 10 m/s^2. How far does it fall?
   A. 180 m
   B. 216 m
   C. 270 m
   D. 360 m
   **Answer: A** — Distance = (1/2)gt^2 = 0.5x10x6^2 = 180 m.

641. [Rotational Motion] In an exam-style question, a wheel angular velocity rises from 8 rad/s to 20 rad/s in 3 s. What is angular acceleration?
   A. 4.4 rad/s^2
   B. 4.0 rad/s^2
   C. 5.2 rad/s^2
   D. 3.6 rad/s^2
   **Answer: B** — alpha = (20-8)/3 = 4 rad/s^2.

642. [Kinematics] Try this practice item: sample 6: a ball is dropped from rest for 2 s, g = 10 m/s^2. How far does it fall?
   A. 40 m
   B. 24 m
   C. 30 m
   D. 20 m
   **Answer: D** — Distance = (1/2)gt^2 = 0.5x10x2^2 = 20 m.

643. [Thermodynamics Basics] In an exam-style question, how much heat raises 3 kg of liquid specific heat 4000 J/kg K by 30 K?
   A. 2.88e+05 J
   B. 3.60e+05 J
   C. 3.24e+05 J
   D. 4.32e+05 J
   **Answer: B** — Q = mc delta T = 3x4000x30 = 360000 J.

644. [Optics Basics] For a prism trial 6, refractive index to air is 1.155. Using sin(c)=1/n, what is critical angle?
   A. 45 degrees
   B. 75 degrees
   C. 30 degrees
   D. 60 degrees
   **Answer: D** — sin(c) = 1/1.155, giving c = 60 degrees.

645. [Waves and Sound] Try this practice item: two tuning forks frequencies 440 Hz and 443 Hz sound together. What is beat frequency?
   A. 3.6 Hz
   B. 3.0 Hz
   C. 2.4 Hz
   D. 2.7 Hz
   **Answer: B** — Beat frequency = |443-440| = 3 Hz.

646. [Units and Measurement] Which instrument is most suitable for measuring the diameter of a thin wire?
   A. a metre rule marked in centimetres
   B. a measuring cylinder marked in millilitres
   C. a spring balance marked in newtons
   D. a micrometer screw gauge in millimetres
   **Answer: D** — A micrometer measures small lengths such as wire diameter precisely.

647. [Thermodynamics Basics] Work this out: an ideal gas has n = 2 mol, T = 300 K, V = 0.09 m^3, R = 8.3 J/mol K. What is pressure?
   A. 2.77e+04 Pa
   B. 5.53e+04 Pa
   C. 8.30e+04 Pa
   D. 1.38e+04 Pa
   **Answer: B** — P = nRT/V = 2x8.3x300/0.09 = 55333.3 Pa.

648. [Work, Energy and Power] In an exam-style question, a motor does 2400 J of work in 5 s. What is its power?
   A. 480 W
   B. 600 W
   C. 240 W
   D. 360 W
   **Answer: A** — P = W/t = 2400/5 = 480 W.

649. [Electricity and Magnetism Basics] In an exam-style question, a wire length 0.4 m carrying 6 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A. 1.2 N
   B. 0.9 N
   C. 1.5 N
   D. 1.8 N
   **Answer: A** — F = BIL = 0.5x6x0.4 = 1.2 N.

650. [Waves and Sound] Work this out: an echo returns 2 s after a shout, sound speed 340 m/s, trial 1. How far away is reflecting wall?
   A. 425 m
   B. 340 m
   C. 510 m
   D. 255 m
   **Answer: B** — Distance = vt/2 = 340x2/2 = 340 m.

651. [Fluids] A hydraulic lift can multiply force because pressure in enclosed fluid:
   A. acts only on smaller piston side
   B. increases toward larger piston side
   C. decreases toward larger piston side
   D. is transmitted equally throughout fluid
   **Answer: D** — Pascal's principle transmits pressure equally.

652. [Optics Basics] In an exam-style question, light wavelength in vacuum is 600 nm in measurement 7; c = 3.0x10^8 m/s. What is frequency?
   A. 2.50e+14 Hz
   B. 3.75e+14 Hz
   C. 5.00e+14 Hz
   D. 6.25e+14 Hz
   **Answer: C** — f = c/lambda = 3.0x10^8/(600x10^-9) = 5e+14 Hz.

653. [Dynamics and Newton's Laws] In an exam-style question, a 5 kg sledge is on a 30 degree slope, g = 10 m/s^2. What is weight component down slope, using sin30 = 0.5?
   A. 22.5 N
   B. 30.0 N
   C. 20.0 N
   D. 25.0 N
   **Answer: D** — Component = mg sin(theta) = 5x10x0.5 = 25 N.

654. [Units and Measurement] Work this out: a length whose true value is 70 cm is measured as 74 cm. What is the percentage error?
   A. 30.7100 %
   B. 0.7143 %
   C. 5.7140 %
   D. 15.7100 %
   **Answer: C** — Percentage error = 4/70 x 100 = 5.71429%.

655. [Waves and Sound] Work this out: a string length 0.5 m fixed both ends has wave speed 200 m/s. What is fundamental frequency?
   A. 200.0 Hz
   B. 80.0 Hz
   C. 120.0 Hz
   D. 160.0 Hz
   **Answer: A** — f = v/(2L) = 200/(2x0.5) = 200 Hz.

656. [Optics Basics] In an exam-style question, light speed in material sample 1 is 1.5 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A. 2.0
   B. 1.0
   C. 3.0
   D. 0.5
   **Answer: A** — n = c/v = 3.0/1.5 = 2, no unit.

657. [Waves and Sound] Work this out: a vibrating source makes 8 cycles per second. What is its period?
   A. 0.2500 s
   B. 0.0625 s
   C. 0.1250 s
   D. 0.1875 s
   **Answer: C** — T = 1/f = 1/8 = 0.125 s.

658. [Electricity and Magnetism Basics] Work this out: resistors 30 ohm and 15 ohm are in parallel. What is equivalent resistance?
   A. 11.0 ohm
   B. 10.0 ohm
   C. 12.5 ohm
   D. 15.0 ohm
   **Answer: B** — 1/R = 1/30+1/15, so R = 10 ohm.

659. [Fluids] An object floats in water when:
   A. weight exceeds maximum upthrust
   B. upthrust equals weight of object
   C. object displaces no water volume
   D. density of object exceeds water
   **Answer: B** — Floating equilibrium: upthrust = weight.

660. [Gravitation] In an exam-style question, a satellite orbit radius becomes 4 times larger around same planet; original period was 6 hours. What is new period?
   A. 57.6 hours
   B. 38.4 hours
   C. 43.2 hours
   D. 48.0 hours
   **Answer: D** — T proportional to r^(3/2): factor 4^1.5 = 8, period = 6x8 = 48 hours.

661. [Optics Basics] Work this out: light speed in material sample 2 is 2.0 x10^8 m/s; c = 3.0 x10^8 m/s. What is refractive index?
   A. 0.375
   B. 1.500
   C. 0.750
   D. 2.250
   **Answer: B** — n = c/v = 3.0/2.0 = 1.5, no unit.

662. [Kinematics] For a projectile launched and landing at the same level, maximum range occurs at a launch angle of:
   A. 60 degrees above the horizontal line
   B. 90 degrees above the horizontal line
   C. 45 degrees above the horizontal line
   D. 30 degrees above the horizontal line
   **Answer: C** — Range uses sin(2theta), which is maximum when theta is 45 degrees.

663. [Dynamics and Newton's Laws] Work this out: a spring of constant 100 N/m is stretched by 0.2 m. What force does it exert?
   A. 40 N
   B. 24 N
   C. 30 N
   D. 20 N
   **Answer: D** — F = kx = 100x0.2 = 20 N.

664. [Gravitation] Work this out: for a circular orbit, GM/r = 25000000 m^2/s^2. What is orbital speed?
   A. 5000 m/s
   B. 3750 m/s
   C. 6250 m/s
   D. 7500 m/s
   **Answer: A** — v = sqrt(GM/r) = sqrt(25000000) = 5000 m/s.

665. [Thermodynamics Basics] Try this practice item: a Carnot engine works between 450 K and 300 K. What is maximum efficiency?
   A. 38.33 %
   B. 48.33 %
   C. 33.33 %
   D. 18.33 %
   **Answer: C** — Efficiency = (1-Tc/Th)x100 = (1-300/450)x100 = 33.3333%.

666. [Kinematics] In an exam-style question, a stone is dropped from rest, g = 10 m/s^2. What is its speed after 8 s, ignoring air resistance?
   A. 96 m/s
   B. 80 m/s
   C. 64 m/s
   D. 72 m/s
   **Answer: B** — v = gt = 10x8 = 80 m/s.

667. [Electricity and Magnetism Basics] Try this practice item: an ideal transformer primary 1200 turns, secondary 400 turns, primary voltage 220 V. What is secondary voltage?
   A. 58.67 V
   B. 73.33 V
   C. 66.00 V
   D. 88.00 V
   **Answer: B** — Vs/Vp = Ns/Np = 1/3, so Vs = 220/3 = 73.3333 V.

668. [Rotational Motion] Try this practice item: what net torque gives a rotor of moment of inertia 5 kg m^2 angular acceleration 4 rad/s^2?
   A. 20 N m
   B. 10 N m
   C. 30 N m
   D. 5.0 N m
   **Answer: A** — tau = I alpha = 5x4 = 20 N m.

669. [Dynamics and Newton's Laws] In an exam-style question, a rider moves in a circle of radius 5 m at 18 m/s. What is centripetal acceleration?
   A. 64.80 m/s^2
   B. 51.84 m/s^2
   C. 25.92 m/s^2
   D. 38.88 m/s^2
   **Answer: A** — a = v^2/r = 18^2/5 = 64.8 m/s^2 toward centre.

670. [Units and Measurement] In an exam-style question, how many significant figures are in the measurement 5.006 m?
   A. 3 significant figures
   B. 4 significant figures
   C. 5 significant figures
   D. 6 significant figures
   **Answer: B** — Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

671. [Momentum] What is momentum of a 4 kg trolley moving at 5 m/s?
   A. 12 kg m/s
   B. 16 kg m/s
   C. 8.0 kg m/s
   D. 20 kg m/s
   **Answer: D** — p = mv = 4x5 = 20 kg m/s.

672. [Gravitation] Tides on Earth are mainly caused by:
   A. wind blowing across ocean surfaces
   B. difference in Moon's gravitational pull across Earth
   C. Earth's rotation pushing oceans outward
   D. Sun heating ocean water unevenly
   **Answer: B** — The Moon pulls near side more than far side, stretching oceans.

673. [Fluids] Work this out: a hydraulic press small piston force is 75 N and large piston area is 5 times small area. What force does large piston exert?
   A. 187.5 N
   B. 562.5 N
   C. 375.0 N
   D. 750.0 N
   **Answer: C** — Same pressure: F2 = F1 x area ratio = 75x5 = 375 N.

674. [Fluids] Work this out: water flows at 6 m/s in a pipe, then pipe area becomes 1/2 of original. What is new speed?
   A. 15.0 m/s
   B. 12.0 m/s
   C. 18.0 m/s
   D. 13.2 m/s
   **Answer: B** — Continuity Av constant: area divided by 2, speed multiplied by 2: 12 m/s.

675. [Fluids] In an exam-style question, water flows at 8 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A. 0.16 m^3/s
   B. 0.20 m^3/s
   C. 0.08 m^3/s
   D. 0.12 m^3/s
   **Answer: A** — Q = Av = 0.02x8 = 0.16 m^3/s.

676. [Rotational Motion] Work this out: a point on a wheel rim radius 2 m moves at 12 m/s. What is angular velocity?
   A. 4.5 rad/s
   B. 7.5 rad/s
   C. 9.0 rad/s
   D. 6.0 rad/s
   **Answer: D** — omega = v/r = 12/2 = 6 rad/s.

677. [Electricity and Magnetism Basics] In an exam-style question, an appliance on 12 V supply draws 8 A. What electrical power does it use?
   A. 48.0 W
   B. 144.0 W
   C. 24.0 W
   D. 96.0 W
   **Answer: D** — P = VI = 12x8 = 96 W.

678. [Momentum] In an exam-style question, a force of 20 N acts on a ball for 0.5 s. What impulse is given?
   A. 13 N s
   B. 9.0 N s
   C. 10 N s
   D. 11 N s
   **Answer: C** — Impulse = Ft = 20x0.5 = 10 N s.

679. [Waves and Sound] In an exam-style question, two tuning forks frequencies 460 Hz and 465 Hz sound together. What is beat frequency?
   A. 5.0 Hz
   B. 4.0 Hz
   C. 4.5 Hz
   D. 6.0 Hz
   **Answer: A** — Beat frequency = |465-460| = 5 Hz.

680. [Rotational Motion] In an exam-style question, a force of 25 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A. 18.75 N m
   B. 25.00 N m
   C. 12.50 N m
   D. 6.250 N m
   **Answer: C** — Torque = Fr = 25x0.5 = 12.5 N m.

681. [Kinematics] In an exam-style question, a vehicle accelerates at 2 m/s^2 from 4 m/s over 21 m. What is its final speed?
   A. 15.00 m/s
   B. 10.00 m/s
   C. 7.50 m/s
   D. 12.50 m/s
   **Answer: B** — v^2 = u^2+2as = 4^2+2x2x21 = 100, so v = 10 m/s.

682. [Dynamics and Newton's Laws] Work this out: a 7 kg sledge is on a 30 degree slope, g = 10 m/s^2. What is weight component down slope, using sin30 = 0.5?
   A. 28.0 N
   B. 35.0 N
   C. 31.5 N
   D. 42.0 N
   **Answer: B** — Component = mg sin(theta) = 7x10x0.5 = 35 N.

683. [Dynamics and Newton's Laws] Work this out: a 3 kg block rests on a 60 degree incline, g = 10 m/s^2. What is normal force, using cos60 = 0.5?
   A. 18.75 N
   B. 22.50 N
   C. 15.00 N
   D. 11.25 N
   **Answer: C** — N = mg cos(theta) = 3x10x0.5 = 15 N.

684. [Thermodynamics Basics] Work this out: how much heat raises 2 kg of liquid specific heat 4000 J/kg K by 10 K?
   A. 9.6e+04 J
   B. 6.4e+04 J
   C. 8.0e+04 J
   D. 7.2e+04 J
   **Answer: C** — Q = mc delta T = 2x4000x10 = 80000 J.

685. [Thermodynamics Basics] Work this out: a steel rod length 10 m, expansion coefficient 12x10^-6 /K, warms by 50 K. How much does it expand in millimetres?
   A. 6.6 mm
   B. 7.5 mm
   C. 9.0 mm
   D. 6.0 mm
   **Answer: D** — delta L = alpha L delta T = 12x10^-6x10x50 m = 6 mm.

686. [Thermodynamics Basics] Gas law calculations must use temperature in:
   A. degrees Fahrenheit, the imperial scale
   B. any scale, results are identical
   C. kelvin, the absolute temperature scale
   D. degrees Celsius, the everyday scale
   **Answer: C** — Ratios need absolute temperature in kelvin.

687. [Electricity and Magnetism Basics] Work this out: an appliance on 12 V supply draws 7 A. What electrical power does it use?
   A. 126.0 W
   B. 21.0 W
   C. 84.0 W
   D. 42.0 W
   **Answer: C** — P = VI = 12x7 = 84 W.

688. [Electricity and Magnetism Basics] Work this out: a wire length 0.4 m carrying 8 A is perpendicular to magnetic field 0.5 T. What force acts on wire?
   A. 1.2 N
   B. 2.0 N
   C. 2.4 N
   D. 1.6 N
   **Answer: D** — F = BIL = 0.5x8x0.4 = 1.6 N.

689. [Units and Measurement] Two perpendicular forces of 21 N and 28 N act on a vehicle. What is the size of their resultant force?
   A. 35.00 N
   B. 17.50 N
   C. 52.50 N
   D. 8.75 N
   **Answer: A** — Resultant = sqrt(21^2+28^2) = 35 N by Pythagoras.

690. [Kinematics] Work this out: a vehicle accelerates at 2 m/s^2 from 7 m/s over 30 m. What is its final speed?
   A. 13.000 m/s
   B. 19.500 m/s
   C. 9.750 m/s
   D. 16.250 m/s
   **Answer: A** — v^2 = u^2+2as = 7^2+2x2x30 = 169, so v = 13 m/s.

691. [Momentum] Work this out: a 2 kg projectile leaves a stationary 20 kg launcher at 40 m/s. What is launcher recoil speed?
   A. 4.4 m/s
   B. 4.0 m/s
   C. 5.0 m/s
   D. 6.0 m/s
   **Answer: B** — Zero total momentum: recoil = 2x40/20 = 4 m/s opposite direction.

692. [Work, Energy and Power] In an exam-style question, a 7 kg load is lifted 3 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A. 210.0 J
   B. 262.5 J
   C. 315.0 J
   D. 231.0 J
   **Answer: A** — GPE = mgh = 7x10x3 = 210 J.

693. [Work, Energy and Power] A force of 80 N pulls a box 9 m at 60 degrees to displacement. How much work is done?
   A. 360.0 J
   B. 540.0 J
   C. 90.0 J
   D. 180.0 J
   **Answer: A** — W = Fs cos60 = 80x9x0.5 = 360 J.

694. [Thermodynamics Basics] In an exam-style question, a Carnot engine works between 700 K and 300 K. What is maximum efficiency?
   A. 57.14 %
   B. 42.14 %
   C. 62.14 %
   D. 72.14 %
   **Answer: A** — Efficiency = (1-Tc/Th)x100 = (1-300/700)x100 = 57.1429%.

695. [Fluids] Work this out: water flows at 7 m/s through pipe cross-section 0.02 m^2. What is volume flow rate?
   A. 0.105 m^3/s
   B. 0.140 m^3/s
   C. 0.175 m^3/s
   D. 0.070 m^3/s
   **Answer: B** — Q = Av = 0.02x7 = 0.14 m^3/s.

696. [Thermodynamics Basics] Work this out: a Carnot engine works between 400 K and 300 K. What is maximum efficiency?
   A. 40 %
   B. 25 %
   C. 10 %
   D. 30 %
   **Answer: B** — Efficiency = (1-Tc/Th)x100 = (1-300/400)x100 = 25%.

697. [Work, Energy and Power] A machine can never have efficiency above 100% because:
   A. some input energy is always wasted
   B. output energy is measured in watts
   C. input energy is measured in joules
   D. machines cannot do useful work
   **Answer: A** — Energy is conserved and some is wasted, usually as heat.

698. [Rotational Motion] Work this out: a wheel angular velocity rises from 5 rad/s to 17 rad/s in 3 s. What is angular acceleration?
   A. 4.4 rad/s^2
   B. 4.0 rad/s^2
   C. 5.2 rad/s^2
   D. 3.6 rad/s^2
   **Answer: B** — alpha = (17-5)/3 = 4 rad/s^2.

699. [Waves and Sound] Diffraction is most noticeable when gap width is:
   A. equal to frequency of wave
   B. about equal to wavelength of wave
   C. much larger than wavelength always
   D. much smaller than amplitude always
   **Answer: B** — Strong diffraction when aperture is near wavelength.

700. [Electricity and Magnetism Basics] In an exam-style question, an ideal transformer primary 200 turns, secondary 100 turns, primary voltage 220 V. What is secondary voltage?
   A. 88.0 V
   B. 99.0 V
   C. 110.0 V
   D. 132.0 V
   **Answer: C** — Vs/Vp = Ns/Np = 1/2, so Vs = 220/2 = 110 V.

701. [Optics Basics] A magnifying glass is a convex lens used with object:
   A. inside focal length of the lens
   B. exactly at centre of lens
   C. behind the lens from observer
   D. far beyond focal length of lens
   **Answer: A** — Object inside f gives virtual magnified upright image.

702. [Optics Basics] Work this out: light wavelength in vacuum is 400 nm in measurement 1; c = 3.0x10^8 m/s. What is frequency?
   A. 9.37e+14 Hz
   B. 3.75e+14 Hz
   C. 7.50e+14 Hz
   D. 5.62e+14 Hz
   **Answer: C** — f = c/lambda = 3.0x10^8/(400x10^-9) = 7.5e+14 Hz.

703. [Fluids] A barometer measures:
   A. density of a liquid sample
   B. speed of wind over land
   C. atmospheric pressure of the air
   D. humidity of air in room
   **Answer: C** — Barometers measure air pressure.

704. [Units and Measurement] Work this out: a metal sample has mass 5 kg and volume 0.5 m^3. What is its density?
   A. 9.0 kg/m^3
   B. 12.0 kg/m^3
   C. 10.0 kg/m^3
   D. 8.0 kg/m^3
   **Answer: C** — Density = m/V = 5/0.5 = 10 kg/m^3.

705. [Work, Energy and Power] Work this out: a 4 kg load is lifted 5 m, g = 10 m/s^2. How much gravitational potential energy does it gain?
   A. 200 J
   B. 300 J
   C. 220 J
   D. 250 J
   **Answer: A** — GPE = mgh = 4x10x5 = 200 J.

706. [Rotational Motion] Work this out: a force of 35 N acts perpendicular to a lever arm of 0.5 m. What torque is produced?
   A. 8.750 N m
   B. 26.25 N m
   C. 17.50 N m
   D. 35.00 N m
   **Answer: C** — Torque = Fr = 35x0.5 = 17.5 N m.

707. [Work, Energy and Power] Work this out: a 7 kg object falls 45 m from rest, g = 10 m/s^2, no air resistance. What speed does it reach?
   A. 27 m/s
   B. 36 m/s
   C. 24 m/s
   D. 30 m/s
   **Answer: D** — mgh = (1/2)mv^2 gives v = sqrt(2gh) = sqrt(20x45) = 30 m/s.

708. [Rotational Motion] In an exam-style question, what net torque gives a rotor of moment of inertia 3 kg m^2 angular acceleration 2 rad/s^2?
   A. 9.0 N m
   B. 1.5 N m
   C. 6.0 N m
   D. 3.0 N m
   **Answer: C** — tau = I alpha = 3x2 = 6 N m.

709. [Rotational Motion] Work this out: a shaft rotates at 3 revolutions per second. What is angular velocity, using pi = 3.14?
   A. 15.07 rad/s
   B. 16.96 rad/s
   C. 22.61 rad/s
   D. 18.84 rad/s
   **Answer: D** — omega = 2 pi f = 2x3.14x3 = 18.84 rad/s.

710. [Momentum] A heavy truck and light car have the same momentum. The car must have:
   A. greater speed than the truck
   B. same speed as the truck
   C. greater mass than the truck
   D. smaller speed than the truck
   **Answer: A** — p = mv, so smaller mass needs larger speed for same p.

711. [Waves and Sound] In an exam-style question, a wave frequency is 60 Hz and wavelength 0.5 m. What is wave speed?
   A. 37.5 m/s
   B. 15.0 m/s
   C. 30.0 m/s
   D. 22.5 m/s
   **Answer: C** — v = f lambda = 60x0.5 = 30 m/s.

712. [Dynamics and Newton's Laws] Work this out: a rider moves in a circle of radius 5 m at 14 m/s. What is centripetal acceleration?
   A. 39.20 m/s^2
   B. 15.68 m/s^2
   C. 23.52 m/s^2
   D. 31.36 m/s^2
   **Answer: A** — a = v^2/r = 14^2/5 = 39.2 m/s^2 toward centre.

713. [Dynamics and Newton's Laws] Work this out: what is the weight of a 3 kg machine on Earth, taking g = 10 m/s^2?
   A. 37.5 N
   B. 30.0 N
   C. 45.0 N
   D. 33.0 N
   **Answer: B** — Weight = mg = 3x10 = 30 N.

714. [Work, Energy and Power] Work done against friction on a sliding object mainly becomes:
   A. thermal energy of object and surface
   B. chemical energy in the object
   C. gravitational potential energy stored
   D. elastic potential energy stored
   **Answer: A** — Friction converts mechanical energy to heat.

715. [Gravitation] Work this out: a satellite orbit radius becomes 9 times larger around same planet; original period was 7 hours. What is new period?
   A. 151.2 hours
   B. 189.0 hours
   C. 170.1 hours
   D. 226.8 hours
   **Answer: B** — T proportional to r^(3/2): factor 9^1.5 = 27, period = 7x27 = 189 hours.

716. [Gravitation] In an exam-style question, circular orbit speed at a planet surface is 5000 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A. 1.06e+04 m/s
   B. 7070.000 m/s
   C. 1.41e+04 m/s
   D. 8484.000 m/s
   **Answer: B** — v_escape = sqrt(2) v_orbit = 1.414x5000 = 7070 m/s.

717. [Waves and Sound] Work this out: a wave frequency is 70 Hz and wavelength 0.5 m. What is wave speed?
   A. 43.75 m/s
   B. 17.50 m/s
   C. 35.00 m/s
   D. 26.25 m/s
   **Answer: C** — v = f lambda = 70x0.5 = 35 m/s.

718. [Electricity and Magnetism Basics] Work this out: distance between two point charges in setup 4 is divided by 3, charges unchanged. Electrostatic force becomes:
   A. 9 times original force
   B. 3 times original force
   C. 1/3 of original force
   D. 1/9 of original force
   **Answer: A** — Coulomb inverse square law: factor 3^2 = 9.

719. [Kinematics] In an exam-style question, sample 1: a ball is dropped from rest for 2 s, g = 10 m/s^2. How far does it fall?
   A. 30 m
   B. 40 m
   C. 24 m
   D. 20 m
   **Answer: D** — Distance = (1/2)gt^2 = 0.5x10x2^2 = 20 m.

720. [Kinematics] Work this out: a projectile is launched at 22 m/s at 45 degrees on level ground, g = 10 m/s^2. What is its range?
   A. 62.92 m
   B. 43.56 m
   C. 48.40 m
   D. 53.24 m
   **Answer: C** — Range = u^2 sin90/g = 22^2/10 = 48.4 m.

721. [Kinematics] A cart speeds up from 2 m/s to 10 m/s in 4 s. What is its acceleration?
   A. 2.2 m/s^2
   B. 2.5 m/s^2
   C. 2.0 m/s^2
   D. 3.0 m/s^2
   **Answer: C** — a = (v-u)/t = (10-2)/4 = 2 m/s^2.

722. [Work, Energy and Power] Work this out: a motor does 1200 J of work in 5 s. What is its power?
   A. 240 W
   B. 180 W
   C. 300 W
   D. 120 W
   **Answer: A** — P = W/t = 1200/5 = 240 W.

723. [Fluids] Work this out: an object displaces 0.05 m^3 of water density 1000 kg/m^3, g = 10 m/s^2. What is upthrust?
   A. 900 N
   B. 500 N
   C. 300 N
   D. 700 N
   **Answer: B** — Upthrust = rho V g = 1000x0.05x10 = 500 N.

724. [Dynamics and Newton's Laws] What net force accelerates a 2 kg cart at 3 m/s^2?
   A. 3.60 N
   B. 8.40 N
   C. 6.00 N
   D. 10.80 N
   **Answer: C** — F = ma = 2x3 = 6 N.

725. [Work, Energy and Power] Work this out: what is kinetic energy of a 3 kg ball moving at 6 m/s?
   A. 75.6 J
   B. 54.0 J
   C. 97.2 J
   D. 32.4 J
   **Answer: B** — KE = (1/2)mv^2 = 0.5x3x6^2 = 54 J.

726. [Electricity and Magnetism Basics] Work this out: an ideal transformer primary 1800 turns, secondary 300 turns, primary voltage 220 V. What is secondary voltage?
   A. 44.00 V
   B. 29.33 V
   C. 33.00 V
   D. 36.67 V
   **Answer: D** — Vs/Vp = Ns/Np = 1/6, so Vs = 220/6 = 36.6667 V.

727. [Rotational Motion] Work this out: a solid disc mass 14 kg radius 1 m rotates about centre. What is its moment of inertia?
   A. 2.8 kg m^2
   B. 7.0 kg m^2
   C. 4.2 kg m^2
   D. 5.6 kg m^2
   **Answer: B** — I = (1/2)MR^2 = 0.5x14x1^2 = 7 kg m^2.

728. [Optics Basics] Work this out: a convex lens focal length 15 cm has object 30 cm from lens. Using 1/f = 1/v+1/u, what is image distance?
   A. 18 cm
   B. 24 cm
   C. 30 cm
   D. 12 cm
   **Answer: C** — 1/v = 1/15-1/30, so v = 30 cm.

729. [Optics Basics] For a optical fibre trial 1, refractive index to air is 2.0. Using sin(c)=1/n, what is critical angle?
   A. 45 degrees
   B. 60 degrees
   C. 15 degrees
   D. 30 degrees
   **Answer: D** — sin(c) = 1/2.0, giving c = 30 degrees.

730. [Momentum] Work this out: a force of 60 N acts on a ball for 0.5 s. What impulse is given?
   A. 27 N s
   B. 33 N s
   C. 39 N s
   D. 30 N s
   **Answer: D** — Impulse = Ft = 60x0.5 = 30 N s.

731. [Kinematics] A trolley starts at 4 m/s, accelerates at 2 m/s^2 for 5 s. How far does it travel?
   A. 67.5 m
   B. 45.0 m
   C. 90.0 m
   D. 22.5 m
   **Answer: B** — s = ut+(1/2)at^2 = 4x5+0.5x2x5^2 = 45 m.

732. [Kinematics] Work this out: sample 3: a ball is dropped from rest for 4 s, g = 10 m/s^2. How far does it fall?
   A. 160.0 m
   B. 96.0 m
   C. 120.0 m
   D. 80.0 m
   **Answer: D** — Distance = (1/2)gt^2 = 0.5x10x4^2 = 80 m.

733. [Fluids] Work this out: a force of 400 N acts on area 0.5 m^2. What pressure is produced?
   A. 720.0 Pa
   B. 880.0 Pa
   C. 1040.0 Pa
   D. 800.0 Pa
   **Answer: D** — P = F/A = 400/0.5 = 800 Pa.

734. [Work, Energy and Power] A force of 30 N pulls a crate 4 m at 60 degrees to displacement. How much work is done?
   A. 30 J
   B. 90 J
   C. 60 J
   D. 15 J
   **Answer: C** — W = Fs cos60 = 30x4x0.5 = 60 J.

735. [Thermodynamics Basics] Convection occurs mainly in:
   A. liquids and gases that can flow
   B. metals with free electrons only
   C. solids that cannot flow at all
   D. vacuum with no particles present
   **Answer: A** — Convection needs fluid movement carrying energy.

736. [Units and Measurement] Work this out: a delivery vehicle travels at 54 km/h on a straight road. What is this speed in m/s?
   A. 7.50 m/s
   B. 22.50 m/s
   C. 15.00 m/s
   D. 30.00 m/s
   **Answer: C** — Divide by 3.6: 54/3.6 = 15 m/s.

737. [Units and Measurement] Which set contains only SI base units?
   A. kilometre, kilogram, minute, ampere
   B. metre, kilogram, second, ampere
   C. metre, kilogram, second, newton
   D. metre, gram, second, volt
   **Answer: B** — Metre, kilogram, second and ampere are SI base units; volt and newton are derived.

738. [Units and Measurement] Work this out: how many significant figures are in the measurement 250. m?
   A. 5 significant figures
   B. 2 significant figures
   C. 3 significant figures
   D. 4 significant figures
   **Answer: C** — Count non-zero digits, zeros between them, and trailing zeros after a decimal point.

739. [Units and Measurement] The unit newton is the same as:
   A. kilogram metre per second
   B. joule per second squared
   C. pascal per square metre
   D. kilogram metre per second squared
   **Answer: D** — From F = ma, 1 N = 1 kg m/s^2.

740. [Gravitation] Work this out: circular orbit speed at a planet surface is 3000 m/s. What is escape speed there, using sqrt(2) = 1.414?
   A. 6363 m/s
   B. 4242 m/s
   C. 8484 m/s
   D. 5090 m/s
   **Answer: B** — v_escape = sqrt(2) v_orbit = 1.414x3000 = 4242 m/s.

741. [Gravitation] Work this out: planet sample 5 has 1 times Earth mass and 2 times Earth radius. Taking Earth g = 10 m/s^2, what is surface g there?
   A. 2.50 m/s^2
   B. 5.00 m/s^2
   C. 1.25 m/s^2
   D. 3.75 m/s^2
   **Answer: A** — g scales as M/R^2: 10x1/2^2 = 2.5 m/s^2.

742. [Momentum] Work this out: a 6 kg trolley at 10 m/s sticks to a 2 kg trolley moving at -2 m/s. What is common velocity?
   A. 7.00 m/s
   B. 4.20 m/s
   C. 9.80 m/s
   D. 12.60 m/s
   **Answer: A** — Momentum conserved: v = (6x10+2x-2)/8 = 7 m/s.

743. [Dynamics and Newton's Laws] Work this out: a 7 kg box slides on a floor with kinetic friction coefficient 0.4, g = 10 m/s^2. What is friction force?
   A. 42 N
   B. 56 N
   C. 14 N
   D. 28 N
   **Answer: D** — Friction = mu mg = 0.4x7x10 = 28 N.

744. [Work, Energy and Power] A force acts perpendicular to an object's displacement. Work done by that force is:
   A. negative and equal to kinetic energy
   B. maximum, because angle is largest
   C. equal to force times displacement
   D. zero, because cos(90 degrees) is zero
   **Answer: D** — W = Fs cos(theta) and cos90 = 0.

745. [Waves and Sound] Work this out: two tuning forks frequencies 450 Hz and 454 Hz sound together. What is beat frequency?
   A. 4.0 Hz
   B. 3.2 Hz
   C. 3.6 Hz
   D. 4.8 Hz
   **Answer: A** — Beat frequency = |454-450| = 4 Hz.

746. [Rotational Motion] Hard item: a solid cylinder mass 6 kg radius 0.25 m rolls without slipping down a 30 degree incline, g = 10 m/s^2. What is centre acceleration?
   A. 4.167 m/s^2
   B. 5.000 m/s^2
   C. 3.667 m/s^2
   D. 3.333 m/s^2
   **Answer: D** — For this shape a = 0.667 g sin30 = 0.667x10x0.5 = 3.33333 m/s^2.

747. [Rotational Motion] Work this out: what net torque gives a rotor of moment of inertia 8 kg m^2 angular acceleration 3 rad/s^2?
   A. 36 N m
   B. 6.0 N m
   C. 24 N m
   D. 12 N m
   **Answer: C** — tau = I alpha = 8x3 = 24 N m.

748. [Dynamics and Newton's Laws] Work this out: a 1 kg mass moves in a circle radius 4 m at 14 m/s. What net centripetal force is needed?
   A. 44.1 N
   B. 53.9 N
   C. 63.7 N
   D. 49.0 N
   **Answer: D** — F = mv^2/r = 1x14^2/4 = 49 N.

749. [Kinematics] Work this out: a stone is dropped from rest, g = 10 m/s^2. What is its speed after 5 s, ignoring air resistance?
   A. 45 m/s
   B. 50 m/s
   C. 60 m/s
   D. 40 m/s
   **Answer: B** — v = gt = 10x5 = 50 m/s.

750. [Optics Basics] Frequency of light when entering glass:
   A. stays same while speed increases
   B. decreases while wavelength stays same
   C. stays same while wavelength decreases
   D. increases while speed stays same
   **Answer: C** — Frequency set by source; speed and wavelength fall in glass.

## Sources

Topic coverage, format and difficulty were aligned from the sources below, summarised in the author's own words. All notes, flashcards and questions in this file are original; no large verbatim copying was used. Unofficial guides can conflict with current university announcements, so check AASTU/ASTU announcements for the cycle you are applying to.

1. AASTU, 2019 E.C. entrance examination announcement (official PDF): subjects from Grades 9-12 including Physics, Mathematics, Chemistry, Biology and English, for applied science and engineering admission. https://www.aastu.edu.et/wp-content/uploads/2026/08/2019-Announcement-for-Website_01.pdf
2. Temari.et, ASTU and AASTU entrance test registration summary: test drawn from Grade 9 to 12 syllabus in Biology, Chemistry, Physics, Mathematics and English. https://temari.et/news/astu-aastu-entrance-exam-2019-ec
3. Abrari, Ethiopian Grade 12 Physics textbook unit overview (new curriculum): two-dimensional motion including projectile, rotational and planetary motion and gravitation; fluid mechanics; electromagnetism; electronics basics. https://abrari.app/textbooks/grade-12-physics
4. Ethiopian Grade 11 Physics Teacher Guide contents: measurement, vectors, kinematics, dynamics, work energy and power, rotational motion, equilibrium, bulk matter, fluids and thermal expansion. https://www.scribd.com/document/517223290/Phy-TG-11
5. Kehulum, Grade 12 Physics Teacher's Guide unit list (old curriculum): thermodynamics, oscillations and waves, wave optics, electrostatics, steady current, magnetism, electromagnetic induction and atomic physics. https://kehulum.com/teachers-guide/old/grade-12/physics
6. Addis Entrance Hub, ASTU guide (unofficial; describes an older verbal/quantitative UAT format, used only as a caution that formats change). https://addisentrancehub.com/blog-post.php?slug=adama-science-and-technology-university
7. ASTU and AASTU guide PDF (unofficial): entrance science section described with physics covering mechanics, electricity, optics and modern physics basics. http://www.ethiopiafederalmejlis.org/downloads/ASTU-and-AASTU.pdf
8. UAT Prep Pro (unofficial practice provider): AASTU/ASTU focus across English, Biology, Physics, Mathematics and Chemistry, with advanced timed problems. https://uatprep-pro.vercel.app/
9. UAT Prep Pro physics challenge post (unofficial sample style): hard rotational dynamics and torque item on rolling without slipping, used only to calibrate difficulty, not copied. https://www.facebook.com/reel/2249305255909353/
