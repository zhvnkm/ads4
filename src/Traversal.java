import java.util.*;

public class Traversal {
    public void bfs(Graph graph, int startId) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(startId);
        queue.add(startId);

        System.out.print("BFS Order: ");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbor : graph.getNeighbors(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public void dfs(Graph graph, int startId) {
        Set<Integer> visited = new HashSet<>();
        System.out.print("DFS Order: ");
        dfsHelper(graph, startId, visited);
        System.out.println();
    }

    private void dfsHelper(Graph graph, int current, Set<Integer> visited) {
        visited.add(current);
        System.out.print(current + " ");

        for (int neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(graph, neighbor, visited);
            }
        }
    }
}
