package algorithms;

import java.util.*;

public class BFS {

    private int vertices;

    private LinkedList<Integer>[] adjacencyList;

    public BFS(int vertices) {

        this.vertices = vertices;

        adjacencyList =
                new LinkedList[vertices];

        for (int i = 0; i < vertices; i++) {

            adjacencyList[i] =
                    new LinkedList<>();
        }
    }

    // Add Edge
    public void addEdge(int source,
                        int destination) {

        adjacencyList[source]
                .add(destination);
    }

    // BFS Traversal
    public void bfsTraversal(int startVertex) {

        boolean[] visited =
                new boolean[vertices];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[startVertex] = true;

        queue.add(startVertex);

        while (!queue.isEmpty()) {

            int vertex = queue.poll();

            System.out.print(vertex + " ");

            for (int adjacent :
                    adjacencyList[vertex]) {

                if (!visited[adjacent]) {

                    visited[adjacent] = true;

                    queue.add(adjacent);
                }
            }
        }
    }
}