package Basic;
import java.util.*;
public class Maximum3 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a > b && a > c)
            System.out.println("Maximum: " + a);
        else if(b > c)
            System.out.println("Maximum: " + b);
        else
            System.out.println("Maximum: " + c);
	}

}
