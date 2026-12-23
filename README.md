# Assignment 2 - Vehicle Management System

## Project Overview
In my project, I used three vehicles. They are Mercedes, Kawasaki and Volvo. I also created two drivers, Arnur and Dias.

My program shows information about each vehicle and its driver.
It also shows when the engine starts and stops.

I used inheritance to share  common information between vehicles.
I used abstraction to define engine methods and composition to create a driver inside the Vehicle class.

## Class Hierarchy

### Vehicle 

I started my project with the Vehicle class.
I made it abstract because it is a common class for all vehicles.
It contains brand, year and driver.
The displayInfo() method prints the brand and year.

### Car

For the Car class, I added the number of doors and fuel type.
In my example, Mercedes has four doors and uses petrol.

### Motorcycle

I added hasSidecar to this class.
I used boolean because there are only two possible answers, true or false. My Kawasaki does not have a sidecar.

### Truck

The Truck class has capacity and numAxles.
My Volvo can carry 15.5 tons and has three axles.

### Driver 

This class stores the driver's name and license number.
I created the displayDriverInfo() method to show these details.

### Main 

In this class, I created all three vehicles.
I put them in one Vehicle array and used a for-each loop.
This helped me call the same methods for every vehicle.

## How I used OOP

### Inheritance 

Car, Motorcycle and Truck extend Vehicle.
I used super(brand, year) in their constructors to pass the brand and year to the Vehicle constructor.

### Abstraction 

I created two abstract methods in Vehicle.
They are startEngine() and stopEngine().
Each vehicle class has its own code for these methods.

### Method Overriding 

I used @Override in all three vehicle classes.
For example, displayInfo() in Car shows the number of doors, while displayInfo() in Truck shows the capacity and number of axles.

### Composition

For Volvo, I passed the driver's name and license number.
The Vehicle class creates a new Driver object using this information.

### Aggregation

Arnur drives both Mercedes and Kawasaki.
I created one Driver object and assigned it to both vehicles.

## Access Modifiers 

- I used private to protect driver information and vehicle details.
- I used protected for brand and year so subclasses can use them.
- I used public for methods and constructors that other classes can access.
- I used default access for displayDriverInfo() in Vehicle.
Main can call this method because both classes are in the same package.

## How to Compile and Run

I used IntelliJ IDEA and JDK 21 for this project.
Open the terminal in the project folder and enter these commands.
```bash
cd src 
javac *.java 
java Main 
```

## Program Output

![Program Output](docs/screenshots/output.png)

## Reflection 

In this assignment, I learned how to use inheritance in Java.
It was easier for me because I did not need to write the same code in every class. I also used overriding to show different information for each vehicle.
