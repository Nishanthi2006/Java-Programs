package Basic;
import java.util.*;
public class Triangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = a + b;
        int e = b + c;
        int f = a + c;
        if(d > c && e > a && f > b)
            System.out.println("Triangle is possible");
        else
            System.out.println("Triangle is not possible");
	}

}
