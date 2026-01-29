


import java.util.HashMap;


public class Bank {
	HashMap<String, Account> accounts = new HashMap<>();

	
	void createAccount(String accountId, int balance) {
		Account account = new Account();
		account.setAccountId(accountId);
		account.setBalance(balance);
		accounts.put(accountId, account);
	}
	
	
	void transferMoney(String fromAccountId, String toAccountId, int amount) {
		Account fromAccount = accounts.get(fromAccountId);
		Account toAccount = accounts.get(toAccountId);
		
		System.out.println("Amount " + amount + " to be transfered from Account "+ fromAccountId + " to "+ toAccountId);
		
		try {
			
			fromAccount.removeMoney(amount);
			if (fromAccount.getBalance() == 0) {
				System.out.println("Account " + fromAccountId + "has zero balance!");
			}
			toAccount.addMoney(amount);
			System.out.println("TRANSACTION PASSED");
			
			
		}catch (InsufficientBalanceException e) {
			System.out.println("Account"+ fromAccountId + " has insufficient balance!");
			System.out.println("TRANSACTION FAILED");
		
		}finally{
			System.out.println("----------------------------------------------------");
		}
		
		
		
		
	}

}
