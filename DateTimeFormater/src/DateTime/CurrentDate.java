package DateTime;
import java.time.*;
import java.time.format.*;
public class CurrentDate {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("EEEE,dd-MMMM-yyyy");
		System.out.println(date.format(f));
	}

}
