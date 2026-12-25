package String;
import java.util.*;
public class Countstringsstartingwithvowels {

	public static void main(String[] args) {
		String[] a= {"apple", "madam", "banana", "orange", "apple", "level"};
		int count = 0;
		
		for(int i=0;i<a.length;i++) {
			char ch=Character.toLowerCase(a[i].charAt(0));
			if("aeiou".indexOf(ch) != -1) {
				count++;
			}
		}
		System.out.println("Count:" +count);
	}

}
