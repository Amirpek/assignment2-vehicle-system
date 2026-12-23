public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        if (name == null || name.trim().isEmpty() ||
                licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Name and license number are required");
        }
        this.name = name.trim();
        this.licenseNumber = licenseNumber.trim();
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", license: " + licenseNumber);
    }
}
