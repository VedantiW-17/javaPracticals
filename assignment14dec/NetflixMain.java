package assignment14dec;

import java.util.Scanner;

public class NetflixMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\n--------- NETFLIX MENU ---------");
			System.out.println("1. Add Customer");
			System.out.println("2. Search Customer");
			System.out.println("3. Update Customer");
			System.out.println("4. Delete Customer");
			System.out.println("5. Show All Customer");
			System.out.println("6. Sort Customer by Subscription");
			System.out.println("7. Exit");

			System.out.println("Enter your choice:- ");
			choice = Netflix.sc.nextInt();

			if (choice == 1) {
				Netflix.addCustomer();
			}
			else if (choice == 2) {
				Netflix.searchCustomer();
			}
			else if (choice == 3) {
				Netflix.updateCustomer();
			} 
			else if (choice == 4) {
				Netflix.deleteCustomer();
			}
			else if (choice == 5) {
				Netflix.showAllCustomer();
			} 
			else if (choice == 6) {
				Netflix.sortNetflixData();
				System.out.println("Customer Sorted Successfully");
				Netflix.showAllCustomer();
			} 
			else if (choice == 7) {
				System.out.println("Thank You!");
			} 
			else {
				System.out.println("Invalid Choice");
			}

		} while (choice != 7);
	}
}
