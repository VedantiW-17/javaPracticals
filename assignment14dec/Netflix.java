package assignment14dec;

import java.util.Scanner;

public class Netflix {
	private String customer_name;
	private long phone_no;
	private String customer_emailid;
	private double subscription;

	static Scanner sc = new Scanner(System.in);

	private static Netflix arr[] = new Netflix[10];
	 private static int count = 0;

	public Netflix(String customer_name, long phone_no, String customer_emailid, double subscription) {
		this.customer_name = customer_name;
		this.phone_no = phone_no;
		this.customer_emailid = customer_emailid;
		this.subscription = subscription;
		arr[count++] = this;
        
	}

	public Netflix() {
		arr[count++] =this;
	}

	public String getCustomer_name() {
		return customer_name;
	}

	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}

	public long getPhone_no() {
		return phone_no;
	}

	public void setPhone_no(long phone_no) {
		this.phone_no = phone_no;
	}

	public String getCustomer_emailid() {
		return customer_emailid;
	}

	public void setCustomer_emailid(String customer_emailid) {
		this.customer_emailid = customer_emailid;
	}

	public double getSubscription() {
		return subscription;
	}

	public void setSubscription(double subscription) {
		this.subscription = subscription;
	}

	public void acceptData() {
		System.out.println("Enter the customer name:- ");
		customer_name = sc.next();
		System.out.println("Enter the customer phone no:- ");
		phone_no = sc.nextLong();
		System.out.println("Enter the customer email id:- ");
		customer_emailid = sc.next();
		System.out.println("Enter the customer subscription amount:- ");
		subscription = sc.nextDouble();
	}

	public void displayData() {
		System.out.println("Customer name :- " + getCustomer_name());
		System.out.println("Customer Phone no  :- " + getPhone_no());
		System.out.println("Customer email id  :- " + getCustomer_emailid());
		System.out.println("Customer subscription amount :- " + getSubscription());
	}

	public  static void addCustomer() {
		if (count < arr.length) {
			Netflix obj = new Netflix();
			obj.acceptData();
			System.out.println("Customer added successfully");
		} else {
			System.out.println("Netflix Array is Full");
		}
	}

	public static void searchCustomer() {
		System.out.println("Enter customer phone number to search:- ");
		long phone = sc.nextLong();

		int flag = 0;

		for (int i = 0; i < count; i++) {
			if (arr[i].phone_no == phone) {
				arr[i].displayData();
				flag = 1;
				break;
			}
		}
		if (flag == 0) {
			System.out.println("Customer Not Found");
		}
	}

	public static void updateCustomer() {
		System.out.println("Enter customer phone number to update:- ");
		long phone = sc.nextLong();
		sc.nextLine();
		int flag = 0;
		for (int i = 0; i < count; i++) {
			if (arr[i].phone_no == phone) {
				System.out.println("Enter Updated Customer Name:- ");
				arr[i].setCustomer_name(sc.nextLine());

				System.out.println("Enter Updated Phone Number:- ");
				arr[i].setPhone_no(sc.nextLong());
				sc.nextLine();

				System.out.println("Enter Updated Email ID:- ");
				arr[i].setCustomer_emailid(sc.nextLine());

				System.out.println("Enter Updated Subscription:- ");
				arr[i].setSubscription(sc.nextDouble());
				sc.nextLine();

				System.out.println("Customer Updated Successfully");

				flag = 1;
				break;
			}
		}
		if (flag == 0) {
			System.out.println("Customer Not Found");
		}
	}

	public static void deleteCustomer() {

		System.out.println("Enter customer phone number to delete:- ");
		long phone = sc.nextLong();

		int flag = 0;

		for (int i = 0; i < count; i++) {
			if (arr[i].phone_no == phone) {
				for (int j = i; j < count - 1; j++) {
					arr[j] = arr[j + 1];
				}
				arr[count - 1] = null;
				count--;
				
				System.out.println("Customer Deleted Successfully");

				flag = 1;
				break;
			}
		}

		if (flag == 0) {
			System.out.println("Customer Not Found");
		}
	}

	public static void showAllCustomer() {
		if (count == 0) {
			System.out.println("No Customer Available");
		} else {
			for (int i = 0; i < count; i++) {
				arr[i].displayData();
			}
		}
	}
	
	public static void sortNetflixData() {
		for (int i = 0; i < count; i++) {

			for (int j = i + 1; j < count; j++) {

				if (arr[i].subscription < arr[j].subscription) {

					 Netflix temp = arr[i];
					 arr[i] = arr[j];
					 arr[j] = temp;
				}
			}
		}
	}

}
