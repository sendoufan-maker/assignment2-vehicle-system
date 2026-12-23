public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand must not be blank.");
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

    public Driver getDriver() {
        return driver;
    }

    public boolean hasDriver() {
        return driver != null;
    }

    public void assignDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Use removeDriver() to clear an assignment.");
        }
        this.driver = driver;
    }

    public void setDriver(Driver driver) {
        assignDriver(driver);
    }

    public void removeDriver() {
        driver = null;
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: not assigned.");
        } else {
            driver.displayDriverInfo();
        }
    }
}
