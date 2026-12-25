package String;

public class Longestandshorteststring {

	public static void main(String[] args) {
		 String[] a = {"apple","madam","banana","orange","apple","level"};
	        String max=a[0],min=a[0];
	        for(int i=1;i<a.length;i++) {
	            if(a[i].length()>max.length())
	                max=a[i];
	            if(a[i].length()<min.length())
	                min=a[i];
	        }
	        System.out.println("Longest: "+max);
	        System.out.println("Shortest: "+min);
	}

}
