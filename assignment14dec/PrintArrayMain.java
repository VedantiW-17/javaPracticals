package assignment14dec;

import java.util.Scanner;

public class PrintArrayMain {
 public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	int a[]=new int[5];
	PrintArray obj=new PrintArray();
	obj.acceptArray(a);
	//obj.displayArray(a);
	System.out.println("Enter the position = ");
	int k= sc.nextInt();
	System.out.println("array from "+ k + " position :- ");
	obj.printArrayFromK(a, k);
}
}
