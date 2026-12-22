package String;
import java.util.regex.*;
public class RemoveSpecialChar {

	public static void main(String[] args) {
		String s="Hello!@#$%123";
		String result=s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(result);
	}

}

