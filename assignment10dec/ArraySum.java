package assignment10dec;

import java.util.Scanner;

public class ArraySum {
	private static Scanner sc = new Scanner(System.in);

	public void accept(int arr[]) {
		System.out.println("Enter elements of array :-");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
	}

	public void display(int arr[]) {
		System.out.println("Array elements are:");
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	public int sumOfElement(int arr[]) {
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		return sum;
	}
}