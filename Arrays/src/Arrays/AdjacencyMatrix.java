package Arrays;

public class AdjacencyMatrix {

	public static void main(String[] args) {
		 int arr[][] = new int[3][3];

	        // Edge between 0 and 1
	        arr[0][1] = 1;
	        arr[1][0] = 1;

	        // Edge between 1 and 2
	        arr[1][2] = 1;
	        arr[2][1] = 1;

	        System.out.println("Adjacency Matrix:");

	        for(int i = 0; i < 3; i++) {
	            for(int j = 0; j < 3; j++) {
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }
		// TODO Auto-generated method stub

	}

}
