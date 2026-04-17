
public class BankApp {

	public static void main(String[] args) {
		
		BankAccount account = new BankAccount("山田太郎",5000);
		
		System.out.println(account.owner);
		System.out.println(account.deposit);
		account.showInfo();
		
	}
}
