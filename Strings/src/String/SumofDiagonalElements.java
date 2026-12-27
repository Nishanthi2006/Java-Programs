package String;

public class SumofDiagonalElements {

	public static void main(String[] args) {
		int a[][] = {
			    {1, 2, 3},
			    {4, 5, 6},
			    {7, 8, 9}
			};

			int n = 3;
			int sum = 0;

			for(int i=0; i<n; i++) {
			    sum = sum + a[i][i];
			}

			System.out.println(sum);
		// TODO Auto-generated method stub

	}

}
