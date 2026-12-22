package String;
import java.util.*;
public class RemoveNonAlphabets {
	public static void main(String[] args) {
		String s="Java@123 Hello!";
		String result=s.replaceAll("[^a-zA-Z]","");
		System.out.println(result);
	}

}
