abstract class Shape {
    abstract void area();
}

interface Printable {
    void print();
}

class Rectangle extends Shape implements Printable {

    int length = 10;
    int breadth = 5;

    void area() {
        System.out.println("Area: " + (length * breadth));
    }

    public void print() {
        System.out.println("This is a Rectangle");
    }
}

public class Main {
    public static void main(String[] args) {

        Rectangle obj = new Rectangle();

        obj.area();
        obj.print();
    }
}
