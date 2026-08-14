package bank_app;

import java.util.Scanner;

public class BankPortal {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("bank portal"+"\n"+"1.login"+"\n2.withdraw"+"\n"+"3.search Account");
		int n = s.nextInt();
		BankService obj = new BankService();
		switch(n) {
		case 1:
			try{
				obj.login(12345678, 2020);
			}
			catch(InvalidPinException e){
				System.out.println(e);
			}
			break;
		case 2:
			try {
				obj.withdrawl(5000.00f);
			}
			catch(InsufficientBalanceException e) {
				System.out.println(e);
			}
			catch(InvalidAmountException e) {
				System.out.println(e);
			}
			break;
		case 3:
			try {
				obj.searchAccount(203);
			}
			catch(AccountNotFoundException e) {
				System.out.println(e);
			}
			break;
		}
		s.close();
		
	}

}
