
abstract class Employee {

    final int empId = 101;
    final String name = "Rahamath";

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }

    public static void main(String[] args) {

        Employee e = new Employee() {

            double calculateSalary() {
                return 35000;
            }
        };

        e.display();
    }
}
