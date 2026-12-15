package assignment14dec;

import java.util.Scanner;

public class PrintArray {

	Scanner sc = new Scanner(System.in);

	public void acceptArray(int a[]) {
		System.out.println("Enter the Array Element = ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
	}

	public void displayArray(int a[]) {
	 for(int i=0;i<a.length;i++) {
		 System.out.println(a[i]);
	 }
	 System.out.println();
     }

	public void printArrayFromK(int a[],int k) {
	 for(int i=k;i<a.length;i++) {
		 System.out.println(a[i] + " ");
	 }
	 for(int j=0;j<=k-1;j++) {
		 System.out.println(a[j]+ " ");
	 }
 }

}

