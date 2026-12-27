public class WalletTest {
    public static void main(String[] args) {
MoMoWallet wallet1 = new MoMoWallet("Joseph Ankrah", "0244813761", "2462");

MoMoWallet wallet2 = new MoMoWallet("Mavis Ankrah", "0559259780", "2580");
 System.out.println("Deposit successful: " + wallet1.deposit(1000));
 System.out.println("Invalid deposit: " + wallet1.deposit(-100));
 System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(200, "9999"));
 System.out.println("Successful withdrawal: " + wallet1.withdraw(200, "2462"));
 System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 300, "2462"));
 System.out.println("Over-balance withdrawal: " + wallet1.withdraw(600, "2462"));
 System.out.println("Daily limit test: " + wallet1.withdraw(4900, "2462"));
 System.out.println("PIN changed: " + wallet1.changePin("2462", "1357"));
 try {
    MoMoWallet wallet3 = new MoMoWallet("John Mensah", "12345", "1234");
} catch (IllegalArgumentException e) {
    System.out.println("Invalid phone number caught: " + e.getMessage());
}
System.out.println(wallet1);
System.out.println(wallet2);
    }
   
}
