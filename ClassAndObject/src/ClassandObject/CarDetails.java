package ClassandObject;
class Car {
    String color="Red";
    int speed=0;
    void accelerate() {
        speed=speed+20;
    }
    void brake() {
        speed=speed-10;
    }
    void display() {
        System.out.println("Color: " + color);
        System.out.println("Speed: " + speed);
    }
}
public class CarDetails {
    public static void main(String[] args) {
        Car c=new Car();
        c.accelerate();
        c.display();
        c.brake();
        c.display();
    }
}