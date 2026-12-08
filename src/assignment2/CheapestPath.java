package assignment2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class CheapestPath implements MazeSolver {

    private static class EntryPQ implements Comparable<EntryPQ> {

        private Vertex vertex;
        private int cost;
        private Vertex predecessor;

        public EntryPQ(Vertex vertex, int cost, Vertex predecessor) {
            this.vertex = vertex;
            this.cost = cost;
            this.predecessor = predecessor;
            
        }

        
        public Vertex getVertex() {
        	
            return vertex;
        }

        
        public int getCost() {
        	
            return cost;
        }

        
        public Vertex getPredecessor() {
        	
            return predecessor;
        }

        
        @Override
        public int compareTo(EntryPQ other) {
        	
            return Integer.compare(this.cost, other.cost);
        }
        
       
    }

    @Override
    public PathResult solve(Graph graph, Vertex start, Vertex end) {

        boolean done = false;

        PriorityQueue<EntryPQ> priorityQueue = new PriorityQueue<>();

        Set<String> visited = new HashSet<>();
        Map<String, Vertex> predecessors = new HashMap<>();

        int totalCost = 0;
        int visitedCount = 0;

        priorityQueue.add(new EntryPQ(start, 0, null));

        
        while (!done && !priorityQueue.isEmpty()) 
        {
            EntryPQ frontEntry = priorityQueue.remove();

            Vertex frontVertex = frontEntry.getVertex();

            String frontName = frontVertex.getName();

            if (!visited.contains(frontName))
            {
                visited.add(frontName);
                visitedCount++;

                predecessors.put(frontName, frontEntry.getPredecessor());

                if (frontVertex.getName().equals(end.getName())) 
                {
                	totalCost = frontEntry.getCost() + start.getCost();
                    done = true;

                } 
                else 
                {
                    for (Vertex nextNeighbor : graph.getNeighbors(frontName))
                    {
                        if (!visited.contains(nextNeighbor.getName())) 
                        {
                            int nextCost = frontEntry.getCost() + nextNeighbor.getCost();

                            priorityQueue.add(new EntryPQ(nextNeighbor, nextCost, frontVertex));
                        }
                    }
                }
            }
            
        }

        List<Vertex> path = new ArrayList<>();

        if (done) 
        {
            Vertex current = end;

            while (current != null) 
            {
                path.add(current);
                current = predecessors.get(current.getName());
            }

            Collections.reverse(path);
        }

        return new PathResult(path, totalCost, visitedCount);
    }
    

}
