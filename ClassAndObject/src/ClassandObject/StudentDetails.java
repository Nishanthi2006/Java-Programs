package ClassandObject;
class Studentinfo{
	String name;
	int rollno;
	int marks;
	void display(){
		System.out.println("Name:"+name);
		System.out.println("Roll No:"+rollno);
		System.out.println("Marks:"+marks);
	}
}
public class StudentDetails {
	public static void main(String[] args) {
		Studentinfo s1=new Studentinfo();
		Studentinfo s2=new Studentinfo();
		s1.name="Arun";
		s1.rollno=101;
		s1.marks=85;
		s2.name="Nisha";
		s2.rollno=102;
		s2.marks=90;
		s1.display();
		s2.display();
	}

}
