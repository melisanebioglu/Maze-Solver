package assignment2;

public class Vertex {
	
	private int row;
	private int col;
	private int cost;
	
	
	public Vertex(int row, int col, int cost) {
		
	    this.row = row;
	    this.col = col;
	    this.cost = cost;
	}
	
	
	public int getRow() {
		
	    return row;
	}
	

	public int getCol() {
		
	    return col;
	}
	

	public int getCost() {
		
	    return cost;
	}
	
	
	public String getName() {
		
	    return row + "-" + col;
	}
	
	
	
	

}
