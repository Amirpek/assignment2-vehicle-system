public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0 || fuelType == null || fuelType.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid doors or fuel type");
        }
        this.doors = doors;
        this.fuelType = fuelType.trim();
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car engine started");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", fuel: " + fuelType);
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car engine stopped");
    }
}
