package Arrays;

public class Minelementinarray {
	public static void main(String[] args) {
		int arr[]= {10,50,20,80,40};
		int min=arr[0];
		for(int i=1; i<arr.length; i++) {
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		System.out.println(min);
		
	}

}
