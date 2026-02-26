import tkinter as tk
from tkinter import ttk
import heapq
from collections import deque

#  GRAPH 
class Graph:
    def __init__(self):
        self.graph = {}

    def add_node(self, node):
        if node not in self.graph:
            self.graph[node] = []

    def add_edge(self, src, dest, weight):
        if src not in self.graph or dest not in self.graph:
            return False
        self.graph[src].append((dest, weight))
        self.graph[dest].append((src, weight))
        return True

    def dijkstra(self, start, end):
        if start not in self.graph or end not in self.graph:
            return None, None

        dist = {node: float('inf') for node in self.graph}
        parent = {}
        dist[start] = 0
        pq = [(0, start)]

        while pq:
            current_dist, node = heapq.heappop(pq)

            for neighbor, weight in self.graph[node]:
                new_dist = current_dist + weight
                if new_dist < dist[neighbor]:
                    dist[neighbor] = new_dist
                    parent[neighbor] = node
                    heapq.heappush(pq, (new_dist, neighbor))

        if dist[end] == float('inf'):
            return None, None

        path = []
        temp = end
        while temp:
            path.append(temp)
            temp = parent.get(temp)
        path.reverse()

        return path, dist[end]


#  VEHICLE 
class Vehicle:
    def __init__(self, vid, vtype):
        self.id = vid
        self.type = vtype
        self.priority = self.assign_priority()

    def assign_priority(self):
        if self.type.lower() == "ambulance":
            return 1
        if self.type.lower() == "firetruck":
            return 2
        if self.type.lower() == "police":
            return 3
        return 4



class TrafficSignal:
    def __init__(self):
        self.emergency_queue = []
        self.normal_queue = deque()

    def add_vehicle(self, vehicle):
        if vehicle.priority < 4:
            heapq.heappush(self.emergency_queue, (vehicle.priority, vehicle))
            return "🚑 Emergency vehicle added to priority queue."
        else:
            self.normal_queue.append(vehicle)
            return "🚗 Normal vehicle added to queue."

    def process(self):
        if self.emergency_queue:
            _, v = heapq.heappop(self.emergency_queue)
            return f"🚑 Processed Emergency Vehicle: {v.id}"
        elif self.normal_queue:
            v = self.normal_queue.popleft()
            return f"🚗 Processed Normal Vehicle: {v.id}"
        else:
            return "⚠ No vehicles waiting."

    def stats(self):
        return len(self.emergency_queue), len(self.normal_queue)



