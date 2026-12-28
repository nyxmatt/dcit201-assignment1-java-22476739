// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("Valid deposit (Ama, 8000): " + ama.deposit(8000));
        System.out.println("Invalid deposit (Ama, -50): " + ama.deposit(-50));

        System.out.println("Withdrawal with wrong PIN (Ama, 100): " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal (Ama, 1000): " + ama.withdraw(1000, "1234"));

        System.out.println("Transfer (Ama to Kofi, 1500): " + ama.transfer(kofi, 1500, "1234"));

        // Kofi has 1500 and has withdrawn nothing, so only the balance rule fails here.
        System.out.println("Withdrawal larger than balance (Kofi, 2000): " + kofi.withdraw(2000, "4321"));

        // Ama has 5500 but has already used 2500 of her limit, so only the limit rule fails here.
        System.out.println("Withdrawal above daily limit (Ama, 3000): " + ama.withdraw(3000, "1234"));

        System.out.println("PIN change (Ama, 1234 to 5678): " + ama.changePin("1234", "5678"));
        System.out.println("Withdrawal with old PIN (Ama, 100): " + ama.withdraw(100, "1234"));
        System.out.println("Withdrawal with new PIN (Ama, 100): " + ama.withdraw(100, "5678"));

        try {
            new MoMoWallet("Test User", "12345", "1111");
            System.out.println("Invalid phone number (12345): not caught");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number (12345) caught: " + e.getMessage());
        }

        System.out.println("Final wallet (Ama): " + ama);
        System.out.println("Transactions (Ama): " + ama.getTransactionCount());
        System.out.println("Final wallet (Kofi): " + kofi);
        System.out.println("Transactions (Kofi): " + kofi.getTransactionCount());
    }
}
