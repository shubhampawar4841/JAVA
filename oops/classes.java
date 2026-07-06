public class Car {

    // Attributes (Instance Variables)
    private String brand;
    private String model;
    private String color;
    private int year;
    private double fuelLevel;
    private int speed;
    private boolean engineOn;

    // Default Constructor
    public Car() {
        this.brand = "Unknown";
        this.model = "Unknown";
        this.color = "White";
        this.year = 2025;
        this.fuelLevel = 100;
        this.speed = 0;
        this.engineOn = false;
    }

    // Parameterized Constructor
    public Car(String brand, String model, String color, int year) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.year = year;
        this.fuelLevel = 100;
        this.speed = 0;
        this.engineOn = false;
    }

    // Start Engine
    public void startEngine() {
        if (!engineOn) {
            engineOn = true;
            System.out.println("Engine Started.");
        } else {
            System.out.println("Engine is already running.");
        }
    }

    // Stop Engine
    public void stopEngine() {
        if (speed == 0) {
            engineOn = false;
            System.out.println("Engine Stopped.");
        } else {
            System.out.println("Stop the car before turning off the engine.");
        }
    }

    // Accelerate
    public void accelerate(int increment) {
        if (engineOn) {
            speed += increment;
            fuelLevel -= increment * 0.1;

            if (fuelLevel < 0)
                fuelLevel = 0;

            System.out.println("Accelerated to " + speed + " km/h");
        } else {
            System.out.println("Start the engine first.");
        }
    }

    // Brake
    public void brake(int decrement) {
        speed -= decrement;

        if (speed < 0)
            speed = 0;

        System.out.println("Speed reduced to " + speed + " km/h");
    }

    // Refuel
    public void refuel(double liters) {
        fuelLevel += liters;

        if (fuelLevel > 100)
            fuelLevel = 100;

        System.out.println("Fuel Level: " + fuelLevel + "%");
    }

    // Honk
    public void honk() {
        System.out.println("Beep Beep!");
    }

    // Display Status
    public void displayStatus() {
        System.out.println("--------- Car Details ---------");
        System.out.println("Brand       : " + brand);
        System.out.println("Model       : " + model);
        System.out.println("Color       : " + color);
        System.out.println("Year        : " + year);
        System.out.println("Speed       : " + speed + " km/h");
        System.out.println("Fuel Level  : " + fuelLevel + "%");
        System.out.println("Engine On   : " + engineOn);
        System.out.println("--------------------------------");
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getYear() {
        return year;
    }

    public int getSpeed() {
        return speed;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public boolean isEngineOn() {
        return engineOn;
    }

    // Setters
    public void setColor(String color) {
        this.color = color;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }
}