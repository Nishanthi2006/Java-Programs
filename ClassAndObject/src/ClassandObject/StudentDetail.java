package ClassandObject;
class StudentInfo{
    int rollNo;
    String name;
    int marks;
    void display(){
        System.out.println("Roll No: "+rollNo);
        System.out.println("Name: "+name);
        System.out.println("Marks: "+marks);
    }
}
public class StudentDetail{
    public static void main(String[] args){
        StudentInfo s=new StudentInfo();
        s.rollNo=101;
        s.name="Nisha";
        s.marks=90;
        s.display();
    }
}
