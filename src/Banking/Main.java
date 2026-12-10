package Banking;

public class Main {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("ACC1001", "Amina Hassan", "Savings", 20000.0);
        BankAccount account2 = new BankAccount();

        account2.setAccountNumber("ACC1002");
        account2.setAccountHolder("Brian Ochieng");
        account2.setAccountType("Current");

        System.out.println("Account 1 Holder: " + account1.getAccountHolder());
        System.out.println("Account 1 Balance: " + account1.getBalance());

        account1.displayAccountDetails();
        account2.displayAccountDetails();

        System.out.println("--- Valid Transactions ---");
        account1.deposit(5000.0);
        account1.withdraw(3500.0);

        account2.deposit(12000.0);
        account2.withdraw(2000.0);

        System.out.println("\n--- Invalid Transactions & Validation ---");
        account1.deposit(-1000.0);
        account1.withdraw(-500.0);
        account1.withdraw(100000.0);
        account2.setAccountNumber("");
        account2.setAccountHolder("   ");

        System.out.println("\n--- Final Account Summary ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}