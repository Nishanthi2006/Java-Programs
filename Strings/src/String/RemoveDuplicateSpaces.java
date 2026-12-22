package String;

public class RemoveDuplicateSpaces {

	public static void main(String[] args) {
		String s="Java    is   easy    to   learn";
		s=s.replaceAll("\\s+"," ");
		System.out.println(s);
		// TODO Auto-generated method stub

	}

}
