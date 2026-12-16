package Digit;

public class Palindrome {

	public static void main(String[] args) {
		int n=121;
		int temp=n;
		int rev=0;
		while(n>0) {
			int digit=n%10;//121%10 digit is 1
			rev=rev*10+digit;
			n=n/10;
		}
		if(temp==rev) {
			System.out.println("The number is Palindrome");
		}else {
			System.out.println("The number is Not Palindrome");
		}
		
		

	}

}
