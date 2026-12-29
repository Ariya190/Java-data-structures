import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MyGraph<T> {
    public static class Edge<T> {
        public final T destination;
        public final double weight;

        public Edge(T destination, double weight) {
            if (weight < 0) {
                throw new IllegalArgumentException("Edge weights must be non-negative for Dijkstra");
            }
            this.destination = destination;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return destination + "(" + weight + "ms)";
        }
    }
    private static class NodeDistance<T> implements Comparable<NodeDistance<T>> {
        final T vertex;
        final double distance;

        NodeDistance(T vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(NodeDistance<T> other) {
            return Double.compare(this.distance, other.distance);
        }
    }
    public static class ShortestPathResult<T> {
        public final MyArrayList<T> path;
        public final double totalLatency;

        public ShortestPathResult(MyArrayList<T> path, double totalLatency) {
            this.path = path;
            this.totalLatency = totalLatency;
        }
    }
    private final MyHashTable<T, MyArrayList<Edge<T>>> adjacencyList;
    private final Set<T> vertices;
    private final boolean directed;

    public MyGraph(boolean directed) {
        this.adjacencyList = new MyHashTable<>();
        this.vertices = new HashSet<>();
        this.directed = directed;
    }
    public void addVertex(T vertex) {
        if (!vertices.contains(vertex)) {
            vertices.add(vertex);
            adjacencyList.put(vertex, new MyArrayList<>());
        }
    }
    public void addEdge(T source, T destination, double weight) {
        addVertex(source);
        addVertex(destination);

        adjacencyList.get(source).add(new Edge<>(destination, weight));
        if (!directed) {
            adjacencyList.get(destination).add(new Edge<>(source, weight));
        }
    }
    public MyArrayList<T> bfs(T start) {
        MyArrayList<T> visitedOrder = new MyArrayList<>();
        if (!vertices.contains(start)) return visitedOrder;

        Set<T> visited = new HashSet<>();
        MyQueue<T> queue = new MyQueue<>();

        visited.add(start);
        queue.enqueue(start);

        while (!queue.isEmpty()) {
            T current = queue.dequeue();
            visitedOrder.add(current);

            MyArrayList<Edge<T>> neighbors = adjacencyList.get(current);
            for (int i = 0; i < neighbors.size(); i++) {
                T nextVertex = neighbors.get(i).destination;
                if (!visited.contains(nextVertex)) {
                    visited.add(nextVertex);
                    queue.enqueue(nextVertex);
                }
            }
        }
        return visitedOrder;
    }
    public MyArrayList<T> dfs(T start) {
        MyArrayList<T> visitedOrder = new MyArrayList<>();
        if (!vertices.contains(start)) return visitedOrder;

        Set<T> visited = new HashSet<>();
        MyStack<T> stack = new MyStack<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            T current = stack.pop();
            if (!visited.contains(current)) {
                visited.add(current);
                visitedOrder.add(current);

                MyArrayList<Edge<T>> neighbors = adjacencyList.get(current);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    T nextVertex = neighbors.get(i).destination;
                    if (!visited.contains(nextVertex)) {
                        stack.push(nextVertex);
                    }
                }
            }
        }
        return visitedOrder;
    }
    public ShortestPathResult<T> dijkstra(T source, T target) {
        if (!vertices.contains(source) || !vertices.contains(target)) {
            return new ShortestPathResult<>(new MyArrayList<>(), Double.POSITIVE_INFINITY);
        }

        Map<T, Double> distances = new HashMap<>();
        Map<T, T> previous = new HashMap<>();
        Set<T> settled = new HashSet<>();

        for (T v : vertices) {
            distances.put(v, Double.POSITIVE_INFINITY);
        }
        distances.put(source, 0.0);

        MyMinHeap<NodeDistance<T>> minHeap = new MyMinHeap<>();
        minHeap.insert(new NodeDistance<>(source, 0.0));

        while (!minHeap.isEmpty()) {
            NodeDistance<T> current = minHeap.extractMin();
            T u = current.vertex;

            if (settled.contains(u)) {
                continue;
            }
            settled.add(u);

            if (u.equals(target)) {
                break;
            }

            MyArrayList<Edge<T>> neighbors = adjacencyList.get(u);
            for (int i = 0; i < neighbors.size(); i++) {
                Edge<T> edge = neighbors.get(i);
                T v = edge.destination;

                if (!settled.contains(v)) {
                    double newDist = distances.get(u) + edge.weight;
                    if (newDist < distances.get(v)) {
                        distances.put(v, newDist);
                        previous.put(v, u);
                        minHeap.insert(new NodeDistance<>(v, newDist));
                    }
                }
            }
        }
        double finalDistance = distances.get(target);
        if (Double.isInfinite(finalDistance)) {
            return new ShortestPathResult<>(new MyArrayList<>(), Double.POSITIVE_INFINITY);
        }

        MyStack<T> reversePath = new MyStack<>();
        T step = target;
        while (step != null) {
            reversePath.push(step);
            step = previous.get(step);
        }

        MyArrayList<T> shortestPath = new MyArrayList<>();
        while (!reversePath.isEmpty()) {
            shortestPath.add(reversePath.pop());
        }

        return new ShortestPathResult<>(shortestPath, finalDistance);
    }

    public Set<T> getVertices() {
        return Collections.unmodifiableSet(vertices);
    }
}