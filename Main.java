public class Main {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("EMAN", -50.0);
        BankAccount account2 = new BankAccount("EMAN USMAN", 9000);

        System.out.println("=== Initial Deposits ===");
        account1.deposit(2000);
        account1.withdraw(3000);

        System.out.println("\n=== Account 2 Info ===");
        account2.displayAccountInfo();

        System.out.println("\n=== Account 1  Transactions ===");
        account1.deposit(-100); // should show error message
        account1.withdraw(50); // may fail if balance insufficient

        System.out.println("\n=== Final Account Details ===");
        System.out.println("Account 1:");
        System.out.println("  Account Holder: " + account1.getAccountHolder());
        System.out.println("  Balance: $" + String.format("%.2f", account1.getBalance()));

        System.out.println("Account 2:");
        System.out.println(" Account Holder: " + account2.getAccountHolder());
        System.out.println("  Balance: $" + String.format("%.2f", account2.getBalance()));
    }
}