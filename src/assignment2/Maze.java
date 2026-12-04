package assignment2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Maze {
	
	private char[][] maze;
	private int rows;
	private int cols;
	
	
	public void loadMaze(String fileName) throws IOException {

	    List<String> lines = Files.readAllLines(Path.of(fileName));

	    rows = lines.size();
	    cols = lines.get(0).length();

	    maze = new char[rows][cols];

	    for (int i = 0; i < rows; i++) 
	    {
	        if (lines.get(i).length() != cols)
	        {
	            throw new IOException("Invalid maze format!");
	        }
	        maze[i] = lines.get(i).toCharArray();
	    }
	    
	}
	
	
	public void printMaze() {

	    for (int i = 0; i < rows; i++)
	    {
	        for (int j = 0; j < cols; j++)
	        {
	            System.out.print(maze[i][j]);
	        }
	        
	        System.out.println();
	    }
	}
	
	
	public int getRows() {
		
	    return rows;
	}

	
	public int getCols() {
		
	    return cols;
	}

	
	public char getCell(int row, int col) {
		
	    return maze[row][col];
	}
	
	
	public boolean isWalkable(int row, int col) {

	    if (row < 0 || row >= rows || col < 0 || col >= cols) 
	    {
	        return false;
	    }

	    return maze[row][col] != '#';
	}
	
	

	
	
	
}
