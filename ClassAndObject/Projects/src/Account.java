class AccountDetails{
	long accountNo;
	String accountType;
	String branch;
	int ifscCode;
	double balance;

	void getDetails(){
		System.out.println("Account no.: "+accountNo);
		System.out.println("accountType: "+accountType);
		System.out.println("Branch: "+ branch);
		System.out.println("IFSC Code: "+ ifscCode);
		System.out.println("Balance: "+balance);
	}

	long getAccountNo(){
		return accountNo;
	}
}

class Account{
	public static void main(String[] args) {
		AccountDetails a1 = new AccountDetails();

		a1.getDetails();

		a1.accountNo=3565872;
		a1.accountType="savings";
		a1.branch="Swargate";
		a1.ifscCode=6749;
		a1.balance=675849.45;

		a1.getDetails();

		System.out.println(a1.getAccountNo());
	}
}