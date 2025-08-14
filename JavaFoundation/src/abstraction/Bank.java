package abstraction;

abstract class Account{
	
	final long accnum=1234567890;
	String accType="Savings";
	
	public Account() {
		System.out.println("Constructor for account class");
	}
	
	public abstract void transaction();
	
	public void getIfscCode() {
		System.out.println("Bank1002122");
	}
}


public class Bank extends Account{
	@Override
	public void transaction() {
		System.out.println("Fund Transaction");
	}

	public static void main(String[] args) {
		Bank bank= new Bank();
		
		System.out.println(bank.accnum);
		System.out.println(bank.accType);
		
		bank.getIfscCode();
		bank.transaction();
		
		Account obj=new Bank();
		obj.getIfscCode();
		obj.transaction();
		
	}

}
