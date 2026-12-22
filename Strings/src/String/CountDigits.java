package String;
import java.util.*;
public class CountDigits {

	public static void main(String[] args) {
		String s="Nishanthi2006";
		int count=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)>='0' && s.charAt(i)<='9') {
				count++;
			}
			
		}
		System.out.println("Number of digits: "+count);
	}

}
