public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (!Double.isFinite(capacity) || capacity <= 0 || numAxles <= 0) {
            throw new IllegalArgumentException("Invalid capacity or axle count");
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck engine started");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, axles: " + numAxles);
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck engine stopped");
    }
}
