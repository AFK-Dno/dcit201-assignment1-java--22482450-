// Name: Afadu Francis Kwabena
// Student Id: 22482450
//Question number: 1

public class WalletTest {
    private static void heading(String title) {
        System.out.println("\n========== " + title + " ==========");
    }

    private static void result(String action, boolean ok) {
        System.out.printf("%-42s %s%n", action, ok ? "SUCCESS" : "REJECTED");
    }

    private static void showWallets(MoMoWallet a, MoMoWallet b) {
        System.out.println("Wallet A -> " + a);
        System.out.println("Wallet B -> " + b);
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        heading("STARTING BALANCES");
        showWallets(ama, kofi);

        heading("WALLET A: AMA");
        result("Deposit GHS 8000", ama.deposit(8000));
        result("Deposit GHS -50 (Amount cannot be negative)", ama.deposit(-50));
        result("Withdraw GHS 100 (wrong PIN)", ama.withdraw(100, "0000"));
        result("Withdraw GHS 500", ama.withdraw(500, "1234"));

        heading("TRANSFERS: WALLET A TO WALLET B");
        result("Transfer GHS 300 from Ama to Kofi", ama.transfer(kofi, 300, "1234"));
        result("Transfer to Invalid wallet", ama.transfer(null, 10, "1234"));
        result("Transfer from Ama to herself", ama.transfer(ama, 10, "1234"));
        showWallets(ama, kofi);

        heading("LIMITS");
        result("Kofi withdraws GHS 1000 (over balance)", kofi.withdraw(1000, "5678"));
        result("Ama withdraws GHS 4500 (over daily limit)", ama.withdraw(4500, "1234"));

        heading("WALLET A: PIN CHANGE");
        result("Change PIN (wrong old PIN)", ama.changePin("0000", "4321"));
        result("Change PIN (new PIN must be 4 numbers)", ama.changePin("1234", "12"));
        result("Change PIN", ama.changePin("1234", "4321"));
        result("Withdraw GHS 10 with the old PIN", ama.withdraw(10, "1234"));

        heading("INVALID NEW WALLETS");
        try {
            new MoMoWallet("Test User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            new MoMoWallet("Test User", "0241111111", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        heading("FINAL SUMMARY");
        showWallets(ama, kofi);
        System.out.println("Transactions for Wallet A: " + ama.getTransactionCount());
        System.out.println("Transactions for Wallet B: " + kofi.getTransactionCount());
    }
}