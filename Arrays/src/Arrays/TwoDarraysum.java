package Arrays;
import java.util.*;
public class TwoDarraysum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[2][2];
		int sum=0;
		System.out.println("Enter elements:");
		for(int i=0;i<2;i++) {
            for(int j=0;j<2;j++) {
                arr[i][j]=sc.nextInt();
                sum=sum+arr[i][j];
            }
        }
        System.out.println("Array elements:");
        for(int i=0;i<2;i++) {
            for(int j=0;j<2;j++) {
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }

        System.out.println("Sum = " + sum);
	}

}
