package ClassandObject;
public class PalindromeNumber {
    static boolean isPalindrome(int n) {
        int original=n;
        int rev=0;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        if(original==rev){
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        if (isPalindrome(121)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}