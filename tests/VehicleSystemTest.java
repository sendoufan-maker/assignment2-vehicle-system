import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

public class VehicleSystemTest {
    public static void main(String[] args) {
        car();
        motorcycle();
        truck();
        drivers();
        invalidValues();
        mainArray();
        System.out.println("PASS: 6 tests (VehicleSystemTest)");
    }

    private static void car() {
        Vehicle vehicle = new Car("Toyota", 2022, 4, "Hybrid");
        Car car = (Car) vehicle;
        check(vehicle.getBrand().equals("Toyota") && vehicle.getYear() == 2022, "car superclass");
        check(car.getDoors() == 4 && car.getFuelType().equals("Hybrid"), "car fields");
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(output.contains("Toyota car engine started (Hybrid)."), "car start");
        check(output.contains("Vehicle: Toyota (2022)"), "car common display");
        check(output.contains("Type: Car | Doors: 4 | Fuel: Hybrid"), "car details");
        check(output.contains("Toyota car engine stopped."), "car stop");
    }

    private static void motorcycle() {
        Vehicle vehicle = new Motorcycle("Harley-Davidson", 2020, true);
        check(vehicle.getBrand().equals("Harley-Davidson") && vehicle.getYear() == 2020,
                "motorcycle superclass");
        check(((Motorcycle) vehicle).hasSidecar(), "motorcycle sidecar");
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(output.contains("motorcycle engine started (sidecar attached)."), "motorcycle start");
        check(output.contains("Type: Motorcycle | Sidecar: Yes"), "motorcycle details");
        check(output.contains("motorcycle engine stopped."), "motorcycle stop");
        Vehicle without = new Motorcycle("Honda", 2023, false);
        output = capture(() -> {
            without.startEngine();
            without.displayInfo();
        });
        check(output.contains("(no sidecar).") && output.contains("Sidecar: No"), "no sidecar");
    }

    private static void truck() {
        Vehicle vehicle = new Truck("Volvo", 2021, 12.5, 3);
        Truck truck = (Truck) vehicle;
        check(vehicle.getBrand().equals("Volvo") && vehicle.getYear() == 2021, "truck superclass");
        check(truck.getCapacity() == 12.5 && truck.getNumAxles() == 3, "truck fields");
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(output.contains("Volvo truck engine started (load capacity: 12.5 tons)."), "truck start");
        check(output.contains("Type: Truck | Capacity: 12.5 tons | Axles: 3"), "truck details");
        check(output.contains("Volvo truck engine stopped."), "truck stop");
    }

    private static void drivers() {
        Driver alex = new Driver("Alex Morgan", "DL-1024");
        Driver sam = new Driver("Sam Rivera", "DL-2058");
        Vehicle car = new Car("Toyota", 2022, 4, "Hybrid");
        Vehicle motorcycle = new Motorcycle("Honda", 2023, false, sam);
        Vehicle truck = new Truck("Volvo", 2021, 12.5, 3);
        check(alex.getName().equals("Alex Morgan") && alex.getLicenseNumber().equals("DL-1024"),
                "driver fields");
        check(!car.hasDriver() && car.getDriver() == null, "initially unassigned");
        check(capture(car::displayDriverInfo).contains("Driver: not assigned."), "unassigned output");
        car.assignDriver(alex);
        truck.setDriver(alex);
        check(car.hasDriver() && car.getDriver() == alex && truck.getDriver() == alex,
                "shared driver identity");
        check(motorcycle.getDriver() == sam, "motorcycle constructor driver");
        check(capture(car::displayDriverInfo).contains("Driver: Alex Morgan | License: DL-1024"),
                "driver display");
        car.removeDriver();
        check(car.getDriver() == null && truck.getDriver() == alex, "removal stays local");
        car.assignDriver(sam);
        check(car.getDriver() == sam && truck.getDriver() == alex, "reassignment stays local");
        check(new Car("Ford", 2020, 2, "Gasoline", sam).getDriver() == sam, "car constructor driver");
        check(new Truck("Volvo", 2021, 5, 2, sam).getDriver() == sam, "truck constructor driver");
    }

    private static void invalidValues() {
        Vehicle car = new Car("Toyota", 2022, 4, "Hybrid");
        car.removeDriver();
        car.removeDriver();
        illegal(() -> car.assignDriver(null));
        illegal(() -> car.setDriver(null));
        illegal(() -> new Car(null, 2022, 4, "Hybrid"));
        illegal(() -> new Car(" ", 2022, 4, "Hybrid"));
        illegal(() -> new Car("Toyota", 2022, 0, "Hybrid"));
        illegal(() -> new Car("Toyota", 2022, 4, null));
        illegal(() -> new Truck("Volvo", 2021, -1, 3));
        illegal(() -> new Truck("Volvo", 2021, Double.NaN, 3));
        illegal(() -> new Truck("Volvo", 2021, Double.POSITIVE_INFINITY, 3));
        illegal(() -> new Truck("Volvo", 2021, 5, 0));
        illegal(() -> new Driver(null, "DL-1024"));
        illegal(() -> new Driver("Alex", ""));
    }

    private static void mainArray() {
        String output = capture(() -> Main.main(new String[0]));
        check(output.contains("=== Vehicle Management System ==="), "main heading");
        int car = output.indexOf("Type: Car");
        int motorcycle = output.indexOf("Type: Motorcycle");
        int truck = output.indexOf("Type: Truck");
        check(car >= 0 && motorcycle > car && truck > motorcycle, "array types and order");
        check(output.contains("car engine started") && output.contains("car engine stopped")
                && output.contains("motorcycle engine started") && output.contains("motorcycle engine stopped")
                && output.contains("truck engine started") && output.contains("truck engine stopped"),
                "array engine methods");
        check(count(output, "Driver: Alex Morgan | License: DL-1024") == 2
                && count(output, "Driver: Sam Rivera | License: DL-2058") == 1, "main driver assignments");
        check(output.contains("Shared driver: Alex Morgan drives the car and truck."), "shared driver note");
    }

    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream stream = new PrintStream(output, true, "UTF-8")) {
            System.setOut(stream);
            action.run();
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError("UTF-8 must be available.", e);
        } finally {
            System.setOut(original);
        }
        return new String(output.toByteArray(), StandardCharsets.UTF_8);
    }

    private static int count(String text, String target) {
        int matches = 0;
        int index = 0;
        while ((index = text.indexOf(target, index)) != -1) {
            matches++;
            index += target.length();
        }
        return matches;
    }

    private static void illegal(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
