public class Main {
    public static void main(String[] args) {
        Car car = new Car("Mercedes", 2025, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Kawasaki", 2023, false);
        Truck truck = new Truck("Volvo", 2020, 15.5, 3);
        Driver driver1 = new Driver("Arnur", "KZ0905");
        car.assignDriver(driver1);
        motorcycle.assignDriver(driver1);
        truck.assignDriver("Dias", "KZ1105");
        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println("--------------------");
        }
    }
}
