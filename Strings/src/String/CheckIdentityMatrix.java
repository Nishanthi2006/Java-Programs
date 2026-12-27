package String;
import java.util.*;
public class CheckIdentityMatrix {

	public static void main(String[] args) {
		int a[][] = {
			    {1, 2, 3},
			    {4, 5, 6},
			    {7, 8, 9}
			};

		int n = 3;
		int flag =1;

		for(int i=0;i<n;i++) {
		    for(int j=0;j<n;j++) {
		        if(i==j && a[i][j] != 1 || i != j && a[i][j] != 0)
		            flag = 0;
		    }
		}

		if(flag == 1)
		    System.out.println("Identity Matrix");
		else
		    System.out.println("Not Identity Matrix");
		// TODO Auto-generated method stub

	}

}
