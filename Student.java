class Student {
    String name;
     int age;
    
    Student() {
        name = "Nishika";
            age = 19;
    }
      Student(String n , int a) {
        name = n;
        age = a;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
         }
    public static void main (String[] args) {
        Student s1 = new Student();
         Student s2 = new Student("Rahul", 20);

        s1.display();
         System.out.println();
        s2.display();
    }
}
