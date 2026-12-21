// Name: Gyamfi Justice Yeboah
// Student ID: YOUR_STUDENT_ID
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet ama = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet kofi = new MoMoWallet(
                "Kofi Asare", "0559876543", "4321"
        );

        // Valid deposit
        System.out.println("Valid deposit: "
                + ama.deposit(8000));

        // Invalid deposit
        System.out.println("Invalid deposit: "
                + ama.deposit(-100));

        // Withdrawal with wrong PIN
        System.out.println("Wrong PIN: "
                + ama.withdraw(100, "0000"));

        // Successful withdrawal
        System.out.println("Valid withdrawal: "
                + ama.withdraw(1000, "1234"));

        // Successful transfer
        System.out.println("Valid transfer: "
                + ama.transfer(kofi, 500, "1234"));

        // Insufficient balance
        System.out.println("Insufficient balance: "
                + ama.withdraw(7000, "1234"));

        // Exceed daily withdrawal limit
        System.out.println("Daily limit exceeded: "
                + ama.withdraw(4000, "1234"));

        // Transfer to the same wallet
        System.out.println("Self transfer: "
                + ama.transfer(ama, 100, "1234"));

        // Transfer to a null receiver
        System.out.println("Null receiver: "
                + ama.transfer(null, 100, "1234"));

        // Withdraw zero
        System.out.println("Zero withdrawal: "
                + ama.withdraw(0, "1234"));

        // Invalid new PIN
        System.out.println("Invalid new PIN: "
                + ama.changePin("1234", "12"));

        // Incorrect old PIN
        System.out.println("Wrong old PIN: "
                + ama.changePin("0000", "5678"));

        // Successful PIN change
        System.out.println("PIN changed: "
                + ama.changePin("1234", "5678"));

        // Test old PIN
        System.out.println("Old PIN after change: "
                + ama.withdraw(100, "1234"));

        // Test new PIN and daily limit
        System.out.println("New PIN at daily limit: "
                + ama.withdraw(3500, "5678"));

        System.out.println("Above daily limit: "
                + ama.withdraw(1, "5678"));

        // Test invalid phone number
        try {
            new MoMoWallet(
                    "Invalid User", "1234567890", "1234"
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Test invalid PIN
        try {
            new MoMoWallet(
                    "Invalid User", "0241234567", "123"
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Display final wallet information
        System.out.println("\nFinal wallets:");

        System.out.println(ama);
        System.out.println(kofi);

        // Display transaction counts
        System.out.println("Ama's transactions: "
                + ama.getTransactionCount());

        System.out.println("Kofi's transactions: "
                + kofi.getTransactionCount());
    }
}