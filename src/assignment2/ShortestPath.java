package assignment2;

import java.util.*;

public class ShortestPath implements MazeSolver {

    @Override
    public PathResult solve(Graph graph, Vertex start, Vertex end) {

        Queue<Vertex> vertexQueue = new LinkedList<>();

        Set<String> visited = new HashSet<>();

        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        String startName = start.getName();
        String endName = end.getName();

        visited.add(startName);

        distance.put(startName, 0);

        vertexQueue.add(start);

        boolean done = startName.equals(endName);

        while (!done && !vertexQueue.isEmpty())
        {
            Vertex frontVertex = vertexQueue.poll();

            for (Vertex nextNeighbor : graph.getNeighbors(frontVertex.getName())) 
            {
                String nextName = nextNeighbor.getName();

                if (!visited.contains(nextName)) 
                {
                    visited.add(nextName);

                    distance.put(nextName, distance.get(frontVertex.getName()) + 1);

                    parent.put(nextName, frontVertex.getName());

                    vertexQueue.add(nextNeighbor);

                    if (nextName.equals(endName)) 
                    {
                        done = true;
                        break;
                    }
                }
            }
        }

        if (!distance.containsKey(endName))
        {
            return new PathResult(new ArrayList<>(), 0, visited.size());
        }

        List<Vertex> path = new ArrayList<>();

        String current = endName;

        while (current != null)
        {
            path.add(graph.getVertex(current));

            if (current.equals(startName)) 
            {
                break;
            }

            current = parent.get(current);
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
