package ClassandObject;
class Cls{
	int id;
	String name;
}
public class ObjectIdentity {

	public static void main(String[] args) {
		Cls s1=new Cls();
		Cls s2=new Cls();
		s1.id=101;
		s2.name="Nisha";
		s2.id=101;
		s2.name="Nisha";
		System.out.println(s1==s2);
		// TODO Auto-generated method stub

	}

}
