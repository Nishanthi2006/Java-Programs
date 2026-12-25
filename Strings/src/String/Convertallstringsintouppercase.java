package String;
import java.util.*;
public class Convertallstringsintouppercase {

	public static void main(String[] args) {
		        String[] a={"apple","madam","banana","orange","apple","level"};
		        for(int i=0;i<a.length;i++) {
		            a[i]=a[i].toUpperCase();
		        }
		        System.out.println(Arrays.toString(a));
	}

}
