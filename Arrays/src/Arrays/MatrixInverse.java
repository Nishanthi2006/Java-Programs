package Arrays;

public class MatrixInverse {

	public static void main(String[] args) {
		int a[][]= {{1,2},{3,4}};
		double det=(a[0][0]*a[1][1]-(a[0][1]*a[1][0]));
		if(det==0) {
			System.out.println("Inverse does not exist");
		}else {
			System.out.println("Inverse Matrix:");
			System.out.println((double)a[1][1]/det+" "+(double)-a[0][1]/det);
            System.out.println((double)-a[1][0]/det+" "+(double)a[0][0]/det);
		}
		// TODO Auto-generated method stub

	}

}
