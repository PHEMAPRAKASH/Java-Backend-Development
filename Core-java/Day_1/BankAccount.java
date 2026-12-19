package Day_1;

public class BankAccount {
	private String accountNumber;
	private int BalanceAmount;

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public int getBalanceAmount() {
		return BalanceAmount;
	}

	public void setBalanceAmount(int balanceAmount) {
		BalanceAmount = balanceAmount;
	}

	public void deposit(int amount) {
		if (amount > 0) {
			BalanceAmount += amount;
			System.out.println("Deposited Amount: " + amount);
		} else {
			System.out.println("Invalid Amount");
		}
	}

	public void withdraw(int amount) {
		if (amount > 0 && amount <= BalanceAmount) {
			BalanceAmount -= amount;
			System.out.println("Withdrawn Amount: " + amount);
		} else {
			System.out.println("Invalid Amount or Insufficient Balance");
		}

	}

	public boolean isValidAccountNumber(String accountNumber) {
		if (accountNumber.matches("\\d{7}")) {
			System.out.println("Valid Account Number");
			return true;
		} else {
			System.out.println("Invalid Account Number");
			return false;
		}
	}

	public static void add(int a, int b) {
		System.out.println("Addition of Two Numbers" + (a + b));
	}

	public static void add(int a, int b, int c) {
		System.out.println("Addition of three integers:" + (a + b + c));
	}

	public static void add(double a, double b) {
		System.out.println("Addition of two doubles:" + (a + b));
	}

	public static class rectangle {
		public void area(int length, int breadth) {
			System.out.println("Area of rectangle:" + (length * breadth));
			System.out.println("Area of perimeter:" + 2 * (length + breadth));
		}
	}

	public static void main(String[] args) {
		BankAccount account = new BankAccount();
		rectangle rect = new rectangle();
		account.setAccountNumber("123456789");
		account.setBalanceAmount(1000);

		System.out.println("Account Number: " + account.getAccountNumber());
		System.out.println("Initial Balance: " + account.getBalanceAmount());

		account.deposit(500);
		System.out.println("Balance after deposit: " + account.getBalanceAmount());

		account.withdraw(200);
		System.out.println("Balance after withdrawal: " + account.getBalanceAmount());

		account.withdraw(2000); // Attempt to withdraw more than balance
		add(10, 20); // Addition of two numbers
		add(10, 20, 30); // Addition of three integers
		add(10.5, 20.5); // Addition of two doubles
		rect.area(10, 20);
		account.isValidAccountNumber("123456789"); // Valid account number
	}
}
