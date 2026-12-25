package String;

public class Countpalindromestrings {

	public static void main(String[] args) {
		 String[] a={"apple","madam","banana","orange","apple","level"};
	        int count=0;
	        for(int i=0;i<a.length;i++) {
	            String rev=new StringBuilder(a[i]).reverse().toString();
	            if(a[i].equals(rev))
	                count++;
	        }
	        System.out.println("Palindrome count: " + count);
	}

}
