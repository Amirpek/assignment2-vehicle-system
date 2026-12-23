public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.trim().isEmpty() || year <= 0) {
            throw new IllegalArgumentException("Invalid brand or year");
        }
        this.brand = brand.trim();
        this.year = year;
    }

    // This record belongs to this vehicle only.
    void assignDriver(String name, String licenseNumber) {
        driver = new Driver(name, licenseNumber);
    }

    // An existing driver can be shared by several vehicles.
    void assignDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null");
        }
        this.driver = driver;
    }

    void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: unassigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println(brand + " (" + year + ")");
    }
}
