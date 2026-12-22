
abstract class Vehicle {

    final String regNo = "TN38AB1234";

    abstract void calculateRent();

    void display() {
        System.out.println("Registration Number: " + regNo);
    }

    public static void main(String[] args) {

        Vehicle v = new Vehicle() {

            void calculateRent() {
                int days = 3;
                int rate = 500;

                int total = days * rate;

                System.out.println("Number of Days: " + days);
                System.out.println("Rent Per Day: " + rate);
                System.out.println("Total Rent: " + total);
            }
        };

        v.display();
        v.calculateRent();
    }
}

