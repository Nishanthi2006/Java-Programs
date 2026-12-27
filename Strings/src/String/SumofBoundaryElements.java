package String;

public class SumofBoundaryElements {

	public static void main(String[] args) {
		int a[][] = {
			    {1, 2, 3},
			    {4, 5, 6},
			    {7, 8, 9}
			};

		int n = 3;
		int sum = 0;

			for(int i=0; i<n; i++) {
			    for(int j=0; j<n; j++) {
			        if(i==0 || j==0 || i==n-1 || j==n-1)
			            sum += a[i][j];
			    }
			}

			System.out.println(sum);
		// TODO Auto-generated method stub

	}

}
