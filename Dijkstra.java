import java.util.*;

class Dijkstra {

    static class Node {
        String name;
        int distance;

        Node(String name, int distance) {
            this.name = name;
            this.distance = distance;
        }
    }

    public static void shortestPath(Graph graph, String start) {

        Map<String, Integer> distance = new HashMap<>();
        PriorityQueue<Node> pq =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));

        for (String node : graph.getGraph().keySet()) {
            distance.put(node, Integer.MAX_VALUE);
        }

        if (!distance.containsKey(start)) {
            System.out.println("Starting point not found!");
            return;
        }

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

        System.out.println("\nShortest distances from " + start + ":");
        for (String node : distance.keySet()) {
            System.out.println(node + " : " + distance.get(node));
        }
    }
}