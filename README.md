# Assignment 2: Vehicle Management System

## A. Project overview

This Java console application demonstrates object-oriented programming using an
abstract `Vehicle` superclass and concrete `Car`, `Motorcycle`, and `Truck`
subclasses. `Main` assigns drivers and processes an array of mixed vehicle
types through a single `Vehicle` reference type.

Inheritance shares the brand and year; abstraction defines common engine
operations; and method overriding gives each subclass distinct engine behavior.
Composition and aggregation are demonstrated through a driver reference: each
vehicle holds its own reference, while the same `Driver` instance can be shared
by multiple vehicles. The demo assigns Alex to the car and truck, and Sam to the
motorcycle. This is association by reference, not exclusive Java ownership.

## B. Class hierarchy

```text
Vehicle (abstract)
  |- Car
  |- Motorcycle
  `- Truck

Vehicle -- has 0..1 Driver --> Driver
```

![UML class diagram for Vehicle, its subclasses, and Driver](docs/uml-diagram.png)

| Class | Responsibility |
| --- | --- |
| `Vehicle` | Stores brand/year, defines abstract `startEngine()` and `stopEngine()`, and implements `displayInfo()` and the driver relationship. |
| `Car` | Adds `doors` and `fuelType` and overrides the engine and display methods. |
| `Motorcycle` | Adds `hasSidecar` and overrides the engine and display methods. |
| `Truck` | Adds `capacity` (tons) and `numAxles` and overrides the engine and display methods. |
| `Driver` | Stores name/license and implements `displayDriverInfo()`. |
| `Main` | Creates and assigns objects, then processes all vehicles in a `Vehicle[]` loop. |

`Vehicle` is the direct superclass of all three subclasses; there are no
indirect subclasses. Every subclass constructor calls `super(brand, year)` to
initialize inherited state. Engine overrides provide distinct messages, while
display overrides call `super.displayInfo()` before adding subclass details.
`Main` uses `Vehicle` references, so Java selects the override at runtime
(dynamic dispatch).

Access modifiers and null handling:

- `Vehicle.brand` and `year` are `protected`: subclasses can access them
  directly, as can other classes in the same package. The sample uses the
  default (unnamed) package; default access is not an explicit keyword.
- `Vehicle.driver` and subclass-specific fields are `private`. `Driver` fields
  are also private; public getters expose them without allowing overwrites.
- Public methods are available to `Main`. The optional driver constructors
  assign an existing driver; vehicles can also start unassigned. Use
  `assignDriver(driver)` or `setDriver(driver)` to assign, and `removeDriver()`
  to clear. Null assignment throws `IllegalArgumentException`; displaying an
  unassigned driver prints `Driver: not assigned.` rather than throwing.
- Blank vehicle brands, driver names/licenses, and car fuel are rejected. Car
  doors, truck axles, and truck capacity must be positive; capacity must also
  be finite. Invalid values throw `IllegalArgumentException`.

## C. Compile and run

Install a JDK (Java 8 or newer). From the repository root:

**Windows / PowerShell:**

```powershell
javac -d out src\*.java
java -cp out Main
```

**macOS / Linux:**

```sh
javac -d out src/*.java
java -cp out Main
```

The compiler creates `out` if needed. Alternatively, change into `src` and run
`javac *.java` followed by `java Main`. Git ignores generated `.class` files.

**VS Code:** Open the repository root, install Microsoft's **Extension Pack
for Java**, then select **Run and Debug > Main**. The checked-in configuration
recognizes `src` and `tests` as source folders. If PowerShell blocks
`debugjava.ps1`, select **Terminal > Run Task > Launch Main** or run
`java -cp out Main` directly instead; neither needs that script. If a newer
JDK compiled the files but your PATH uses Java 8,
recompile with `javac --release 8 -d out src\*.java` (PowerShell) or
`javac --release 8 -d out src/*.java` (macOS / Linux).

Run the dependency-free tests from the repository root:

```powershell
javac -d out src\*.java tests\*.java
java -cp out VehicleSystemTest
```

Use `/` instead of `\` on macOS / Linux. Expected output:
`PASS: 6 tests (VehicleSystemTest)`. The tests exercise each subclass and its
overrides, constructor chaining through `super`, driver identity and sharing,
reassignment/removal, null/invalid inputs, and `Main`'s array and loop.

## D. Screenshots

![Terminal-style screenshot of actual Java program output](docs/screenshots/program-output.png)

This captures distinct engine messages, subclass details, and Alex's shared
assignment on the car and truck.

![Terminal-style screenshot of actual Java test output](docs/screenshots/test-output.png)

Both screenshots are terminal-style PNGs rendered from captured output.

## E. Reflection

Inheritance simplified the design by keeping brand/year and the engine
contract in `Vehicle`, leaving subclasses to focus on fuel, sidecars, and
axles. Overriding provided distinct behavior without type checks in `Main`.
Calling `super.displayInfo()` preserved common output while each subclass added
its own details.

The main access-modifier challenge was distinguishing `protected` from
default access: in an unnamed package they look similar, but only `protected`
also grants access to subclasses in another package. Keeping other fields
private clarified the boundaries. Another important distinction was that
holding a driver reference does not mean exclusive ownership: removing it from
one vehicle must leave it available on another. The tests cover this behavior.

## Git workflow

`main` is the working release. The feature branches are `feature/vehicle`,
`feature/driver`, `feature/main`, and `feature/docs`. The UML diagram is
`docs/uml-diagram.png`.
