public class Experiment {
    public static void run() {
        int[] sizes = {10, 50, 100};
        Traversal traversal = new Traversal();

        for (int size : sizes) {
            Graph graph = new Graph();
            // Генерация графа (например, линейного для простоты теста)
            for (int i = 0; i < size; i++) {
                graph.addVertex(new Vertex(i));
                if (i > 0) graph.addEdge(i - 1, i);
            }

            System.out.println("\n--- Testing Graph Size: " + size + " ---");

            long startBfs = System.nanoTime();
            traversal.bfs(graph, 0);
            long endBfs = System.nanoTime();

            long startDfs = System.nanoTime();
            traversal.dfs(graph, 0);
            long endDfs = System.nanoTime();

            System.out.println("BFS Time: " + (endBfs - startBfs) + " ns");
            System.out.println("DFS Time: " + (endDfs - startDfs) + " ns");
        }
    }

    public static void main(String[] args) {
        run();
    }
}
