package String;
import java.util.*;
public class Replacevowel {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String:");
		String s=sc.nextLine();
		s=s.replaceAll("[aeiouAEIOU]", "\\$");
		System.out.println("After Replace: "+s);
		// TODO Auto-generated method stub

	}

}
