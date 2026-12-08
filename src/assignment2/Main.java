
package assignment2;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        // Unweighted maze files
        String[] unweightedMazeFiles = {
            "maze_s.txt",
            "maze_m.txt",
            "maze_l.txt"
        };

        // Weighted maze files
        String[] weightedMazeFiles = {
            "maze_s_w.txt",
            "maze_m_w.txt",
            "maze_l_w.txt",
            "maze_test.txt"
        };

        // Test unweighted mazes
        for (String fileName : unweightedMazeFiles) {
            runUnweightedTests(fileName);
        }

        // Test weighted mazes
        for (String fileName : weightedMazeFiles) {
            runWeightedTest(fileName);
        }
    }

    public static void runUnweightedTests(String fileName) {

        System.out.println("\n==================================");
        System.out.println("Unweighted Maze: " + fileName);
        System.out.println("==================================");

        try {
            Maze maze = new Maze();
            maze.loadMaze(fileName);

            Graph graph = new Graph();
            graph.buildGraph(maze);

            Vertex start = graph.getVertex("0-1");

            String endName = (maze.getRows() - 1) + "-"
                    + (maze.getCols() - 2);

            Vertex end = graph.getVertex(endName);

            if (start == null || end == null) {
                System.out.println("Invalid start or end point!");
                return;
            }

            // Algorithms for unweighted maze
            MazeSolver[] solvers = {
                new DFS(),
                new BFS(),
                new ShortestPath()
            };

            String[] algorithmNames = {
                "DFS",
                "BFS",
                "Shortest Path"
            };

            for (int i = 0; i < solvers.length; i++) {

                PathResult result =
                        solvers[i].solve(graph, start, end);

                printResult(algorithmNames[i], maze, graph, result);
            }

        } catch (IOException e) {
            System.out.println("Error loading maze: " + e.getMessage());
        }
    }

    public static void runWeightedTest(String fileName) {

        System.out.println("\n==================================");
        System.out.println("Weighted Maze: " + fileName);
        System.out.println("==================================");

        try {
            Maze maze = new Maze();
            maze.loadMaze(fileName);

            Graph graph = new Graph();
            graph.buildGraph(maze);

            Vertex start = graph.getVertex("0-1");

            String endName = (maze.getRows() - 1) + "-"
                    + (maze.getCols() - 2);

            Vertex end = graph.getVertex(endName);

            if (start == null || end == null) {
                System.out.println("Invalid start or end point!");
                return;
            }

            // Cheapest Path
            MazeSolver cheapestPath = new CheapestPath();

            PathResult result =
                    cheapestPath.solve(graph, start, end);

            printCheapestResult(maze, graph, result);

        } catch (IOException e) {
            System.out.println("Error loading maze: " + e.getMessage());
        }
    }

    public static void printResult(String algorithm, Maze maze,
            Graph graph, PathResult result) {

        System.out.println("\n---------- " + algorithm + " Output ----------");

        if (result.getPath().isEmpty()) {
            System.out.println("No path found!");
        } else {
            System.out.println("Path:");

            for (int i = 0; i < result.getPath().size(); i++) {
                System.out.print(result.getPath().get(i).getName());

                if (i < result.getPath().size() - 1) {
                    System.out.print(" -> ");
                }
            }

            System.out.println();

            maze.printMazeWithPath(result.getPath(), false);

            if (algorithm.equals("Shortest Path")) {
                System.out.println("\nShortest path length: "
                        + result.getLength() + " steps");
            } else {
                System.out.println("\nPath length: "
                        + result.getLength() + " steps");
            }
        }

        System.out.println("\nGraph statistics:");
        System.out.println("|V| = " + graph.getVertexCount());
        System.out.println("|E| = " + graph.getEdgeCount());
        System.out.println("|Vvisited| = " + result.getVisitedCount());
    }

    public static void printCheapestResult(Maze maze, Graph graph,
            PathResult result) {

        System.out.println("\n---------- Cheapest Path Output ----------");

        if (result.getPath().isEmpty()) {
            System.out.println("No path found!");
        } else {
            System.out.println("Path:");

            for (Vertex vertex : result.getPath()) {
                System.out.print(vertex.getName() + " ");
            }

            System.out.println();

            maze.printMazeWithPath(result.getPath(), true);

            System.out.println("\nTotal cost: " + result.getTotalCost()
                    + " (" + result.getPath().size() + " steps)");
        }

        System.out.println("\nGraph statistics:");
        System.out.println("|V| = " + graph.getVertexCount());
        System.out.println("|E| = " + graph.getEdgeCount());
        System.out.println("|Vvisited| = " + result.getVisitedCount());
    }
}
