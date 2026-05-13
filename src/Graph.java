import java.util.*;

public class Graph {
    private Map<Integer, List<Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(Vertex v) {
        adjacencyList.putIfAbsent(v.getId(), new ArrayList<>());
    }

    public void addEdge(int from, int to) {

        adjacencyList.putIfAbsent(from, new ArrayList<>());
        adjacencyList.putIfAbsent(to, new ArrayList<>());

        adjacencyList.get(from).add(to);

    }

    public List<Integer> getNeighbors(int id) {
        return adjacencyList.getOrDefault(id, new ArrayList<>());
    }

    public Set<Integer> getAllVertices() {
        return adjacencyList.keySet();
    }
}