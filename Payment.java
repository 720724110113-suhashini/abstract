

abstract class Payment {

    final int transactionId = 101;
    double amount = 5000;

    abstract void processPayment();

    void validate() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: " + amount);
        System.out.println("Transaction Validated");
    }

    public static void main(String[] args) {

        Payment p = new Payment() {

            void processPayment() {
                System.out.println("Payment Processing...");
                System.out.println("Payment Successful");
            }
        };

        p.validate();
        p.processPayment();
    }
}
