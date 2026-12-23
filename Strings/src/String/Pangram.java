package String;
import java.util.*;
public class Pangram {
	public static void main(String[] args) {
		//The quick brown fox jumps over the lazy dog
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter a Sentence:");
	    String s=sc.nextLine();
	    s=s.toLowerCase();
	    boolean isPangram=true;
	    for(char ch='a';ch<='z';ch++) {
	    	if(s.indexOf(ch)==-1) {
	    		isPangram=false;
	    		break;	    		
	    	}	    	
	    }
	    if(isPangram) {
            System.out.println("Pangram");
        }
        else {
            System.out.println("Not Pangram");

	}
	}
}
