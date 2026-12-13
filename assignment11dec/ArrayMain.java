package assignment11dec;

public class ArrayMain {
	public static void main(String[] args) {
		int arr[]=new int[5];
		Array obj=new Array();
		obj.accept(arr);
		obj.display(arr);
		obj.findSecondLargest(arr);
		obj.findSecondSmallest(arr);
	}

}
