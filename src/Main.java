public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle bike = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2019, 12.5, 3);
        ElectricCar electric = new ElectricCar("Nissan", 2021, 5, 40);

        Driver amir = new Driver("Amir", "KZ101");
        car.assignDriver(amir);
        bike.assignDriver(amir);
        truck.assignDriver("Dias", "KZ102");
        electric.assignDriver("Dana", "KZ103");

        Vehicle[] vehicles = {car, bike, truck, electric};
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) continue;

            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
