/**
 * A two-wheeled vehicle that may have a sidecar.
 */
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    public Motorcycle(String brand, int year, boolean hasSidecar, Driver driver) {
        this(brand, year, hasSidecar);
        assignDriver(driver);
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle engine started"
                + (hasSidecar ? " (sidecar attached)." : " (no sidecar)."));
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle | Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}
