package String;

public class WildcardMatch {

	public static void main(String[] args) {
		String s="hello";
        String pattern = "h*o";
        String regex = pattern.replace("*", ".*")
                              .replace("?", ".");
        if(s.matches(regex)) {
            System.out.println("Strings Match");
        }
        else {
            System.out.println("Strings Do Not Match");
        }
    }
		

}


