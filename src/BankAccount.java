
public class BankAccount {
	
	 private String owner;
	 private int deposit;
	
	public BankAccount(String o, int d) {

		owner = o;
		deposit = d;
		
	}
	
	public void  showInfo() {
		System.out.println( owner + "さんの口座残高は" + deposit + "円です。");
	}
	
}
