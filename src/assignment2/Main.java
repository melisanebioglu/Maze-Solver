
package assignment2;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        String[] mazeFiles = {
            "maze_test.txt",
        };

        for (String fileName : mazeFiles) {

            System.out.println("\n==================================");
            System.out.println("Input: " + fileName);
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
                    continue;
                }

                // DFS
                DFS dfs = new DFS();
                PathResult dfsResult = dfs.solve(graph, start, end);

                printResult("DFS", maze, graph, dfsResult);

                // BFS
                BFS bfs = new BFS();
                PathResult bfsResult = bfs.solve(graph, start, end);

                printResult("BFS", maze, graph, bfsResult);

                // Shortest Path
                ShortestPath shortestPath = new ShortestPath();
                PathResult shortestResult =
                        shortestPath.solve(graph, start, end);

                printResult("Shortest Path", maze, graph, shortestResult);

            } catch (IOException e) {

                System.out.println("Error loading maze: " + e.getMessage());
            }
        }
    }


    public static void printResult(String algorithm, Maze maze, Graph graph, PathResult result) {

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
                System.out.println("\nShortest path length: " + result.getLength() + " steps");
            } else {
                System.out.println("\nPath length: " + result.getLength() + " steps");
            }
        }

        System.out.println("\nGraph statistics:");
        System.out.println("|V| = " + graph.getVertexCount());
        System.out.println("|E| = " + graph.getEdgeCount());
        System.out.println("|Vvisited| = " + result.getVisitedCount());
    }

     
    
}