class SmartTrafficApp:

    def __init__(self, root):
        self.graph = Graph()
        self.signal = TrafficSignal()

        root.title("🚦 SMART TRAFFIC CONTROL DASHBOARD")
        root.geometry("1000x700")
        root.configure(bg="#1e1e2f")

        notebook = ttk.Notebook(root)
        notebook.pack(fill="both", expand=True)

        self.city_tab = tk.Frame(notebook, bg="#1e1e2f")
        self.route_tab = tk.Frame(notebook, bg="#1e1e2f")
        self.signal_tab = tk.Frame(notebook, bg="#1e1e2f")

        notebook.add(self.city_tab, text="City Management")
        notebook.add(self.route_tab, text="Shortest Route")
        notebook.add(self.signal_tab, text="Traffic Signal")

        self.build_city_tab()
        self.build_route_tab()
        self.build_signal_tab()
        self.build_output(root)

    
    def build_city_tab(self):

        tk.Label(self.city_tab, text="📍 Add Intersection",
                 fg="white", bg="#1e1e2f", font=("Segoe UI", 14, "bold")).pack(pady=10)

        tk.Label(self.city_tab, text="Enter Intersection Name:",
                 fg="white", bg="#1e1e2f").pack()

        self.node_entry = tk.Entry(self.city_tab, width=30)
        self.node_entry.pack(pady=5)

        ttk.Button(self.city_tab, text="Add Intersection",
                   command=self.add_node).pack(pady=5)

        tk.Label(self.city_tab, text="🛣 Add Road Between Intersections",
                 fg="white", bg="#1e1e2f", font=("Segoe UI", 14, "bold")).pack(pady=15)

        tk.Label(self.city_tab, text="Source Intersection:",
                 fg="white", bg="#1e1e2f").pack()
        self.src_entry = tk.Entry(self.city_tab, width=30)
        self.src_entry.pack()

        tk.Label(self.city_tab, text="Destination Intersection:",
                 fg="white", bg="#1e1e2f").pack()
        self.dest_entry = tk.Entry(self.city_tab, width=30)
        self.dest_entry.pack()

        tk.Label(self.city_tab, text="Distance (Weight):",
                 fg="white", bg="#1e1e2f").pack()
        self.weight_entry = tk.Entry(self.city_tab, width=30)
        self.weight_entry.pack()

        ttk.Button(self.city_tab, text="Add Road",
                   command=self.add_road).pack(pady=10)

    
    def build_route_tab(self):

        tk.Label(self.route_tab, text="🚀 Shortest Path Calculation",
                 fg="white", bg="#1e1e2f", font=("Segoe UI", 14, "bold")).pack(pady=20)

        tk.Label(self.route_tab, text="Start Intersection:",
                 fg="white", bg="#1e1e2f").pack()
        self.start_entry = tk.Entry(self.route_tab, width=30)
        self.start_entry.pack()

        tk.Label(self.route_tab, text="End Intersection:",
                 fg="white", bg="#1e1e2f").pack()
        self.end_entry = tk.Entry(self.route_tab, width=30)
        self.end_entry.pack()

        ttk.Button(self.route_tab, text="Find Shortest Path",
                   command=self.find_path).pack(pady=20)

    # ================= SIGNAL TAB =================
    def build_signal_tab(self):

        tk.Label(self.signal_tab, text="🚦 Vehicle Management",
                 fg="white", bg="#1e1e2f", font=("Segoe UI", 14, "bold")).pack(pady=15)

        tk.Label(self.signal_tab, text="Vehicle ID:",
                 fg="white", bg="#1e1e2f").pack()
        self.vehicle_id = tk.Entry(self.signal_tab, width=30)
        self.vehicle_id.pack()

        tk.Label(self.signal_tab, text="Vehicle Type (Ambulance / FireTruck / Police / Car):",
                 fg="white", bg="#1e1e2f").pack()
        self.vehicle_type = tk.Entry(self.signal_tab, width=30)
        self.vehicle_type.pack()

        ttk.Button(self.signal_tab, text="Add Vehicle",
                   command=self.add_vehicle).pack(pady=10)

        ttk.Button(self.signal_tab, text="Process Traffic Signal",
                   command=self.process_signal).pack(pady=5)

        self.stats_label = tk.Label(self.signal_tab,
                                    text="Emergency Waiting: 0 | Normal Waiting: 0",
                                    fg="white", bg="#1e1e2f",
                                    font=("Segoe UI", 10, "bold"))
        self.stats_label.pack(pady=15)

    # ================= OUTPUT CONSOLE =================
    def build_output(self, root):
        tk.Label(root, text="📊 System Output Console",
                 fg="white", bg="#1e1e2f",
                 font=("Segoe UI", 12, "bold")).pack()

        self.output = tk.Text(root, height=10,
                              bg="#111122", fg="white",
                              font=("Consolas", 10))
        self.output.pack(fill="x", padx=10, pady=10)

    # ================= FUNCTIONS =================
    def add_node(self):
        node = self.node_entry.get()
        self.graph.add_node(node)
        self.output.insert(tk.END, f"✔ Intersection '{node}' added.\n")

    def add_road(self):
        try:
            weight = int(self.weight_entry.get())
            if self.graph.add_edge(self.src_entry.get(),
                                   self.dest_entry.get(), weight):
                self.output.insert(tk.END, "✔ Road successfully added.\n")
            else:
                self.output.insert(tk.END, "❌ Add intersections first.\n")
        except:
            self.output.insert(tk.END, "❌ Distance must be numeric.\n")

    def find_path(self):
        path, dist = self.graph.dijkstra(self.start_entry.get(),
                                         self.end_entry.get())
        if path:
            self.output.insert(tk.END,
                f"✔ Shortest Path: {' → '.join(path)}\nDistance: {dist}\n")
        else:
            self.output.insert(tk.END, "❌ No path found.\n")

    def add_vehicle(self):
        v = Vehicle(self.vehicle_id.get(), self.vehicle_type.get())
        msg = self.signal.add_vehicle(v)
        self.output.insert(tk.END, msg + "\n")
        self.update_stats()

    def process_signal(self):
        msg = self.signal.process()
        self.output.insert(tk.END, msg + "\n")
        self.update_stats()

    def update_stats(self):
        e, n = self.signal.stats()
        self.stats_label.config(
            text=f"Emergency Waiting: {e} | Normal Waiting: {n}"
        )


# ================= RUN =================
root = tk.Tk()
app = SmartTrafficApp(root)
root.mainloop()