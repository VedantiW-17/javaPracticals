package assignment14dec;

import java.util.Scanner;

public class ReverseArray {
	private static Scanner sc = new Scanner(System.in);

	public void reverseArray(int a[]) {
		int temp;
		for (int i = 0; i < a.length / 2; i++) {
			temp = a[i];
			a[i] = a[a.length - 1 - i];
			a[a.length - 1 - i] = temp;

		}
	}

	public void showData(int a[]) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        }
      

        public static void main(String[] args) {

            int a[] = {4, 5, 6, 7, 0, 1, 2, 3};

            ReverseArray obj = new ReverseArray();
            obj.reverseArray(a);
            System.out.println("Reversed Array:");
            obj.showData(a);
        }
    }