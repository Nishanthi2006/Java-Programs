package String;
import java.util.*;
public class ValidatePassword {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Password");
		String password=sc.nextLine();
		if(password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*()_+=-]).{8,}")) {
			System.out.println("Valid ");
		}else {
			System.out.println("Invalid ");
		}
	}

}
