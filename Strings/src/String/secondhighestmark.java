package String;

public class secondhighestmark {

	public static void main(String[] args) {
		int[] a={85,32,90,45,76,25,60,95};
		int max=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++) {
        	if(a[i]>max) {
        		second=max;
        		max=a[i];
        	}else if(a[i]>second&&a[i]!=max) {
        		second=a[i];
        	}
        }
        System.out.println("Second Highest: "+second);
	}

}
