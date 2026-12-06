package assignment2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class BFS implements MazeSolver {

    @Override
    public PathResult solve(Graph graph, Vertex start, Vertex end) {

        Queue<Vertex> queue = new LinkedList<>();

        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();

        queue.add(start);
        visited.add(start.getName());

        boolean found = false;

        while (!queue.isEmpty()) 
        {
            Vertex current = queue.poll();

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

                    queue.add(neighbor);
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
