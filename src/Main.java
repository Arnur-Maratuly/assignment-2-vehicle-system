public class Main {
    public static void main(String[] args) {
        // Create three different vehicles
        Car car = new Car("Mercedes", 2025, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Kawasaki", 2023, false);
        Truck truck = new Truck("Volvo", 2020, 15.5, 3);
        Driver driver1 = new Driver("Arnur", "KZ0905");
        // One driver can drive two vehicles
        car.assignDriver(driver1);
        motorcycle.assignDriver(driver1);
        truck.assignDriver("Dias", "KZ1105");
        // Store all vehicles in one array
        Vehicle[] vehicles = {car, motorcycle, truck};
        // Show information about each vehicle
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println("--------------------");
        }
    }
}
