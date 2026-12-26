package String;

public class Countstudentswhoscored {

	public static void main(String[] args) {
		int[] a={85,32,90,45,76,25,60,95};
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>50) {
				count++;
			}
		}
		System.out.println("Count: "+count);

	}

}
