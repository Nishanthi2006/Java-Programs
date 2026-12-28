package ClassandObject;
class Students{
	int id;
	String name;
	int marks;
	Students(){
		id=0;
		name="Unknown";
		marks=0;		
	}
	Students(int i,String n){
		id=i;
		name=n;
		marks=0;
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
		System.out.println("Marks:"+marks);
		System.out.println();
	}
}
public class Constructoroverloading {

	public static void main(String[] args) {
		Students s1=new Students();
		Students s2=new Students(101,"Anu");
		Students s3=new Students(102,"Nisha");
		s1.display();
		s2.display();
		s3.display();
		// TODO Auto-generated method stub

	}

}
