
abstract class Bank {

    final int accountNo = 101;
    final int minimumBalance = 1000;

    double balance = 5000;

    abstract void withdraw(double amount);

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void display() {
        System.out.println("Account Number: " + accountNo);
        System.out.println("Balance: " + balance);
        System.out.println("Minimum Balance: " + minimumBalance);
    }

    public static void main(String[] args) {

        Bank b = new Bank() {

            void withdraw(double amount) {
                if (balance - amount >= minimumBalance) {
                    balance = balance - amount;
                    System.out.println("Withdrawn: " + amount);
                } else {
                    System.out.println("Insufficient Balance");
                }
            }
        };

        b.deposit(2000);
        b.withdraw(3000);
        b.display();
    }
}

