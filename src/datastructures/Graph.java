package datastructures;

import java.util.*;

public class Graph {

    // Adjacency List
    private Map<String,
            List<String>> adjacencyList;

    // Constructor
    public Graph() {

        adjacencyList =
                new HashMap<>();
    }

    // Add Course Vertex
    public void addCourse(
            String course) {

        adjacencyList.putIfAbsent(
                course,
                new ArrayList<>());
    }

    // Add Prerequisite Edge
    public void addPrerequisite(
            String prerequisite,
            String course) {

        // Add prerequisite node
        adjacencyList.putIfAbsent(
                prerequisite,
                new ArrayList<>());

        // Add course node
        adjacencyList.putIfAbsent(
                course,
                new ArrayList<>());

        // Create edge
        adjacencyList
                .get(prerequisite)
                .add(course);
    }

    // Display Graph in Console
    public void displayGraph() {

        System.out.println(
        "\n===== COURSE GRAPH =====");

        for(String course :
                adjacencyList.keySet()) {

            System.out.print(
                    course + " -> ");

            System.out.println(
                    adjacencyList.get(course));
        }
    }

    // Get Related Courses
    public List<String>
    getRelatedCourses(
            String course) {

        return adjacencyList.getOrDefault(
                course,
                new ArrayList<>());
    }

    // Get Complete Graph
    public Map<String,
            List<String>> getGraph() {

        return adjacencyList;
    }

    // Check if Course Exists
    public boolean containsCourse(
            String course) {

        return adjacencyList.containsKey(
                course);
    }

    // Remove Course
    public void removeCourse(
            String course) {

        adjacencyList.remove(course);

        for(List<String> relations :
                adjacencyList.values()) {

            relations.remove(course);
        }
    }

    // BFS Traversal
    public void bfs(
            String startCourse) {

        Set<String> visited =
                new HashSet<>();

        Queue<String> queue =
                new LinkedList<>();

        visited.add(startCourse);

        queue.add(startCourse);

        System.out.println(
        "\nBFS Traversal:");

        while(!queue.isEmpty()) {

            String course =
                    queue.poll();

            System.out.println(course);

            for(String neighbor :
                    adjacencyList.getOrDefault(
                    course,
                    new ArrayList<>())) {

                if(!visited.contains(
                        neighbor)) {

                    visited.add(neighbor);

                    queue.add(neighbor);
                }
            }
        }
    }

    // DFS Traversal
    public void dfs(
            String course,
            Set<String> visited) {

        visited.add(course);

        System.out.println(course);

        for(String neighbor :
                adjacencyList.getOrDefault(
                course,
                new ArrayList<>())) {

            if(!visited.contains(
                    neighbor)) {

                dfs(neighbor, visited);
            }
        }
    }
}