package Arrays;

public class MaxMin {

	public static void main(String[] args) {
		int[] a = {10, 20, 5, 40, 15};
        int max = a[0], min = a[0];

        for(int x : a) {
            if(x > max)
                max = x;
            if(x < min)
                min = x;
        }
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
		// TODO Auto-generated method stub

	}

}
