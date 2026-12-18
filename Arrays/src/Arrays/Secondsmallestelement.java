package Arrays;

public class Secondsmallestelement {

	public static void main(String[] args) {
		int arr[] = {10, 50, 20, 80, 40};

        int min = arr[0];
        int second =Integer.MAX_VALUE;

        for(int i = 1; i < arr.length; i++) {

            if(arr[i] < min) {
                second = min;
                min = arr[i];

            } else if(arr[i] < second && arr[i] != min) {
                second = arr[i];
            }
        }

        System.out.println(second);
		// TODO Auto-generated method stub

	}

}
