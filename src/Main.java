public class Main {
    public static void main(String[] args) {
        // Создаем объект для обходов
        Traversal traversal = new Traversal();

        // Размеры графов для экспериментов (10, 50, 100 вершин)
        int[] sizes = {10, 30, 100};

        System.out.println("=== Starting Graph Traversal Experiments ===");

        for (int size : sizes) {
            // 1. Создаем граф нужного размера
            Graph graph = new Graph();

            // Добавляем вершины
            for (int i = 0; i < size; i++) {
                graph.addVertex(new Vertex(i));
            }

            // Добавляем ребра (создаем простую связь для теста: 0-1, 1-2 и т.д.)
            for (int i = 0; i < size - 1; i++) {
                graph.addEdge(i, i + 1);
            }

            System.out.println("\n>>> Testing Graph Size: " + size + " vertices");

            // 2. Измеряем время для BFS
            long startBfs = System.nanoTime(); // Фиксируем старт
            traversal.bfs(graph, 0);           // Запуск BFS
            long endBfs = System.nanoTime();   // Фиксируем конец
            long bfsDuration = endBfs - startBfs;

            // 3. Измеряем время для DFS
            long startDfs = System.nanoTime(); // Фиксируем старт
            traversal.dfs(graph, 0);           // Запуск DFS
            long endDfs = System.nanoTime();   // Фиксируем конец
            long dfsDuration = endDfs - startDfs;

            // Вывод результатов для таблицы в README
            System.out.println("BFS Execution Time: " + bfsDuration + " ns");
            System.out.println("DFS Execution Time: " + dfsDuration + " ns");
        }

        System.out.println("\n=== Experiments Completed ===");
    }
}
