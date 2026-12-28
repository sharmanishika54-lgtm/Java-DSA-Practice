import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        // Adding students
        students.add("Nishika");
        students.add("Rahul");
        students.add("Priya");
        students.add("Aman");
        students.add("Neha");

        // Display all students
        System.out.println("Student List: " + students);

        // Access student at index 2
        System.out.println("Student at index 2: " + students.get(2));

        // Remove a student
        students.remove("Rahul");

        // Updated list
        System.out.println("Updated List: " + students);

        // Total students
        System.out.println("Total Students: " + students.size());
    }
}
