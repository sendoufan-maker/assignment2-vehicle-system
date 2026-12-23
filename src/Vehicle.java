/**
 * Common state and engine operations for all managed vehicles.
 */
public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle brand must not be blank.");
        }
        this.brand = brand;
        this.year = year;
    }

    public Vehicle(String brand, int year, Driver driver) {
        this(brand, year);
        assignDriver(driver);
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

    public void assignDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver must not be null; use removeDriver().");
        }
        this.driver = driver;
    }

    public void setDriver(Driver driver) {
        assignDriver(driver);
    }

    public void removeDriver() {
        this.driver = null;
    }

    public Driver getDriver() {
        return driver;
    }

    public boolean hasDriver() {
        return driver != null;
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: not assigned.");
        } else {
            driver.displayDriverInfo();
        }
    }
}
