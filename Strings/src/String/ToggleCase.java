package String;
import java.util.*;
public class ToggleCase {

	public static void main(String[] args) {
		String s="Hello Java";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(Character.isUpperCase(ch)) {
				System.out.print(Character.toLowerCase(ch));
			}else if(Character.isLowerCase(ch)) {
				System.out.print(Character.toUpperCase(ch));
			}else {
				System.out.print(ch);
			}
		}
		// TODO Auto-generated method stub

	}

}
