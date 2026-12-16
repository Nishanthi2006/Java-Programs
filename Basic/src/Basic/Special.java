package Basic;
import java.util.*;
public class Special {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        if((ch >= 'A' && ch <= 'Z') ||
           (ch >= 'a' && ch <= 'z') ||
           (ch >= '0' && ch <= '9'))
            System.out.println("Not a Special Symbol");
        else
            System.out.println("Special Symbol");
	}

}
