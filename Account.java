

class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Account{
	private String accountId;
	private int balance;
	
	
	void setAccountId(String AccountId) {
		this.accountId = AccountId;
	}
	
	void setBalance(int balance) {
		this.balance = balance;
	}
	
	String getAccountId() {
		return this.accountId;
	}
	
	int getBalance() {
		return this.balance;
	}
	
	void addMoney(int sum) {
		this.balance += sum;
	}
	
	void removeMoney(int sum) throws InsufficientBalanceException{
		if (this.balance < sum ) {
			throw new InsufficientBalanceException("The account has insufficient balance");
		}
		
		this.balance -= sum;
	
	}
}