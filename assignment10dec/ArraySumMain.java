package assignment10dec;

public class ArraySumMain {
	public static void main(String[] args) {
		int arr[] = new int[5];
		ArraySum obj = new ArraySum();
		obj.accept(arr);
		obj.display(arr);
		System.out.println("Sum of array elements: " + obj.sumOfElement(arr));
	}
}