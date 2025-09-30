// Target Interface (What the client expects)
interface Movable {
    // Returns speed in miles per hour (MPH)
    double getSpeed();
    void move(int distance);
}

// Adaptee (The class that needs to be adapted)
class Drone {
    // Returns speed in kilometers per hour (KPH)
    public double getSpeedKPH() {
        return 100.0;
    }

    public void fly(int altitude) {
        System.out.println("Drone flying at altitude: " + altitude + " feet.");
    }
}

// The Adapter: Implements the Target interface and holds a reference to the Adaptee
class DroneAdapter implements Movable {
    private Drone drone;

    public DroneAdapter(Drone drone) {
        this.drone = drone;
    }

    @Override
    public double getSpeed() {
        // Convert KPH to MPH (1 KPH = 0.621371 MPH)
        double speedKPH = drone.getSpeedKPH();
        return speedKPH * 0.621371;
    }

    @Override
    public void move(int distance) {
        // Map the 'move' call to the 'fly' method of the drone
        System.out.print("DroneAdapter received 'move' command. ");
        drone.fly(distance * 10); // Simple mapping: distance → altitude
    }
}

// A normal Movable implementation: Car
class Car implements Movable {
    @Override
    public double getSpeed() {
        return 60.0; // Car speed in MPH
    }

    @Override
    public void move(int distance) {
        System.out.println("Car moving " + distance + " miles.");
    }
}

public class AdapterPatternDemo {
    public static void main(String[] args) {
        // Using Car (already matches Movable)
        Movable car = new Car();

        // Using Drone (adapted to Movable via DroneAdapter)
        Drone drone = new Drone();
        Movable adaptedDrone = new DroneAdapter(drone);

        System.out.println("--- Using the Car (Native Movable) ---");
        car.move(50);
        System.out.printf("Car Speed: %.2f MPH\n", car.getSpeed());

        System.out.println("\n--- Using the Drone (Adapted to Movable) ---");
        adaptedDrone.move(5);
        System.out.printf("Drone Speed: %.2f MPH (Original was %.1f KPH)\n",
                adaptedDrone.getSpeed(), drone.getSpeedKPH());
    }
}
