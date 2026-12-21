package String;

public class Stringimmutable {

	public static void main(String[] args) {
		//String s="Programming";
		//s=s.concat("World");
		//System.out.println(s.length());
		//System.out.println(s.charAt(0));
		//System.out.println(s.substring(3));
		//System.out.println(s.substring(0,7));
		//System.out.println(s.indexOf("z"));
		String s="Java,Python,C,SQL";
		String arr[]=s.split(",");
		for(int i=0;i<arr.length;i++) {
			 System.out.println(arr[i]);
		}
	}

}
