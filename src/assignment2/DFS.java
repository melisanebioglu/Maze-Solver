package assignment2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public class DFS implements MazeSolver {

    @Override
    public PathResult solve(Graph graph, Vertex start, Vertex end) {

        Stack<Vertex> stack = new Stack<>();

        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();

        stack.push(start);
        visited.add(start.getName());

        boolean found = false;

        while (!stack.isEmpty()) 
        {
            Vertex current = stack.pop();
         
            if (current.getName().equals(end.getName())) 
            {
                found = true;
                break;
            }

            for (Vertex neighbor : graph.getNeighbors(current.getName())) 
            {
                if (!visited.contains(neighbor.getName())) 
                {
                    visited.add(neighbor.getName());
                    parent.put(neighbor.getName(), current.getName());

                    stack.push(neighbor);
                }
            }
        }

        if (!found) 
        {
            return new PathResult(new ArrayList<>(), 0, visited.size());
        }

        List<Vertex> path = new ArrayList<>();

        String currentName = end.getName();

        while (currentName != null)
        {
            path.add(graph.getVertex(currentName));

            if (currentName.equals(start.getName()))
            {
                break;
            }

            currentName = parent.get(currentName);
        }

        Collections.reverse(path);

        int totalCost = 0;

        for (Vertex vertex : path) 
        {
            totalCost += vertex.getCost();
        }

        return new PathResult(path, totalCost, visited.size());
    }
    
    
    
    
}
