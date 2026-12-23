/**
 * A passenger vehicle with a door count and fuel type.
 */
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0) {
            throw new IllegalArgumentException("A car must have at least one door.");
        }
        if (fuelType == null || fuelType.trim().isEmpty()) {
            throw new IllegalArgumentException("Fuel type must not be blank.");
        }
        this.doors = doors;
        this.fuelType = fuelType;
    }

    public Car(String brand, int year, int doors, String fuelType, Driver driver) {
        this(brand, year, doors, fuelType);
        assignDriver(driver);
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car engine started (" + fuelType + ").");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car | Doors: " + doors + " | Fuel: " + fuelType);
    }
}
