package String;

public class SearchforcharinsString {

	public static void main(String[] args) {
		String s="Hello";
		char ch='m';
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				found=true;
				break;
			}
		}
		if(found) {
			 System.out.println("Found");
		}else {
			 System.out.println("Not found");
		}
		// TODO Auto-generated method stub

	}

}
