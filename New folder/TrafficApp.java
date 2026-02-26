import javax.swing.*;
import java.awt.*;
import java.util.*;

public class TrafficApp {

    private Graph graph = new Graph();
    private TrafficSignal signal = new TrafficSignal();
    private JTextArea outputArea;

    public TrafficApp() {

        JFrame frame = new JFrame("🚦 Smart Traffic Management System");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        
        JPanel topPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        topPanel.setBorder(BorderFactory.createTitledBorder("City Controls"));

        JTextField nodeField = new JTextField();
        JButton addNodeBtn = new JButton("Add Intersection");

        JTextField srcField = new JTextField();
        JTextField destField = new JTextField();
        JTextField weightField = new JTextField();
        JButton addRoadBtn = new JButton("Add Road");

        JTextField startField = new JTextField();
        JButton shortestPathBtn = new JButton("Find Shortest Path");

        JButton displayBtn = new JButton("Display Map");

        topPanel.add(new JLabel("Intersection Name:"));
        topPanel.add(nodeField);
        topPanel.add(addNodeBtn);

        topPanel.add(new JLabel("Source:"));
        topPanel.add(srcField);
        topPanel.add(new JLabel("Destination:"));
        topPanel.add(destField);
        topPanel.add(new JLabel("Distance:"));
        topPanel.add(weightField);
        topPanel.add(addRoadBtn);

        topPanel.add(new JLabel("Start Node:"));
        topPanel.add(startField);
        topPanel.add(shortestPathBtn);
        topPanel.add(displayBtn);

        
        JPanel rightPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Traffic Signal"));

        JTextField vehicleIdField = new JTextField();
        JTextField vehicleTypeField = new JTextField();
        JTextField vehicleSrcField = new JTextField();
        JTextField vehicleDestField = new JTextField();

        JButton addVehicleBtn = new JButton("Add Vehicle");
        JButton processBtn = new JButton("Process Signal");

        rightPanel.add(new JLabel("Vehicle ID:"));
        rightPanel.add(vehicleIdField);
        rightPanel.add(new JLabel("Type (Ambulance/Car):"));
        rightPanel.add(vehicleTypeField);
        rightPanel.add(new JLabel("Source:"));
        rightPanel.add(vehicleSrcField);
        rightPanel.add(new JLabel("Destination:"));
        rightPanel.add(vehicleDestField);
        rightPanel.add(addVehicleBtn);
        rightPanel.add(processBtn);

        
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("System Output"));

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(rightPanel, BorderLayout.EAST);
        frame.add(scrollPane, BorderLayout.CENTER);

        

        
        addNodeBtn.addActionListener(e -> {
            String node = nodeField.getText();
            graph.addNode(node);
            outputArea.append("Intersection Added: " + node + "\n");
        });

       
        addRoadBtn.addActionListener(e -> {
            try {
                String src = srcField.getText();
                String dest = destField.getText();
                int weight = Integer.parseInt(weightField.getText());
                graph.addEdge(src, dest, weight);
                outputArea.append("Road Added: " + src + " - " + dest + "\n");
            } catch (Exception ex) {
                outputArea.append("Invalid distance!\n");
            }
        });

        
        displayBtn.addActionListener(e -> {
            outputArea.append("\nCity Map:\n");
            for (String node : graph.getGraph().keySet()) {
                outputArea.append(node + " -> ");
                for (Graph.Edge edge : graph.getGraph().get(node)) {
                    outputArea.append("(" + edge.destination + ", " + edge.weight + ") ");
                }
                outputArea.append("\n");
            }
        });

       
        shortestPathBtn.addActionListener(e -> {
            String start = startField.getText();
            Map<String, Integer> distance = runDijkstra(start);

            outputArea.append("\nShortest distances from " + start + ":\n");
            for (String node : distance.keySet()) {
                outputArea.append(node + " : " + distance.get(node) + "\n");
            }
        });

        
        addVehicleBtn.addActionListener(e -> {
            String id = vehicleIdField.getText();
            String type = vehicleTypeField.getText();
            String src = vehicleSrcField.getText();
            String dest = vehicleDestField.getText();

            Vehicle v = new Vehicle(id, type, src, dest);
            signal.addVehicle(v);
            outputArea.append("Vehicle Added: " + id + "\n");
        });

        
        processBtn.addActionListener(e -> {
            signal.processVehicle();
            outputArea.append("Signal Processed\n");
        });

        frame.setVisible(true);
    }

    
    private Map<String, Integer> runDijkstra(String start) {

        Map<String, Integer> distance = new HashMap<>();
        PriorityQueue<Node> pq =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));

        for (String node : graph.getGraph().keySet()) {
            distance.put(node, Integer.MAX_VALUE);
        }

        if (!distance.containsKey(start)) return distance;

        distance.put(start, 0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Graph.Edge edge : graph.getGraph().get(current.name)) {

                int newDist = distance.get(current.name) + edge.weight;

                if (newDist < distance.get(edge.destination)) {
                    distance.put(edge.destination, newDist);
                    pq.add(new Node(edge.destination, newDist));
                }
            }
        }

        return distance;
    }

    static class Node {
        String name;
        int distance;

        Node(String name, int distance) {
            this.name = name;
            this.distance = distance;
        }
    }

    public static void main(String[] args) {
        new TrafficApp();
    }
}