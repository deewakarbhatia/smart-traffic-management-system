import java.util.*;

class Graph {

    private Map<String, List<Edge>> adjList = new HashMap<>();

    class Edge {
        String destination;
        int weight;

        Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    public void addNode(String node) {
        adjList.putIfAbsent(node, new ArrayList<>());
    }

    public void addEdge(String source, String destination, int weight) {

        if (!adjList.containsKey(source) || !adjList.containsKey(destination)) {
            System.out.println("One or both intersections do not exist!");
            return;
        }

        adjList.get(source).add(new Edge(destination, weight));
        adjList.get(destination).add(new Edge(source, weight));
    }

    public Map<String, List<Edge>> getGraph() {
        return adjList;
    }

    public void displayGraph() {
        for (String node : adjList.keySet()) {
            System.out.print(node + " -> ");
            for (Edge edge : adjList.get(node)) {
                System.out.print("(" + edge.destination + ", " + edge.weight + ") ");
            }
            System.out.println();
        }
    }
}