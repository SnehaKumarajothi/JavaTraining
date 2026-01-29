public class Main {
	
	public static void main(String[] args) {
		Bank bank = new Bank();
		bank.createAccount("A", 1000);
		bank.createAccount("B", 2000);
		// case 1 - proper
		bank.transferMoney("A", "B", 500);
		// case 2 - zero balance
		bank.transferMoney("A", "B", 500);
		// case 3 - other way around
		bank.transferMoney("B", "A", 700);
		// case 4 -  transaction failed
		bank.transferMoney("A", "B", 7000);
	}

}
