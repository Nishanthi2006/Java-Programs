package ClassandObject;

class ParameterizedStudent {

    int id;
    String name;

    ParameterizedStudent(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class ParameterizedConstructor {

    public static void main(String[] args) {

        ParameterizedStudent s1 = new ParameterizedStudent(101, "Arun");
        ParameterizedStudent s2 = new ParameterizedStudent(102, "Nisha");
        ParameterizedStudent s3 = new ParameterizedStudent(103, "Priya");

        s1.display();
        s2.display();
        s3.display();
    }
}
