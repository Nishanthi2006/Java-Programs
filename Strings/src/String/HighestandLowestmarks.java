package String;

public class HighestandLowestmarks {

	public static void main(String[] args) {
		int[] a={85,32,90,45,76,25,60,95};
        int max=a[0];
        int min=a[0];
        for(int i=1;i<a.length;i++) {
            if(a[i]>max) {
                max=a[i];
            }
            if(a[i]<min) {
                min=a[i];
            }
        }

        System.out.println("Highest: "+max);
        System.out.println("Lowest: "+min);
	}

}
