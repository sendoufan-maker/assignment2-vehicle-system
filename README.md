# Assignment 2: Vehicle Management System

## A. Project overview

This Java console application demonstrates object-oriented programming with an
abstract `Vehicle` superclass and concrete `Car`, `Motorcycle`, and `Truck`
subclasses. The program assigns drivers to vehicles and processes an array of
different vehicle types through one `Vehicle` reference type.

Inheritance lets the subclasses share brand and year; abstraction defines a
common engine interface without providing a generic engine implementation.
Composition and aggregation are demonstrated through the driver reference:
each vehicle holds a driver reference and exposes assignment/removal methods,
while a single `Driver` instance can be shared by several vehicles. This is
association by reference, not exclusive Java ownership. Removing a driver from
one vehicle does not remove it from other vehicles. The demo assigns Alex to
both the car and truck, and Sam to the motorcycle.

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
| `Vehicle` | Stores brand and year; defines abstract `startEngine()` and `stopEngine()`; implements `displayInfo()` and the driver relationship. |
| `Car` | Adds `doors` and `fuelType`; overrides engine behavior and displays the extra fields. |
| `Motorcycle` | Adds `hasSidecar`; overrides engine behavior and reports whether a sidecar is attached. |
| `Truck` | Adds `capacity` (tons) and `numAxles`; overrides engine behavior and displays capacity and axles. |
| `Driver` | Stores a name and license number and implements `displayDriverInfo()`. |
| `Main` | Creates vehicles and drivers, assigns drivers, then processes all vehicles in a `Vehicle[]` loop. |

Each subclass constructor calls `super(brand, year)` to initialize the
inherited state before setting its own fields. The base class is a **direct**
superclass of all three subclasses; there are no indirect subclasses in this
project. The subclasses override `startEngine()` and `stopEngine()` with
vehicle-specific messages. Their `displayInfo()` overrides call
`super.displayInfo()` before printing type-specific fields. `Main` calls the
methods through `Vehicle` references, so Java selects the correct override at
runtime (dynamic dispatch).

Access modifiers and null handling:

- `Vehicle.brand` and `Vehicle.year` are `protected`: subclasses can access
  them directly, and they are also accessible to classes in the same package.
  The sample uses the default (unnamed) package so the six source files can
  compile without a package setup; default access is not an explicit keyword.
- The subclass-specific fields and `Vehicle.driver` are `private`. `Driver`
  fields are also private; public getters expose read access without allowing
  outside code to overwrite them.
- The classes and operations used by `Main` are `public`. The `Driver` overloads
  on vehicle constructors are optional; a vehicle can also start unassigned and
  call `assignDriver(driver)` (or `setDriver(driver)`). A null assignment is
  rejected explicitly; `removeDriver()` clears it, and displaying an unassigned
  vehicle's driver prints `Driver: not assigned.` rather than throwing.
- Vehicle brands, driver names/licenses, and car fuel must not be blank; car
  doors, truck axles, and truck capacity must be positive. Truck capacity must
  also be finite. These invalid inputs throw `IllegalArgumentException`.

## C. Instructions to compile and run

Install a JDK (Java 8 or newer). Open a terminal in the repository root.

**PowerShell / Windows:**

```powershell
javac -d out src\*.java
java -cp out Main
```

**macOS / Linux:**

```sh
javac -d out src/*.java
java -cp out Main
```

The compiler creates `out` if it does not exist. You can instead use
`javac *.java` and `java Main` after changing into `src` (the assignment's
short form); that places `.class` files in `src`, which Git ignores.

To run directly from VS Code, open the repository root, install the Microsoft
**Extension Pack for Java**, and select **Run and Debug > Main**. The checked-in
VS Code settings identify `src` and `tests` as source folders.

If PowerShell reports that `debugjava.ps1` is blocked by its execution policy,
the standard `java` command does not need that helper. Run `java -cp out Main`
directly. If a newer JDK compiled the files but `java` on your PATH is Java 8,
recompile for Java 8 with `javac --release 8 -d out src\*.java` (PowerShell)
or `javac --release 8 -d out src/*.java` (macOS / Linux).

Run the dependency-free tests from the repository root:

```powershell
javac -d out src\*.java tests\*.java
java -cp out VehicleSystemTest
```

On macOS / Linux, replace the backslashes with `/`. The test output should end
with `PASS: 6 tests (VehicleSystemTest)`. The tests separately exercise each
subclass and its overrides, constructor chaining through `super`, driver
identity and sharing/reassignment, null and invalid inputs, and the `Main`
vehicle array and loop. The demo and tests were run with OpenJDK 17.

## D. Screenshots

![Terminal-style screenshot of actual Java program output](docs/screenshots/program-output.png)

The screenshot captures the program output, including distinct engine messages,
subclass details, and the same driver on the car and truck.

![Terminal-style screenshot of actual Java test output](docs/screenshots/test-output.png)

Both screenshots are terminal-style PNGs rendered from captured output of the
compiled program and test runner.

## E. Reflection

Inheritance simplified the design because `Vehicle` owns the shared brand and
year and defines a single interface for engine operations. The subclasses then
focus on their distinct details, such as fuel, sidecars, and axle counts.
Overriding let each vehicle provide meaningful engine messages without forcing
`Main` to branch on individual types. Calling `super.displayInfo()` preserved
the common output while allowing each subclass to add its own details.

The main challenge was distinguishing `protected` from default access: in a
single unnamed package, both can look similar, but `protected` also grants
subclasses access across packages, whereas default access does not. Keeping
subclass-specific fields private and using methods for driver assignment made
the boundaries clearer. Another important distinction was that keeping a
driver reference inside a vehicle does not mean exclusive ownership: the same
driver must remain usable by another vehicle. The tests check that reassignment
and removal affect only the vehicle being changed.

## Git workflow

The `main` branch is the working release. The feature branches are
`feature/vehicle` (superclass and subclasses), `feature/driver` (association),
`feature/main` (main program and array), and `feature/docs` (README and
screenshots). The UML diagram is in `docs/uml-diagram.png`.
