import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;

/** Unweighted graph traversal, shortest paths, and directed topological sorting. */
public final class GraphAlgorithms {
    private GraphAlgorithms() { }

    /** Breadth-first traversal of an undirected graph, starting from start. */
    public static List<Integer> breadthFirstTraversal(int vertices, int[][] edges, int start) {
        List<List<Integer>> graph = buildGraph(vertices, edges, false);
        checkVertex(start, vertices);
        boolean[] visited = new boolean[vertices];
        List<Integer> order = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            order.add(vertex);
            for (int neighbor : graph.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        return order;
    }

    /** Depth-first traversal of an undirected graph, starting from start. */
    public static List<Integer> depthFirstTraversal(int vertices, int[][] edges, int start) {
        List<List<Integer>> graph = buildGraph(vertices, edges, false);
        checkVertex(start, vertices);
        boolean[] visited = new boolean[vertices];
        List<Integer> order = new ArrayList<>();
        dfs(start, graph, visited, order);
        return order;
    }

    /** Shortest edge distance from start; unreachable vertices are -1. */
    public static int[] shortestUnweightedDistances(int vertices, int[][] edges, int start) {
        List<List<Integer>> graph = buildGraph(vertices, edges, false);
        checkVertex(start, vertices);
        int[] distance = new int[vertices];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        distance[start] = 0;
        queue.add(start);
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            for (int neighbor : graph.get(vertex)) {
                if (distance[neighbor] == -1) {
                    distance[neighbor] = distance[vertex] + 1;
                    queue.add(neighbor);
                }
            }
        }
        return distance;
    }

    /**
     * Dijkstra distances for a directed weighted graph. Each edge is {from,to,weight};
     * weights must be non-negative. Unreachable vertices receive Long.MAX_VALUE.
     */
    public static long[] dijkstra(int vertices, int[][] weightedEdges, int start) {
        if (vertices < 0) throw new IllegalArgumentException("Vertex count must be non-negative");
        checkVertex(start, vertices);
        List<List<WeightedEdge>> graph = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());
        if (weightedEdges == null) throw new IllegalArgumentException("Edges must not be null");
        for (int[] edge : weightedEdges) {
            if (edge == null || edge.length != 3) throw new IllegalArgumentException("Weighted edges need three values");
            checkVertex(edge[0], vertices);
            checkVertex(edge[1], vertices);
            if (edge[2] < 0) throw new IllegalArgumentException("Dijkstra does not allow negative weights");
            graph.get(edge[0]).add(new WeightedEdge(edge[1], edge[2]));
        }
        long[] distance = new long[vertices];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[start] = 0L;
        PriorityQueue<State> queue = new PriorityQueue<>((a, b) -> Long.compare(a.distance, b.distance));
        queue.offer(new State(start, 0L));
        while (!queue.isEmpty()) {
            State state = queue.poll();
            if (state.distance != distance[state.vertex]) continue;
            for (WeightedEdge edge : graph.get(state.vertex)) {
                long candidate = Math.addExact(state.distance, edge.weight);
                if (candidate < distance[edge.to]) {
                    distance[edge.to] = candidate;
                    queue.offer(new State(edge.to, candidate));
                }
            }
        }
        return distance;
    }

    /** Topological order of a directed graph; returns an empty list when a cycle exists. */
    public static List<Integer> topologicalSort(int vertices, int[][] directedEdges) {
        List<List<Integer>> graph = buildGraph(vertices, directedEdges, true);
        int[] indegree = new int[vertices];
        for (List<Integer> neighbors : graph) for (int neighbor : neighbors) indegree[neighbor]++;
        Deque<Integer> queue = new ArrayDeque<>();
        for (int vertex = 0; vertex < vertices; vertex++) if (indegree[vertex] == 0) queue.add(vertex);
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            order.add(vertex);
            for (int neighbor : graph.get(vertex)) if (--indegree[neighbor] == 0) queue.add(neighbor);
        }
        return order.size() == vertices ? order : List.of();
    }

    private static List<List<Integer>> buildGraph(int vertices, int[][] edges, boolean directed) {
        if (vertices < 0) throw new IllegalArgumentException("Vertex count must be non-negative");
        if (edges == null) throw new IllegalArgumentException("Edges must not be null");
        List<List<Integer>> graph = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) throw new IllegalArgumentException("Edges need two vertices");
            checkVertex(edge[0], vertices);
            checkVertex(edge[1], vertices);
            graph.get(edge[0]).add(edge[1]);
            if (!directed) graph.get(edge[1]).add(edge[0]);
        }
        return graph;
    }

    private static void dfs(int vertex, List<List<Integer>> graph, boolean[] visited, List<Integer> order) {
        visited[vertex] = true;
        order.add(vertex);
        for (int neighbor : graph.get(vertex)) if (!visited[neighbor]) dfs(neighbor, graph, visited, order);
    }

    private static void checkVertex(int vertex, int vertices) {
        if (vertex < 0 || vertex >= vertices) throw new IllegalArgumentException("Vertex is out of range");
    }

    private record WeightedEdge(int to, long weight) { }
    private record State(int vertex, long distance) { }
}