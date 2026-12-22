
abstract class Patient {

    final int patientId = 101;
    String name = "Rahamath";

    abstract void calculateCharge();

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }

    public static void main(String[] args) {

        Patient p = new Patient() {

            void calculateCharge() {
                int days = 3;
                int charge = 1000;

                int total = days * charge;

                System.out.println("Treatment Days: " + days);
                System.out.println("Charge Per Day: " + charge);
                System.out.println("Total Treatment Charge: " + total);
            }
        };

        p.display();
        p.calculateCharge();
    }
}
