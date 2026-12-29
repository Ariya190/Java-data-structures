public class Main {
    public static void main(String[] args) {
        MyGraph<String> network = new MyGraph<>(false);

        network.addEdge("Tehran-Core", "Istanbul-Edge", 25.0);
        network.addEdge("Tehran-Core", "Frankfurt-Hub", 95.0);
        network.addEdge("Istanbul-Edge", "Vienna-Node", 28.0);
        network.addEdge("Istanbul-Edge", "Frankfurt-Hub", 50.0);
        network.addEdge("Vienna-Node", "Frankfurt-Hub", 15.0);
        network.addEdge("Frankfurt-Hub", "Beijing-Gateway", 110.0);
        network.addEdge("Vienna-Node", "Beijing-Gateway", 140.0);

        System.out.println("=== 1. Network Topology Traversals ===");
        System.out.println("BFS from Tehran-Core: " + network.bfs("Tehran-Core"));
        System.out.println("DFS from Tehran-Core: " + network.dfs("Tehran-Core"));

        System.out.println("\n=== 2. Dijkstra Minimum-Latency Routing ===");
        MyGraph.ShortestPathResult<String> route = network.dijkstra("Tehran-Core", "Beijing-Gateway");
        System.out.println("Optimal Path: " + route.path);
        System.out.printf("Total End-to-End Latency: %.1f ms%n", route.totalLatency);
    }
}