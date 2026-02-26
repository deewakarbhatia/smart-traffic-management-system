import java.util.*;

class TrafficSignal {

    Queue<Vehicle> normalQueue = new LinkedList<>();

    PriorityQueue<Vehicle> emergencyQueue =
            new PriorityQueue<>(Comparator.comparingInt(v -> v.priority));

    int totalVehicles = 0;
    int emergencyCount = 0;
    int normalCount = 0;

    public void addVehicle(Vehicle v) {

        totalVehicles++;

        if (v.priority < 4) {
            emergencyQueue.add(v);
            emergencyCount++;
            System.out.println("Emergency vehicle added!");
        } else {
            normalQueue.add(v);
            normalCount++;
            System.out.println("Normal vehicle added!");
        }

        v.display();
        displayStats();
    }

    public void processVehicle() {

        if (!emergencyQueue.isEmpty()) {
            Vehicle v = emergencyQueue.poll();
            System.out.println("Emergency vehicle passing:");
            v.display();
        }

        else if (!normalQueue.isEmpty()) {
            Vehicle v = normalQueue.poll();
            System.out.println("Normal vehicle passing:");
            v.display();
        }

        else {
            System.out.println("No vehicles waiting.");
        }

        displayStats();
    }

    private void displayStats() {
        System.out.println("Total Vehicles: " + totalVehicles);
        System.out.println("Emergency Vehicles Waiting: " + emergencyQueue.size());
        System.out.println("Normal Vehicles Waiting: " + normalQueue.size());
        System.out.println("--------------------------------");
    }
}