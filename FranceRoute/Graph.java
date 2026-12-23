import java.awt.*;

public class Graph<E> {
    private MyHashMap<E, MyHashMap<E, Integer>> graph;
    private int size;

    public Graph() {
        graph = new MyHashMap<>();
        size = 0;
    }

    public MyHashMap<E, MyHashMap<E, Integer>> getMap() {
        return graph;
    }

    public int size(){
        return size;
    }

    public void add(E e) {
        graph.put(e, new MyHashMap<>());
        size++;
    }

    public void addEdge(E a, E b, int weight) {
        graph.get(a).put(b, weight);
        graph.get(b).put(a, weight);
    }

    public int getWeight(E a, E b) {
        return graph.get(a).get(b);
    }

    public String toString() {
        String s = "";
        for (E key : graph.keySet().toDLList()) {
            s += key + " -> ";
            for (E values : graph.get(key).keySet().toDLList()) {
                s += values + ":" + graph.get(key).get(values).toString() + ", ";
            }
            s += "\n";
        }
        return s;
    }

    public Pair<DLList<E>, Integer> shortestPath(E start, E end) {
        MyHashMap<E, Pair<Integer, E>> table = new MyHashMap<>();
        for (E node : graph.keySet().toDLList()) {
            table.put(node, null);
        }
        MyHashSet<E> visited = new MyHashSet<>();
        MyHashSet<E> unvisited = new MyHashSet<>();
        E current = start;
        table.put(current, new Pair<Integer, E>(0, null));
        unvisited.add(current);

        while (unvisited.size() != 0) {
            visited.add(current);
            unvisited.remove(current);
            for (E adj : graph.get(current).keySet().toDLList()) {
                if (!visited.contains(adj)) {
                    unvisited.add(adj);
                    int distance = table.get(current).getKey() + graph.get(current).get(adj);
                    if (table.get(adj) == null || distance < table.get(adj).getKey()) {
                        table.put(adj, new Pair<Integer, E>(distance, current));
                    }
                }
            }

            Pair<E, Integer> smallest = new Pair<>(null, null);
            for (E node : unvisited.toDLList()) {
                if (smallest.getKey() == null || table.get(node).getKey() < smallest.getValue()) {
                    smallest = new Pair<>(node, table.get(node).getKey());
                }
            }
            current = smallest.getKey();
        }

        DLList<E> pathReversed = new DLList<>();
        E pathNode = end;
        while (pathNode != start) {
            pathReversed.add(pathNode);
            pathNode = table.get(pathNode).getValue();
        }
        pathReversed.add(start);

        DLList<E> path = new DLList<>();
        for (int i = pathReversed.size() - 1; i >= 0; i--) {
            path.add(pathReversed.get(i));
        }
        return new Pair<DLList<E>, Integer>(path, table.get(end).getKey());
    }

    public E searchByAb(E search) {
        for (E each : graph.keySet().toDLList()) {
            if (each.equals(search)) {
                return each;
            }
        }
        return null;
    }

    /*
     * public void remove(E e) {
     * DLList<E> nodes = graph.get(e).toDLList();
     * for (int i = 0; i < nodes.size(); i++) {
     * graph.get(nodes.get(i)).remove(e);
     * }
     * graph.remove(e);
     * size--;
     * }
     * 
     * public E breadthSearch(E head, E search) {
     * MyHashSet<E> visited = new MyHashSet<>();
     * DLList<E> nodesToVisit = new DLList<>();
     * nodesToVisit.add(head);
     * 
     * while (visited.size() < size) {
     * for (E e : nodesToVisit) {
     * System.out.println(e); // TODO remove
     * if (e.toString().split(":")[1].equals(search.toString().split(":")[1])) { //
     * TODO
     * return e;
     * }
     * visited.add(e);
     * }
     * 
     * MyHashSet<E> connectedNodes = new MyHashSet<>();
     * for (E e : nodesToVisit) {
     * for (E i : graph.get(e).toDLList()) {
     * if (!visited.contains(i)) {
     * connectedNodes.add(i);
     * }
     * }
     * }
     * nodesToVisit = connectedNodes.toDLList();
     * }
     * return null;
     * }
     * 
     * public E depthSearch(E head, E search) {
     * MyHashSet<E> visited = new MyHashSet<>();
     * return depthSearch(head, search, visited);
     * }
     * 
     * private E depthSearch(E current, E search, MyHashSet<E> visited) {
     * if (!visited.contains(current)) {
     * System.out.println(current); // TODO remove
     * visited.add(current);
     * if (current.toString().split(":")[1].equals(search.toString().split(":")[1]))
     * { // TODO
     * return current;
     * } else {
     * MyHashSet<E> edges = graph.get(current);
     * DLList<E> nodesToVisit = new DLList<>();
     * for (E e : edges.toDLList()) {
     * if (!visited.contains(e)) {
     * nodesToVisit.add(e);
     * }
     * }
     * 
     * for (E e : nodesToVisit) {
     * E result = depthSearch(e, search, visited);
     * if (result != null) {
     * return result;
     * }
     * }
     * }
     * }
     * return null;
     * }
     */
}