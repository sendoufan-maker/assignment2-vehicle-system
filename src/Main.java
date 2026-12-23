/**
 * Demonstrates polymorphic processing and shared driver assignments.
 */
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2020, true);
        Truck truck = new Truck("Volvo", 2021, 12.5, 3);

        Driver alex = new Driver("Alex Morgan", "DL-1024");
        Driver sam = new Driver("Sam Rivera", "DL-2058");
        car.assignDriver(alex);
        motorcycle.assignDriver(sam);
        truck.assignDriver(alex);

        Vehicle[] vehicles = {car, motorcycle, truck};

        System.out.println("=== Vehicle Management System ===");
        for (Vehicle vehicle : vehicles) {
            System.out.println();
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriverInfo();
        }
        System.out.println();
        System.out.println("Shared driver: Alex Morgan drives the car and truck.");
    }
}
