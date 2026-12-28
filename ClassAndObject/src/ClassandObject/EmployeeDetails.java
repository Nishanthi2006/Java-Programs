package ClassandObject;
class Employee{
	int id;
	String name;
	double salary;
	Employee(int i,String n,double s){
		id=1;
		name=n;
		salary=s;
	}
	void display() {
		System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
	}
}
public class EmployeeDetails {

	public static void main(String[] args) {
		Employee e1 = new Employee(101, "Arun", 25000);
        Employee e2 = new Employee(102, "Nisha", 30000);
        e1.display();
        e2.display();
		// TODO Auto-generated method stub

	}

}
