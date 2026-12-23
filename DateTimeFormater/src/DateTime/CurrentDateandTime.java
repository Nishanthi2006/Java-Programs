package DateTime;
import java.time.*;
import java.time.format.*;
public class CurrentDateandTime {
	public static void main(String[] args) {
		LocalDateTime DateTime=LocalDateTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yy h:mm:ss a");
		System.out.println(DateTime.format(f));
	}

}
