public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Assign an existing driver
    public void assignDriver(Driver driver) {
        this.driver = driver;
    }
    //Create a new driver for this vehicle
    public void assignDriver(String name, String licenseNumber) {
        this.driver = new Driver(name, licenseNumber);
    }
    // Check if the vehicle has a driver
    void displayDriverInfo() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned.");
        }
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}
