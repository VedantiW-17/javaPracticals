package assignment10dec;

import java.util.Scanner;

public class DivisibilityBy3and7 {
	private static Scanner sc = new Scanner(System.in);

	public boolean isDivisible(int num) {
		if (num % 3 == 0 && num % 5 == 0) {
			return true;
		} else {
			return false;
		}
	}
	public void accept(int arr[]) {
        System.out.println("Enter elements of array :-");
        int i = 0;
        while (i < arr.length) {
            int num = sc.nextInt();

            if (isDivisible(num)) {
                arr[i] = num;
                i++;
            } else {
                System.out.println("Please enter the  valid numbers that are divisible by 3 and 5");
            }
        }
    }
	 public void display(int arr[]) {
	        System.out.println("Numbers divisible by 3 and 5 are ");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.println(arr[i]);
	        }
	    }


}
