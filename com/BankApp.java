package task5.com;

import java.util.ArrayList;
import java.util.Scanner;

public class BankApp {
	public static void main(String[] args) {
		ArrayList<Account> accounts = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("\n--- BANK MENU ---");
			System.out.println("1. Open Account");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Show Account Details");
			System.out.println("5. Exit");
			System.out.print("Enter option: ");
			int option = sc.nextInt();
			sc.nextLine();

			if (option == 1) {
				System.out.print("Enter your name: ");
				String acHolder = sc.nextLine();

				System.out.print("Enter initial amount: ");
				double initialAmount = sc.nextDouble();
				sc.nextLine();

				System.out.print("Enter your phone number: ");
				String phNumber = sc.nextLine();

				// Generate account number SBI + 3 chars of name + last 4 digits of phone
				String accountNumber = "SBI";
				for (int i = 0; i < 3; i++) {
					accountNumber += acHolder.charAt(i);
				}
				for (int i = phNumber.length() - 4; i < phNumber.length(); i++) {
					accountNumber += phNumber.charAt(i);

				}
				Account acc = new Account(accountNumber, acHolder, initialAmount);
				accounts.add(acc);
				System.out.println("✅ Account created successfully!");
				System.out.println("Your Account Number: " + accountNumber);

			} else if (option == 2) {
				System.out.print("Enter account number: ");
				String accNum = sc.nextLine();
				Account acc = findAccount(accounts, accNum);
				if (acc != null) {
					System.out.print("Enter deposit amount: ");
					double amt = sc.nextDouble();
					sc.nextLine();
					acc.deposit(amt);
				} else {
					System.out.println("❌ Account not found!");
				}

			} else if (option == 3) {
				System.out.print("Enter account number: ");
				String accNum = sc.nextLine();
				Account acc = findAccount(accounts, accNum);
				if (acc != null) {
					System.out.print("Enter withdraw amount: ");
					double amt = sc.nextDouble();
					acc.withdraw(amt);
				} else {
					System.out.println("❌ Account not found!");
				}
			} else if (option == 4) {
				System.out.print("Enter account number: ");
				String accNum = sc.nextLine();
				Account acc = findAccount(accounts, accNum);
				if (acc != null) {
					acc.showAccountDetails();
				} else {
					System.out.println("❌ Account not found!");
				}
			} else if (option == 4) {
				System.out.print("Enter account number: ");
				String accNum = sc.nextLine();
				Account acc = findAccount(accounts, accNum);
				if (acc != null) {
					acc.showAccountDetails();
				} else {
					System.out.println("❌ Account not found!");
				}
			} else if (option == 5) {
				System.out.println("👋 Thank you for using Bank App!");
				break;
			} else {
				System.out.println("Invalid option!");
			}
		}
		sc.close();

	}

	private static Account findAccount(ArrayList<Account> accounts, String accNum) {
		for (Account acc : accounts) {
			if (acc.getAccountNumber().equals(accNum)) {
				return acc;
			}
		}
		return null;
	}

}
