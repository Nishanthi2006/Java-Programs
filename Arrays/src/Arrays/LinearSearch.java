package Arrays;

public class LinearSearch {

	public static void main(String[] args) {
		int[] a = {10, 20, 30, 40};
        int key = 30, index = -1;

        for(int i = 0; i < a.length; i++) {
            if(a[i] == key) {
                index = i;
                break;
            }
        }
        System.out.println("Index: " + index);
		// TODO Auto-generated method stub

	}

}
