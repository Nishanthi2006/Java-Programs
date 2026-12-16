package Basic;
import java.util.*;
public class Maximum2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a > b)
            System.out.println("Maximum: " + a);
        else
            System.out.println("Maximum: " + b);
	}

}
