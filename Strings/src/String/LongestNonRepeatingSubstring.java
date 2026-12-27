package String;

public class LongestNonRepeatingSubstring {

	public static void main(String[] args) {
		String s = "abcabcbb";

		int max = 0;

		for(int i=0; i<s.length(); i++) {
		    String temp = "";

		    for(int j=i; j<s.length(); j++) {
		        char ch = s.charAt(j);

		        if(temp.contains(ch+""))
		            break;

		        temp += ch;

		        if(temp.length() > max)
		            max = temp.length();
		    }
		}

		System.out.println(max);
		// TODO Auto-generated method stub

	}

}
