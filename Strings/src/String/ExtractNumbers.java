package String;

public class ExtractNumbers {

	public static void main(String[] args) {
		String s="I have 2 books and 15 pens";
		String result=s.replaceAll("[^0-9]"," ");
		result=result.trim().replaceAll("\\s+"," ");
		System.out.println("Numbers: "+result);
		// TODO Auto-generated method stub

	}

}
