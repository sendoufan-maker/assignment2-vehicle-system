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
        String sidecar = hasSidecar ? "sidecar attached" : "no sidecar";
        System.out.println(brand + " motorcycle engine started (" + sidecar + ").");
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
