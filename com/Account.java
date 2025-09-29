package task5.com;

import java.util.ArrayList;
import java.util.List;

public class Account implements BankOperations {
	private String accountNumber;
	private String accountHolder;
	private double balance;
	private List<String> transactionHistory;

	public Account(String accountNumber, String accountHolder, double initialBalance) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = initialBalance;
		this.transactionHistory = new ArrayList<>();
		System.out.println("Account created with Account Number: " + accountNumber);
		transactionHistory.add("Account created with balance: " + initialBalance);
	}

	@Override
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			transactionHistory.add("Deposited: " + amount + " | Balance: " + balance);
			System.out.println("Successfully deposited: " + amount);
		}

	}

	@Override
	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			transactionHistory.add("Withdrew: " + amount + " | Balance: " + balance);
			System.out.println("Successfully withdrew: " + amount);
		} else {
			System.out.println("Invalid withdrawal amount or insufficient balance.");
		}

	}

	@Override
	public double getBalance() {
		return balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	@Override
	public void showAccountDetails() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder: " + accountHolder);
		System.out.println("Balance: " + balance);
		System.out.println("---------Transaction History------------ ");
		for (String transation : transactionHistory) {
			System.out.println(transation);
		}
		System.out.println("----------------------------------------");

	}

}