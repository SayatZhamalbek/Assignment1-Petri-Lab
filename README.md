# Assignment1-Petri-Lab# 
Petri Lab: Grow Your First Colony

## 1. About the Program

Petri Lab is an object-oriented Java simulation of a bacterial colony living inside a Petri dish. Individual microbes consume food, burn energy according to their size-dependent metabolism, divide into new generations when well-fed, and die if their energy drops to zero. The Petri dish manages the microbes in a fixed-size array, advancing time tick by tick while enforcing strict data validation and encapsulation rules.

## 2. How to Compile and Run

### Using IntelliJ IDEA

1. Open the `assignment1-petri-lab` folder in **IntelliJ IDEA** (configured with **JDK 17** or newer).
2. Ensure the `src` folder is marked as **Sources Root** (blue folder icon) and that classes do not contain a `package` declaration.
3. Open `src/Main.java` and click the green **Run** (`▶`) button next to `public static void main` to run the colony simulation.
4. Open `src/PetriTests.java` and click the green **Run** (`▶`) button to execute the unit tests.

### Using the Terminal (or IntelliJ Built-in Terminal)

From the root directory of the repository (`assignment1-petri-lab/`), run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

### Main Simulation Output
![Main Simulation Output](documents/screenshots/main_output.jpg)

### Unit Tests Output (`PetriTests`)
![Unit Tests Output](documents/screenshots/tests_output.jpg)

## 4. Reflection & Design Questions

* **Why are there no setters for `species`, `energy`, and `generation`?**

  These fields represent strict biological invariants and protected internal state rather than arbitrary external settings. A microbe cannot change its species after creation, its generation must only increment sequentially during cell division (`divide()`), and its energy must only change through controlled biological methods (`eat()`, `live()`, and `divide()`) so external code cannot bypass energy caps or death conditions.

* **Why does `tick()` save `before = count` before running the loops, even though a daughter (energy ≤ 50) could not divide in its first tick anyway?**

  `tick()` executes two sequential phases: `live()` followed by `divide()`. Saving `before` guarantees that newly created daughters (which are appended starting at index `before`) are excluded from both loops during the tick in which they are born. Even though a newborn daughter's energy is at most 50 (below the 80 division threshold), saving `before` cleanly enforces the simulation rule that new microbes do not act until the next tick and prevents `divide()` from iterating over newly added elements.

* **One bug encountered and how it was fixed:**

  In `eat(int food)`, adding `energy + food` directly caused an integer overflow when a huge value such as `Integer.MAX_VALUE` was passed, turning `energy` into a negative number. I fixed this by comparing `food >= 100 - energy` before adding, which safely caps `energy` at `100` without overflowing.

## 5. AI Use

I used Gemini to help write and structure the unit test checks in `PetriTests.java` (covering normal, boundary, and invalid cases) as well as to verify edge-case requirements from the specification. All core classes (`Microbe.java`, `PetriDish.java`, `Main.java`) were written, compiled, and verified manually in IntelliJ IDEA with AI code completion disabled.
