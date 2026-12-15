package Basic;
import java.util.*;
public class Time {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        int h = sc.nextInt();
	        int m = sc.nextInt();
	        if(h >= 0 && h <= 23)
	            if(m >= 0 && m <= 59)
	                System.out.println("Valid Time");
	            else
	                System.out.println("Invalid Time");
	        else
	            System.out.println("Invalid Time");
	}

}
