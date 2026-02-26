import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Graph graph = new Graph();
        TrafficSignal signal = new TrafficSignal();

        while (true) {

            System.out.println("\n===== SMART TRAFFIC SYSTEM =====");
            System.out.println("1. Add Intersection");
            System.out.println("2. Add Road");
            System.out.println("3. Display Map");
            System.out.println("4. Find Shortest Route");
            System.out.println("5. Add Vehicle");
            System.out.println("6. Process Traffic Signal");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter intersection name: ");
                    String node = sc.next();
                    graph.addNode(node);
                    System.out.println("Intersection added!");
                    break;

                case 2:
                    System.out.print("Enter source: ");
                    String src = sc.next();

                    System.out.print("Enter destination: ");
                    String dest = sc.next();

                    System.out.print("Enter distance: ");
                    int weight = sc.nextInt();

                    graph.addEdge(src, dest, weight);
                    System.out.println("Road added!");
                    break;

                case 3:
                    graph.displayGraph();
                    break;

                case 4:
                    System.out.print("Enter starting point: ");
                    String start = sc.next();
                    Dijkstra.shortestPath(graph, start);
                    break;

                case 5:

    System.out.print("Enter Vehicle ID: ");
    String id = sc.next();

    System.out.print("Enter Vehicle Type (Ambulance/FireTruck/Police/Car/Bike/Truck): ");
    String type = sc.next();

    System.out.print("Enter Source: ");
    String source = sc.next();

    System.out.print("Enter Destination: ");
    String destination = sc.next();

    Vehicle vehicle = new Vehicle(id, type, source, destination);
    signal.addVehicle(vehicle);

    break;

                case 6:
                    signal.processVehicle();
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}