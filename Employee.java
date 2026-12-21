class Employee {
    String name;
     int salary;
    Employee (String n , int s) {
        name = n;
        salary = s;
    }
    void display() {
        System.out.println(" Employee Name: " + name);
        System.out.println(" Employee Salary: " + salary);
         }
    public static void main (String[] args) {
        Employee e1 = new Employee("Nishika", 25000);

        e1.display();
    }
}
