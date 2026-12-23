/**
 * Driver details that can be shared by more than one vehicle.
 */
public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Driver name must not be blank.");
        }
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("License number must not be blank.");
        }
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}
