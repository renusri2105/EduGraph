package algorithms;

import java.util.*;

public class Dijkstra {

    static class Node {

        int vertex;
        int weight;

        Node(int vertex, int weight) {
            this.vertex = vertex;
            this.weight = weight;
        }
    }

    public void shortestPath(List<List<Node>> graph,
                             int source) {

        PriorityQueue<Node> pq =
                new PriorityQueue<>(
                        Comparator.comparingInt(a -> a.weight));

        int[] distance = new int[graph.size()];

        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[source] = 0;

        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Node neighbor :
                    graph.get(current.vertex)) {

                int newDist =
                        distance[current.vertex]
                                + neighbor.weight;

                if (newDist <
                        distance[neighbor.vertex]) {

                    distance[neighbor.vertex] = newDist;

                    pq.add(new Node(
                            neighbor.vertex,
                            newDist));
                }
            }
        }

        System.out.println("Shortest Paths:");

        for (int i = 0; i < distance.length; i++) {

            System.out.println(
                    "Node " + i +
                            " -> " + distance[i]);
        }
    }
}