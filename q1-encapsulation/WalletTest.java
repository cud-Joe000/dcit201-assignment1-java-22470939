// Cudjoe Elliot, 22470939, Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0557654321", "4321");

        System.out.println("Valid deposit 1000: " + ama.deposit(1000));
        System.out.println("Invalid deposit -50: " + ama.deposit(-50));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(200, "9999"));
        System.out.println("Successful withdrawal 300: " + ama.withdraw(300, "1234"));
        System.out.println("Transfer 400: " + ama.transfer(kwame, 400, "1234"));
        System.out.println("Withdrawal larger than balance: " + kwame.withdraw(5000, "4321"));

        MoMoWallet limited = new MoMoWallet("Kojo Asante", "0201112223", "1111");
        limited.deposit(6000);
        System.out.println("Withdrawal breaking daily limit: " + limited.withdraw(5001, "1111"));

        System.out.println("PIN change: " + ama.changePin("1234", "2468"));
        System.out.println("Withdrawal with new PIN: " + ama.withdraw(100, "2468"));

        try {
            new MoMoWallet("Invalid", "123456789", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("Final Ama: " + ama);
        System.out.println("Final Kwame: " + kwame);
    }
}
