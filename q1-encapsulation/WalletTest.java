// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama  = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0207654321", "4321");
        System.out.println("Created: " + ama);
        System.out.println("Created: " + kofi);
        System.out.println();

        System.out.println("1. Valid deposit of 3000 to Ama: " + ama.deposit(3000));
        System.out.println("2. Invalid deposit of -50 to Ama: " + ama.deposit(-50));
        kofi.deposit(500);
        System.out.println("3. Withdraw 100 with wrong PIN: " + ama.withdraw(100, "9999"));
        System.out.println("4. Withdraw 200 with correct PIN: " + ama.withdraw(200, "1234"));
        System.out.println("5. Transfer 300 Ama -> Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("6. Transfer to the same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("7. Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("8. Withdraw 10000 (more than balance): " + ama.withdraw(10000, "1234"));

        ama.deposit(6000);
        System.out.println("9. Withdraw 4600 (breaks daily limit): " + ama.withdraw(4600, "1234"));

        System.out.println("10. Change PIN with wrong old PIN: " + ama.changePin("0000", "5555"));
        System.out.println("11. Change PIN 1234 -> 5555: " + ama.changePin("1234", "5555"));
        System.out.println("12. Withdraw 100 with old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("13. Withdraw 100 with new PIN: " + ama.withdraw(100, "5555"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("14. Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0241112222", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("15. Caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println(ama + " | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | transactions: " + kofi.getTransactionCount());
    }
}