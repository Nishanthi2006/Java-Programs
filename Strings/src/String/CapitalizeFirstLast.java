package String;
import java.util.*;
public class CapitalizeFirstLast {
	public static void main(String[] args) {
		String s="hello java world";
		String words[]=s.split(" ");
		for(int i=0;i<words.length;i++) {
			String word=words[i];
			if(word.length()==1) {
				words[i]=word.toUpperCase();
			}else {
				 char first=Character.toUpperCase(word.charAt(0));
	             char last=Character.toUpperCase(word.charAt(word.length()-1));
	             words[i]=first+word.substring(1,word.length()-1)+last;
			}
		}
		 System.out.println(String.join(" ", words));

	}

}
