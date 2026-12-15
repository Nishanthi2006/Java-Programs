package Basic;
import java.util.*;
public class Date {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int d = sc.nextInt();
	        int m = sc.nextInt();
	        int y = sc.nextInt();
	        if (d >= 1 && d <= 31)
	            if (m >= 1 && m <= 12)
	                if (y > 0)
	                    System.out.println("Valid Date");
	                else
	                    System.out.println("Invalid Date");
	            else
	                System.out.println("Invalid Date");
	        else
	            System.out.println("Invalid Date");
	 }

}
