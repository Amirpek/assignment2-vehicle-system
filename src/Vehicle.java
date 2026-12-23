public abstract class Vehicle {
    protected final String brand;
    private final int year;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.trim().isEmpty() || year <= 0) {
            throw new IllegalArgumentException("Invalid brand or year");
        }
        this.brand = brand.trim();
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println(brand + " (" + year + ")");
    }
}
