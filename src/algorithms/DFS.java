package algorithms;

import java.util.*;

public class DFS {

    private int vertices;

    private LinkedList<Integer>[] adjacencyList;

    public DFS(int vertices) {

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

    // DFS Utility
    void dfsUtil(int vertex,
                 boolean[] visited) {

        visited[vertex] = true;

        System.out.print(vertex + " ");

        for (int adjacent :
                adjacencyList[vertex]) {

            if (!visited[adjacent]) {

                dfsUtil(adjacent, visited);
            }
        }
    }

    // DFS Traversal
    public void dfsTraversal(int startVertex) {

        boolean[] visited =
                new boolean[vertices];

        dfsUtil(startVertex, visited);
    }
}