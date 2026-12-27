public class EncapsulationDemo {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setName("Nishika");
        s1.setMarks(85);

        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Marks: " + s1.getMarks());
    }
}
class Student {

    private String name;
    private int marks;

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }
}
