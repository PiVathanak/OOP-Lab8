package Lab8;

import java.util.Scanner;
interface gridPut{
	void insertAtRow(int rowNumber, int[] values);
	void insertAtColum(int ColmunNumber, int values[]);
	void clearAtRow(int rowNumber);
	void clearAtColumn(int columnNumber);
	void updateCell(int rowNumber, int ColumnNumber, int value);
	void displayGrid();
	void clear();
}
class Grid implements gridPut{
	int[][] grid = new int[7][7];
	
	public void init() {
		for(int i = 0; i<grid.length;i++) {
			for(int j = 0;j<grid.length;j++) {
				grid[i][j] = 0;
			}
		}
	}
	
	@Override
	public void insertAtRow(int rowNumber, int[] values) {
		// TODO Auto-generated method stub
		for(int i = 0; i < grid[rowNumber].length; i++) {
			grid[rowNumber][i] = values[i];
		}
		
	}

	@Override
	public void insertAtColum(int ColumnNumber, int[] values) {
		// TODO Auto-generated method stub
		for(int i = 0; i < grid.length; i++) {
			grid[i][ColumnNumber] = values[i];
		}
	}

	@Override
	public void clearAtRow(int rowNumber) {
		// TODO Auto-generated method stub
		for(int i = 0; i < grid[rowNumber].length; i++) {
			grid[rowNumber][i] = 0;
		}
	}

	@Override
	public void clearAtColumn(int columnNumber) {
		// TODO Auto-generated method stub
		for(int i = 0; i < grid[columnNumber].length; i++) {
			grid[i][columnNumber] = 0;
		}
	}

	@Override
	public void updateCell(int rowNumber, int ColumnNumber, int value) {
		// TODO Auto-generated method stub
				grid[rowNumber][ColumnNumber] = value;
	}

	@Override
	public void displayGrid() {
		// TODO Auto-generated method stub
		 System.out.print("    ");
	        for (int j = 0; j < grid.length; j++) {
	        	System.out.print(j + " ");
	        }   
	        System.out.println();
	        System.out.print("    ");
	        for (int j = 0; j < grid.length; j++) {
	        	 System.out.print("- ");
        }
	           
	        System.out.println();
//	        
	        for (int i = 0; i < grid.length; i++) {
	            System.out.print(i + " - ");
	            for (int j = 0; j < grid[i].length; j++) {
	                System.out.print(grid[i][j] + " ");
	            }
	            System.out.println();
	            
	        }
	        System.out.println();
	}

	@Override
	public void clear() {
		// TODO Auto-generated method stub
		 for (int i = 0; i < grid.length; i++) {
			 for (int j = 0; j < grid[i].length; j++) {
				 grid[i][j] = 0;
			 }
	               
		 }
	            
	}
	
}
public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		 Grid g = new Grid(); 
	        g.init();
		do {
			
			System.out.println(":::: The GRID ::::");
			g.displayGrid();
			System.out.println("1. Update a single Cell");
			System.out.println("2. Insert at a row");
			System.out.println("3. Insert at a column");
			System.out.println("4. Clear at a row");
			System.out.println("5. Clear at a column");
			System.out.println("6. Clear all");
			System.out.println("7. Quit");
			System.out.print("Please an Option: ");
			int choice = input.nextInt();
			if(choice == 7) {
				break;
			}
			switch(choice) {
			case 1:
				System.out.print("Enter Row number: ");
				int row = input.nextInt();
				System.out.print("Enter Column number: ");
				int column = input.nextInt();
				System.out.print("Enter Value: ");
				int value = input.nextInt();
				g.updateCell(row, column, value);
				break;
			case 2:
				int[] R = new int[6];
				System.out.print("Enter Row number: ");
				int r = input.nextInt();
				for(int i = 0 ; i<6;i++) {
					System.out.println("Enter "+ (i+1) +" Value: ");
					R[i] = input.nextInt();
				}
				g.insertAtRow(r, R);
				break;
			case 3:
				int[] col = new int[6];
				System.out.print("Enter Column number: ");
				int c = input.nextInt();
				for(int i = 0 ; i<6;i++) {
					System.out.println("Enter "+ (i+1) +" Value: ");
					col[i] = input.nextInt();
				}
				g.insertAtColum(c, col);
				break;
			case 4:
				System.out.print("Enter Row number: ");
				int RowDel= input.nextInt();
				g.clearAtRow(RowDel);
				break;
			case 5:
				System.out.print("Enter Column number: ");
				int ColDel= input.nextInt();
				g.clearAtColumn(ColDel);
				break;
			case 6:
				g.clear();
				break;
			}
		}while(true);
		
	}

}
