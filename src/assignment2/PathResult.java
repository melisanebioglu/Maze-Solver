package assignment2;

import java.util.List;

public class PathResult {

    private List<Vertex> path;
    private int totalCost;
    private int visitedCount;

    public PathResult(List<Vertex> path, int totalCost, int visitedCount) {
    	
        this.path = path;
        this.totalCost = totalCost;
        this.visitedCount = visitedCount;        
    }
    

    public List<Vertex> getPath() {
    	
        return path;
    }

    
    public int getLength() {
    	
        if (path.isEmpty()) 
        {
            return 0;
        }

        return path.size() - 1;
    }
    

    public int getTotalCost() {
    	
        return totalCost;
    }

    
    public int getVisitedCount() {
    	
        return visitedCount;
    }
    
    
    
}
