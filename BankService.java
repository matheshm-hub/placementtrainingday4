package bank_app;

public class BankService {
	double currentBalance = 150000;
	long nums[] = {10029,10002,1004,2030};
	void searchAccount(long accNo) throws AccountNotFoundException {
		boolean flag = false;
		for(long num:nums) {
			if(num==accNo) {
				System.out.println("Account found");
				flag = true;
				break;
			}
		}
		if(!flag) {
			throw new AccountNotFoundException("Account Not Found");
		}
	}
	void withdrawl(float amount) throws InsufficientBalanceException,InvalidAmountException{
		if(amount <= 0) throw new InvalidAmountException("Amount should be greater than 5000");
		if(amount > currentBalance) {
		throw new InsufficientBalanceException("Insufficient balance");
	}
		currentBalance = currentBalance - amount;
		System.out.println(amount+"withdrawn available balance"+currentBalance);
	}
	void login(int cardNo,int pin) throws InvalidPinException {
		if(cardNo == 12345678) {
			if(pin == 2020) {
				System.out.println("logged in");
			}
			else {
				throw new InvalidPinException("Incorrect pin");
			}
		}
		else {
			System.out.println("card in expired");
		}
	}
	

}
