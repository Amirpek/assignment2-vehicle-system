# Vehicle Management System

This Java program starts and stops four vehicles and prints their details and drivers. The Toyota and Yamaha share a driver, so Amir appears twice in the output.

## Classes

`Vehicle` is abstract. Its constructor sets the brand and year, and `displayInfo()` prints them. Each vehicle type has to provide its own `startEngine()` and `stopEngine()`.

- `Car`, `Motorcycle` and `Truck` extend `Vehicle` directly. Each calls `super(brand, year)` and adds its own details to `super.displayInfo()`.
- `ElectricCar` extends `Car`, so it inherits from `Vehicle` indirectly. It adds the battery size and switches an electric motor on and off.
- `Driver` stores a name and license number. Its `displayDriverInfo()` method prints both.
- `Main` puts all four objects in a `Vehicle[]`. The same loop calls different methods depending on the actual type of each object.

![Vehicle class hierarchy](docs/uml-diagram.png)

## Drivers

The truck creates its own driver record from a name and license number. Only that truck holds the record (composition). The car and motorcycle both receive the same existing `Driver` object (aggregation). A vehicle without a driver prints `Driver: unassigned`.

## Run

Install a JDK and run these commands from the project folder.

```sh
cd src
javac *.java
java Main
```

## Output

![Toyota and Yamaha share Amir's license number](docs/screenshots/car-and-bike.png)

![Volvo truck and Nissan electric car with their drivers](docs/screenshots/truck-and-electric.png)

Reflection

I learned how to use inheritance and abstract classes in Java. Inheritance helped me avoid writing the same code for every vehicle. I also used method overriding to make each vehicle start and stop its engine differently.

The hardest part for me was understanding the difference between protected and default access modifiers. After working with different classes, I understood when to use them and how they affect access to fields and methods.
