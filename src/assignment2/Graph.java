package assignment2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {

    private Map<String, Vertex> vertices;
    private Map<String, List<Vertex>> adjacencyList;

    public Graph() {
    	
        vertices = new HashMap<>();
        adjacencyList = new HashMap<>();
    }
    
    
    public void buildGraph(Maze maze) {
    	
    	vertices.clear();
    	adjacencyList.clear();

        for (int row = 0; row < maze.getRows(); row++)
        {
            for (int col = 0; col < maze.getCols(); col++) 
            {
                if (maze.isWalkable(row, col)) 
                {
                	char cell = maze.getCell(row, col);
                	int cost;

                	if (Character.isDigit(cell)) 
                	{
                	    cost = Character.getNumericValue(cell);
                	}
                	else 
                	{
                	    cost = 1;
                	}

                    Vertex vertex = new Vertex(row, col, cost);
                    String name = vertex.getName();

                    vertices.put(name, vertex);
                    adjacencyList.put(name, new ArrayList<>());
                }
            }
        }
        
        
        for (int row = 0; row < maze.getRows(); row++) 
        {
            for (int col = 0; col < maze.getCols(); col++) 
            {
                if (maze.isWalkable(row, col)) 
                {
                    String currentName = row + "-" + col;
                    Vertex current = vertices.get(currentName);

                    if (maze.isWalkable(row, col + 1)) 
                    {
                        String rightName = row + "-" + (col + 1);
                        Vertex right = vertices.get(rightName);

                        addEdge(current, right);
                    } 
               
                    if (maze.isWalkable(row + 1, col)) 
                    {
                        String downName = (row + 1) + "-" + col;
                        Vertex down = vertices.get(downName);

                        addEdge(current, down);
                    }
                }
            }
        }
    }
    
    
    private void addEdge(Vertex first, Vertex second) {

        adjacencyList.get(first.getName()).add(second);
        adjacencyList.get(second.getName()).add(first);
        
    }
    
    
    public void printGraph() {

        for (String name : adjacencyList.keySet()) 
        {
            System.out.print(name + " -> ");

            List<Vertex> neighbors = adjacencyList.get(name);

            for (Vertex neighbor : neighbors) 
            {
                System.out.print(neighbor.getName() + " ");
            }

            System.out.println();
        }
    }
    
    
    public Vertex getVertex(String name) {
    	
        return vertices.get(name);
    }

    
    public List<Vertex> getNeighbors(String name) {
    	
        return adjacencyList.get(name);
    }
    
    
   public int getVertexCount() {

	    return vertices.size();
	}
   
   
   public int getEdgeCount() {

	    int edgeCount = 0;

	    for (List<Vertex> neighbors : adjacencyList.values()) 
	    {
	        edgeCount += neighbors.size();
	    }

	    return edgeCount / 2;
	}

    
    
    
    
}