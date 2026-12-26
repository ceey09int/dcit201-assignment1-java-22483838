// Name: Christian Amponsah
// Student ID: 22483838
// Question: 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Kwame Asare", "0559876543", "5678");


        // Test 1: Valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(7000));


        // Test 2: Invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(0));


        // Test 3: Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));


        // Test 4: Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));


        // Test 5: Transfer between wallets
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 500, "1234"));


        // Test 6: Withdrawal greater than balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(10000, "1234"));


        // Test 7: Withdrawal exceeding daily limit
        System.out.println("Withdrawal above daily limit: "
                + wallet1.withdraw(4000, "1234"));


        // Test 8: Change PIN
        System.out.println("PIN change: "
                + wallet1.changePin("1234", "4321"));


        // Test 9: Invalid phone number
        try {

            MoMoWallet invalidWallet =
                    new MoMoWallet("John Doe", "12345", "1234");

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }


        // Print both wallets
        System.out.println("\n--- FINAL WALLET DETAILS ---");

        System.out.println(wallet1);

        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
