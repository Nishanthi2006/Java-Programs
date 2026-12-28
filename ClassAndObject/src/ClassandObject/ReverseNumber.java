package ClassandObject;

public class ReverseNumber {

    static int reverseNumber(int n) {
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }

        return rev;
    }

    public static void main(String[] args) {
        int result = reverseNumber(1234);
        System.out.println(result);
    }
}
