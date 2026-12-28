// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");
        System.out.println("New wallet starts at 0 (Ama): " + ama);

        System.out.println("Valid deposit (Ama, 8000): " + ama.deposit(8000));
        System.out.println("Invalid deposit (Ama, -50): " + ama.deposit(-50));
        System.out.println("Invalid deposit (Ama, 0): " + ama.deposit(0));

        System.out.println("Withdrawal with wrong PIN (Ama, 100): " + ama.withdraw(100, "0000"));
        System.out.println("Withdrawal of 0 (Ama): " + ama.withdraw(0, "1234"));
        System.out.println("Successful withdrawal (Ama, 1000): " + ama.withdraw(1000, "1234"));

        System.out.println("Transfer (Ama to Kofi, 1500): " + ama.transfer(kofi, 1500, "1234"));
        System.out.println("Transfer with wrong PIN: " + ama.transfer(kofi, 100, "0000"));
        System.out.println("Transfer to no wallet (null): " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to the same wallet: " + ama.transfer(ama, 100, "1234"));

        // Kofi has 1500 and has withdrawn nothing, so only the balance rule fails here.
        System.out.println("Withdrawal larger than balance (Kofi, 2000): "
                + kofi.withdraw(2000, "4321"));

        // Ama has 5500 but has already used 2500 of her limit, so only the limit rule fails here.
        System.out.println("Withdrawal above daily limit (Ama, 3000): "
                + ama.withdraw(3000, "1234"));

        System.out.println("PIN change with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("PIN change to 3 digits: " + ama.changePin("1234", "567"));
        System.out.println("PIN change (Ama, 1234 to 5678): " + ama.changePin("1234", "5678"));
        System.out.println("Withdrawal with old PIN (Ama, 100): " + ama.withdraw(100, "1234"));
        System.out.println("Withdrawal with new PIN (Ama, 100): " + ama.withdraw(100, "5678"));

        tryInvalidWallet("Phone number too short (12345)", "12345", "1111");
        tryInvalidWallet("Phone number not starting with 0", "1241234567", "1111");
        tryInvalidWallet("PIN too short (12)", "0241234567", "12");

        System.out.println("Owner name (Ama): " + ama.getOwnerName());
        System.out.println("Phone number (Ama): " + ama.getPhoneNumber());
        System.out.println("Masked phone (Ama): " + ama.getMaskedPhone());
        System.out.printf("Balance (Ama): GHS %.2f%n", ama.getBalance());

        System.out.println("Final wallet (Ama): " + ama);
        System.out.println("Transactions (Ama): " + ama.getTransactionCount());
        System.out.println("Final wallet (Kofi): " + kofi);
        System.out.println("Transactions (Kofi): " + kofi.getTransactionCount());
    }

    private static void tryInvalidWallet(String label, String phoneNumber, String pin) {
        try {
            new MoMoWallet("Test User", phoneNumber, pin);
            System.out.println(label + ": not caught");
        } catch (IllegalArgumentException e) {
            System.out.println(label + " caught: " + e.getMessage());
        }
    }
}
