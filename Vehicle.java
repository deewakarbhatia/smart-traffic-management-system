class Vehicle {

    String id;
    String type;
    String source;
    String destination;
    int priority;

    Vehicle(String id, String type, String source, String destination) {
        this.id = id;
        this.type = type;
        this.source = source;
        this.destination = destination;
        this.priority = assignPriority(type);
    }

    private int assignPriority(String type) {

        if (type.equalsIgnoreCase("Ambulance")) return 1;
        if (type.equalsIgnoreCase("FireTruck")) return 2;
        if (type.equalsIgnoreCase("Police")) return 3;

        return 4; 
    }

    public void display() {
        System.out.println("Vehicle ID: " + id +
                " | Type: " + type +
                " | From: " + source +
                " | To: " + destination +
                " | Priority: " + priority);
    }
}