package assignment9dec;

import java.util.Scanner;

public class Account {
  private long accountNo;
  private double balance;
  
	Scanner sc=new Scanner(System.in);
  
  public Account() {
	  acceptData() ; 
	  validation();
  }
  public Account( long a,double b) {
	  setAccountNo(a);
	  setBalance(b);
	  validation();
  }
  public void setAccountNo(long a) {
	  accountNo= a;
	}

	public long getAccountNo() {
		return accountNo;
	}
	public void setBalance(Double b) {
		balance= b;
	}

	public Double getBalance() {
		return balance;
	}
	public void validation() {
		if(getAccountNo() >=0 && getBalance()>=0) {
			displayData();
		}else {
			System.out.println(" Please Enter Valid data ");
		}
			
	}
	public void acceptData() {
		System.out.println("Enter the Account Number=");
		setAccountNo(sc.nextLong());
		System.out.println("Enter the Account Balance=");
		setBalance(sc.nextDouble());
		
		
		
	}
	public void displayData() {
		System.out.println("Account Number = "+ getAccountNo());
		System.out.println("Account Balance = "+ getBalance());
		
	}
}
