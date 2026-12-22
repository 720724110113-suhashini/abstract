
abstract class Attendance {

    final int policyCode = 101;

    int totalDays = 30;
    int absentDays = 2;
    int salary = 15000;

    abstract void calculateDeduction();

    void display() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Total Days: " + totalDays);
        System.out.println("Absent Days: " + absentDays);
    }

    public static void main(String[] args) {

        Attendance a = new Attendance() {

            void calculateDeduction() {
                int deduction = absentDays * 500;

                System.out.println("Salary: " + salary);
                System.out.println("Salary Deduction: " + deduction);
                System.out.println("Final Salary: " + (salary - deduction));
            }
        };

        a.display();
        a.calculateDeduction();
    }
}

