package String;

public class Countstringsendingwithaparticularcharacter {

	public static void main(String[] args) {
		String[] a={"apple","madam","banana","orange","apple","level"};
        char ch='e';
        int count=0;
        for(int i=0;i<a.length;i++) {
            if(a[i].charAt(a[i].length()-1)==ch)
                count++;
        }
        System.out.println("Count: " +count);
	}

}
