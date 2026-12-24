abstract class Shape {
    abstract void area();
}
class Rectangle extends Shape {
    int length = 10;
    int breadth = 5;
    
    @override
    void area () {
        int result = length * breadth;
        System.out.println("Area of Rectangle:" + result);
}
    }
public class Main {
public static void main(String[] args) {
    Rectangle r = new Rectangle();
    r.area();
}
}
