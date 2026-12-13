package assignment11dec;
import java.util.Scanner;

public class Array {
	
	public void accept(int arr[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array element :-");
		for(int k=0;k<arr.length;k++) {
			arr[k]=sc.nextInt();
		}
	}
	public void display(int arr[]) {
		System.out.println("Values in the Array  are :-");
		for (int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			
		}
	}
	    public void  findSecondLargest(int arr[]) {
	    	for(int i=0;i<arr.length;i++) {
	    		for(int j=i+1;j<arr.length;j++) {
	    			if(arr[i]<arr[j]) {
	    				int temp=arr[i];
	    				arr[i]=arr[j];
	    				arr[j]=temp;
	    			}
	    		}
	    	}
	    	System.out.println("the Second largest number from the array is "+ arr[1]);
	    	
}
	    public void  findSecondSmallest(int arr[]) {
	    	for(int i=0;i<arr.length;i++) {
	    		for(int j=i+1;j<arr.length;j++) {
	    			if(arr[i]>arr[j]) {
	    				int temp=arr[i];
	    				arr[i]=arr[j];
	    				arr[j]=temp;
	    			}
	    		}
	    	}
	    	System.out.println("the Second Smallest number from the array is "+ arr[1]);
	    	
}
}