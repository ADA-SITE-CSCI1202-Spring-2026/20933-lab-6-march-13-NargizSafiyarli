package Exerise5;

public class Main {
    public static void main(String[] args) {
        Account account = new Account(1001, "Alice", 500.0);

        System.out.println("Balance: " + account.getBalance());

        account.deposit(200.0);
        System.out.println("After deposit: " + account.getBalance());

        account.withdraw(100.0);
        System.out.println("After withdraw: " + account.getBalance());

        try {
            account.withdraw(9999.0);
        } catch (InvalidAmountException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
        System.out.println("Balance after failed withdraw: " + account.getBalance());
    }
}