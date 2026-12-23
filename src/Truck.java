/**
 * A heavy vehicle with load capacity and an axle count.
 */
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (Double.isNaN(capacity) || Double.isInfinite(capacity) || capacity <= 0) {
            throw new IllegalArgumentException("Truck capacity must be finite and positive.");
        }
        if (numAxles <= 0) {
            throw new IllegalArgumentException("A truck must have at least one axle.");
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public Truck(String brand, int year, double capacity, int numAxles, Driver driver) {
        this(brand, year, capacity, numAxles);
        assignDriver(driver);
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck engine started (load capacity: "
                + capacity + " tons).");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck | Capacity: " + capacity
                + " tons | Axles: " + numAxles);
    }
}
