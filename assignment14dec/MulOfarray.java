package assignment14dec;

import java.util.Scanner;

public class MulOfarray {
	private static Scanner sc = new Scanner(System.in);

	public void acceptData(int a[][]) {
		System.out.println("Enter the values in the array := ");
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				a[i][j] = sc.nextInt();
			}
		}
	}

	public void ShowData(int a[][]) {
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}

	public void mulArray(int a[][], int b[][], int c[][]) {
		System.out.println("the Multiplication of the array is ");
		if (a[0].length == b.length) {
			for (int i = 0; i < a.length; i++) {
				for (int j = 0; j < b[i].length; j++) {
					c[i][j] = 0;
					for (int k = 0; k < a[i].length; k++) {
						c[i][j] = c[i][j] + (a[i][k] * b[k][j]);
					}
				}
			}
		}
		 else {
		        System.out.println("Matrix multiplication is not possible");
		    }
		}
}
