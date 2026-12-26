package String;

public class Countstudentswhofailed {

	public static void main(String[] args) {
		int[] a={85,32,90,45,76,25,60,95};
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]<35) {
				count++;
			}
		System.out.println("Failed: "+count);
		}
	}

}
