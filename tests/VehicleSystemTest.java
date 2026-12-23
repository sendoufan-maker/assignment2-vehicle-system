import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class VehicleSystemTest {
    public static void main(String[] args) {
        testCar();
        testMotorcycle();
        testTruck();
        testDriverRelationships();
        testNullAndInvalidInput();
        testMainArray();
        System.out.println("PASS: 6 tests (VehicleSystemTest)");
    }

    private static void testCar() {
        Vehicle vehicle = new Car("Toyota", 2022, 4, "Hybrid");
        Car car = (Car) vehicle;
        check(vehicle.getBrand().equals("Toyota"), "car inherits brand");
        check(vehicle.getYear() == 2022, "car inherits year");
        check(car.getDoors() == 4, "car doors");
        check(car.getFuelType().equals("Hybrid"), "car fuel");
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(output.contains("Toyota car engine started (Hybrid)."), "car start override");
        check(output.contains("Vehicle: Toyota (2022)"), "car superclass display");
        check(output.contains("Type: Car | Doors: 4 | Fuel: Hybrid"), "car display override");
        check(output.contains("Toyota car engine stopped."), "car stop override");
    }

    private static void testMotorcycle() {
        Vehicle vehicle = new Motorcycle("Harley-Davidson", 2020, true);
        Motorcycle motorcycle = (Motorcycle) vehicle;
        check(vehicle.getBrand().equals("Harley-Davidson"), "motorcycle inherits brand");
        check(vehicle.getYear() == 2020, "motorcycle inherits year");
        check(motorcycle.hasSidecar(), "motorcycle sidecar");
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(output.contains("motorcycle engine started (sidecar attached)."), "motorcycle start");
        check(output.contains("Type: Motorcycle | Sidecar: Yes"), "motorcycle display");
        check(output.contains("motorcycle engine stopped."), "motorcycle stop");
        Motorcycle withoutSidecar = new Motorcycle("Honda", 2023, false);
        output = capture(() -> {
            withoutSidecar.startEngine();
            withoutSidecar.displayInfo();
        });
        check(output.contains("(no sidecar)."), "motorcycle without sidecar start");
        check(output.contains("Sidecar: No"), "motorcycle without sidecar display");
    }

    private static void testTruck() {
        Vehicle vehicle = new Truck("Volvo", 2021, 12.5, 3);
        Truck truck = (Truck) vehicle;
        check(vehicle.getBrand().equals("Volvo"), "truck inherits brand");
        check(vehicle.getYear() == 2021, "truck inherits year");
        check(truck.getCapacity() == 12.5, "truck capacity");
        check(truck.getNumAxles() == 3, "truck axles");
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(output.contains("Volvo truck engine started (load capacity: 12.5 tons)."), "truck start");
        check(output.contains("Type: Truck | Capacity: 12.5 tons | Axles: 3"), "truck display");
        check(output.contains("Volvo truck engine stopped."), "truck stop");
    }

    private static void testDriverRelationships() {
        Driver alex = new Driver("Alex Morgan", "DL-1024");
        Driver sam = new Driver("Sam Rivera", "DL-2058");
        Vehicle car = new Car("Toyota", 2022, 4, "Hybrid");
        Vehicle motorcycle = new Motorcycle("Honda", 2023, false, sam);
        Vehicle truck = new Truck("Volvo", 2021, 12.5, 3);
        check(alex.getName().equals("Alex Morgan"), "driver name");
        check(alex.getLicenseNumber().equals("DL-1024"), "driver license");
        check(car.getDriver() == null && !car.hasDriver(), "initially unassigned");
        check(capture(car::displayDriverInfo).contains("Driver: not assigned."), "unassigned display");
        car.assignDriver(alex);
        truck.setDriver(alex);
        check(car.getDriver() == alex && truck.getDriver() == alex, "shared driver instance");
        check(motorcycle.getDriver() == sam, "driver supplied to constructor");
        check(car.hasDriver() && truck.hasDriver(), "assigned driver flag");
        check(capture(car::displayDriverInfo).contains("Driver: Alex Morgan | License: DL-1024"),
                "driver display");
        car.removeDriver();
        check(car.getDriver() == null && truck.getDriver() == alex, "removal does not change other vehicle");
        car.assignDriver(sam);
        check(car.getDriver() == sam && truck.getDriver() == alex, "reassignment is independent");
        check(new Car("Ford", 2020, 2, "Gasoline", sam).getDriver() == sam, "car driver constructor");
        check(new Truck("Volvo", 2021, 5, 2, sam).getDriver() == sam, "truck driver constructor");
    }

    private static void testNullAndInvalidInput() {
        Vehicle car = new Car("Toyota", 2022, 4, "Hybrid");
        car.removeDriver();
        car.removeDriver();
        expectIllegalArgument(() -> car.assignDriver(null));
        expectIllegalArgument(() -> car.setDriver(null));
        expectIllegalArgument(() -> new Car(null, 2022, 4, "Hybrid"));
        expectIllegalArgument(() -> new Car(" ", 2022, 4, "Hybrid"));
        expectIllegalArgument(() -> new Car("Toyota", 2022, 0, "Hybrid"));
        expectIllegalArgument(() -> new Car("Toyota", 2022, 4, null));
        expectIllegalArgument(() -> new Truck("Volvo", 2021, -1, 3));
        expectIllegalArgument(() -> new Truck("Volvo", 2021, Double.NaN, 3));
        expectIllegalArgument(() -> new Truck("Volvo", 2021, Double.POSITIVE_INFINITY, 3));
        expectIllegalArgument(() -> new Truck("Volvo", 2021, 5, 0));
        expectIllegalArgument(() -> new Driver(null, "DL-1024"));
        expectIllegalArgument(() -> new Driver("Alex", ""));
    }

    private static void testMainArray() {
        String output = capture(() -> Main.main(new String[0]));
        check(output.contains("=== Vehicle Management System ==="), "main heading");
        check(output.contains("Type: Car") && output.contains("Type: Motorcycle")
                && output.contains("Type: Truck"), "all array types displayed");
        check(output.indexOf("Type: Car") < output.indexOf("Type: Motorcycle")
                && output.indexOf("Type: Motorcycle") < output.indexOf("Type: Truck"), "array order");
        check(output.contains("car engine started") && output.contains("car engine stopped")
                && output.contains("motorcycle engine started") && output.contains("motorcycle engine stopped")
                && output.contains("truck engine started") && output.contains("truck engine stopped"),
                "all array engine operations");
        check(count(output, "Driver: Alex Morgan | License: DL-1024") == 2
                && count(output, "Driver: Sam Rivera | License: DL-2058") == 1, "main driver assignments");
        check(output.contains("Shared driver: Alex Morgan drives the car and truck."), "main shared driver note");
    }

    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream stream = new PrintStream(output, true, "UTF-8")) {
            System.setOut(stream);
            action.run();
        } catch (java.io.UnsupportedEncodingException e) {
            throw new AssertionError("UTF-8 should be available", e);
        } finally {
            System.setOut(original);
        }
        return new String(output.toByteArray(), StandardCharsets.UTF_8);
    }

    private static int count(String text, String target) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(target, index)) != -1) {
            count++;
            index += target.length();
        }
        return count;
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
