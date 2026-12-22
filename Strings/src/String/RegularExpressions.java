package String;
import java.util.regex.*;
public class RegularExpressions {

	public static void main(String[] args) {
		String s="Hello 123";
		Pattern p=Pattern.compile("[\\d]+");//storing
		Matcher m=p.matcher(s);//searching
		if(m.find()) {
			System.out.println("Number found:"+m.group());
			
		}
		
		// TODO Auto-generated method stub

	}

}
