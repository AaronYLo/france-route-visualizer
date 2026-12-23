# france-route-visualizer

An interactive Java desktop app that finds the shortest path between 20 locations on a weighted graph of France, created and completed in March 2025.  Enter two location abbreviations and select **Show Path** to highlight the route on the map and see the distance of each leg and the total distance.

![Demo of the France Route Visualizer](FranceRoute.gif)

## How it works

- [`Graph.java`](Graph.java) represents the weighted graph and implements Dijkstra’s shortest-path algorithm.
- [`Location.java`](Location.java) represents the points displayed on the map. [`MyHashMap.java`](MyHashMap.java) stores and looks up the `Location` objects used by the map.
- [`DLList.java`](DLList.java) and [`DLListNode.java`](DLListNode.java) implement my own doubly linked list.
- [`Screen.java`](Screen.java) draws the map, handles user input, and highlights the computed route.

## Run locally

Install a Java Development Kit (JDK), then run these commands from the repository root:

```bash
javac *.java
java Runner
```

Try `PAR` and `CAN` for the Paris-to-Cannes example shown in the demo. The route uses the connections and distances defined in the project’s graph.
