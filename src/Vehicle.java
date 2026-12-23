/**
 * Common state and engine operations for all managed vehicles.
 */
public abstract class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle brand must not be blank.");
        }
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

}
