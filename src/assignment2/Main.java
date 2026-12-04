package assignment2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Maze maze = new Maze();

        try {

            maze.loadMaze("maze_s.txt");

            Graph graph = new Graph();
            graph.buildGraph(maze);

            maze.printMaze();

            System.out.println("\nVertex test:");
            System.out.println(graph.getVertex("1-1").getName());

            System.out.println("\nNeighbors test:");
            
            for (Vertex neighbor : graph.getNeighbors("1-1"))
            {
                System.out.println(neighbor.getName());
            }


            System.out.println("\nGraph:");
            graph.printGraph();

            List<Vertex> testPath = new ArrayList<>();

            testPath.add(graph.getVertex("1-1"));
            testPath.add(graph.getVertex("1-2"));
            testPath.add(graph.getVertex("1-3"));

            PathResult result = new PathResult(testPath, 3, 5);

            System.out.println("\nPathResult test:");
            System.out.println("Path length: " + result.getLength());
            System.out.println("Total cost: " + result.getTotalCost());
            System.out.println("Visited count: " + result.getVisitedCount());

        } 
        catch (IOException e) 
        {
            System.out.println("Error: " + e.getMessage());
        }
        
        
        
    }

    
    
    
    
    
    
    
    
}
