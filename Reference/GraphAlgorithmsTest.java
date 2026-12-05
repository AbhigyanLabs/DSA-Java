import java.util.Arrays;
import java.util.List;

public final class GraphAlgorithmsTest {
    public static void main(String[] args) {
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 4}};
        check(GraphAlgorithms.breadthFirstTraversal(6, edges, 0).equals(List.of(0, 1, 2, 3, 4)), "BFS order");
        check(GraphAlgorithms.depthFirstTraversal(6, edges, 0).equals(List.of(0, 1, 3, 2, 4)), "DFS order");
        check(Arrays.equals(new int[]{0, 1, 1, 2, 2, -1}, GraphAlgorithms.shortestUnweightedDistances(6, edges, 0)), "unweighted distances");
        int[][] weighted = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}, {2, 3, 5}};
        check(Arrays.equals(new long[]{0, 3, 1, 4, Long.MAX_VALUE}, GraphAlgorithms.dijkstra(5, weighted, 0)), "Dijkstra distances");
        List<Integer> topological = GraphAlgorithms.topologicalSort(4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}});
        check(topological.size() == 4 && topological.indexOf(0) < topological.indexOf(1)
            && topological.indexOf(1) < topological.indexOf(3), "topological ordering");
        check(GraphAlgorithms.topologicalSort(2, new int[][]{{0, 1}, {1, 0}}).isEmpty(), "cycle detection");
        System.out.println("All GraphAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}