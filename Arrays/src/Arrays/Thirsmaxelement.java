package Arrays;

public class Thirsmaxelement {

	public static void main(String[] args) {
		int arr[] = {10, 50, 20, 80, 40};

        int max = arr[0];
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for(int i = 1; i < arr.length; i++) {

            if(arr[i] > max) {
                third = second;
                second = max;
                max = arr[i];

            } else if(arr[i] > second && arr[i] != max) {
                third = second;
                second = arr[i];

            } else if(arr[i] > third && arr[i] != second && arr[i] != max) {
                third = arr[i];
            }
        }

        System.out.println(third);
		// TODO Auto-generated method stub

	}

}
