
/*
Name: YOUR FULL NAME
Student ID: YOUR STUDENT ID
Question: 1 - Encapsulation
*/

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 =
            new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
            new MoMoWallet("John Mensah", "0557654321", "5678");

        System.out.println("Deposit: " + wallet1.deposit(2000));

        System.out.println("Invalid deposit: " + wallet1.deposit(-100));

        System.out.println("Withdrawal: " +
                wallet1.withdraw(500, "1234"));

        System.out.println("Wrong PIN: " +
                wallet1.withdraw(100, "9999"));

        System.out.println("Transfer: " +
                wallet1.transfer(wallet2, 300, "1234"));

        System.out.println("Same wallet transfer: " +
                wallet1.transfer(wallet1, 100, "1234"));

        System.out.println("Change PIN: " +
                wallet1.changePin("1234", "4321"));

        System.out.println("\n" + wallet1);
        System.out.println(wallet2);

        System.out.println("Wallet 1 transactions: " +
                wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: " +
                wallet2.getTransactionCount());
    }
}
