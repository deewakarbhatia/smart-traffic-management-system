# smart-traffic-management-system
# 🚦 Smart Traffic Management System

A complete Smart Traffic Management System built using Java and Python to simulate real-world traffic optimization, emergency vehicle prioritization, and shortest route calculation using Graph Algorithms.

This project demonstrates strong understanding of Data Structures, Algorithms, and System Design principles.

---

# 📌 Project Overview

The system models a city road network as a weighted graph:

- Intersections → Nodes
- Roads → Edges
- Distance → Weights

It provides:

✔ Route optimization using Dijkstra’s Algorithm  
✔ Emergency vehicle prioritization  
✔ Traffic signal queue management  
✔ Real-time simulation via console and GUI  

---

# 🧠 Core Concepts Implemented

## 1️⃣ Graph Data Structure
- Adjacency List representation
- Undirected weighted graph
- Dynamic node & edge insertion

## 2️⃣ Dijkstra’s Algorithm
- Implemented using Priority Queue (Min Heap)
- Efficient shortest path calculation
- Time Complexity: **O(E log V)**

Where:
- E = number of roads
- V = number of intersections

## 3️⃣ Traffic Signal Management

Two separate queues are maintained:

### 🚑 Emergency Queue
- Implemented using PriorityQueue
- Priority order:
  1. Ambulance
  2. FireTruck
  3. Police

### 🚗 Normal Queue
- Implemented using FIFO Queue (LinkedList)

Emergency vehicles are always processed first.

---

# 🛠 Technologies Used

### 🔹 Java Version
- Graph.java
- Dijkstra.java
- Vehicle.java
- TrafficSignal.java
- Main.java

### 🔹 Python GUI Version
- Tkinter
- heapq
- deque

---

# 📂 Project Structure

```
smart-traffic-management-system/
│
├── java-version/
│   ├── Graph.java
│   ├── Dijkstra.java
│   ├── Vehicle.java
│   ├── TrafficSignal.java
│   └── Main.java
│
├── python-gui-version/
│   └── traffic_simulation.py
│
└── README.md
```

---

# ▶ How to Run

## 🔹 Run Java Version

1. Open terminal inside java-version folder
2. Compile:
```
javac *.java
```

3. Run:
```
java Main
```

---

## 🔹 Run Python GUI Version

Make sure Python is installed.

```
python traffic_simulation.py
```

GUI dashboard will open.

---

# 🚀 Features

✔ Add Intersections  
✔ Add Roads  
✔ Display Road Network  
✔ Calculate Shortest Path  
✔ Add Vehicles with Source & Destination  
✔ Emergency Vehicle Priority Handling  
✔ Traffic Signal Processing  
✔ Real-Time Statistics Display  

---

# 📊 Sample Traffic Signal Output

```
Emergency vehicle added!
Vehicle ID: V101 | Type: Ambulance | From: A | To: D | Priority: 1

Emergency vehicle passing:
Vehicle ID: V101 | Type: Ambulance | From: A | To: D | Priority: 1

Total Vehicles: 5
Emergency Vehicles Waiting: 1
Normal Vehicles Waiting: 2
```

---

# 🔮 Future Improvements

- Real-time traffic density simulation
- Machine Learning congestion prediction
- Web-based deployment
- Integration with mapping APIs
- Multi-threaded signal management

---

# 👨‍💻 Author

Deewakar Bhatia  
Computer Science Engineering Student  

---

# ⭐ Why This Project Is Strong

This project demonstrates:

✔ Graph Algorithm Implementation  
✔ Priority Queue & Heap Usage  
✔ Queue Data Structure  
✔ Real-World System Simulation  
✔ Clean Object-Oriented Design  
✔ Time Complexity Optimization  

