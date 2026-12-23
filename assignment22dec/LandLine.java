package assignment22dec;

import java.util.Scanner;

public class LandLine  extends Phone{
	private long landlineNumber;
	private String connectionType;
	
	private static Scanner sc=new Scanner(System.in);
	
	public LandLine() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LandLine(String brand, String color, Double price) {
		super(brand, color, price);
		// TODO Auto-generated constructor stub
	}
	public LandLine(long landlineNumber, String connectionType) {
		super();
		this.landlineNumber = landlineNumber;
		this.connectionType = connectionType;
	}
	public long getLandlineNumber() {
		return landlineNumber;
	}
	public void setLandlineNumber(long landlineNumber) {
		this.landlineNumber = landlineNumber;
	}
	public String getConnectionType() {
		return connectionType;
	}
	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}
	
	public void  acceptLandlineData() {
		acceptData();
		System.out.println();
		System.out.println("Enter the Landline Number :- ");
		setLandlineNumber(sc.nextLong());
		System.out.println("Enter the Landline Connection Type :- ");
		setConnectionType(sc.next());
	}
	
	public void displaylandLineData() {
		displayData();
		System.out.println();
		System.out.println(" the Landline Number :-" + getLandlineNumber());
		System.out.println(" the Landline Connection Type :-" + getConnectionType());
		}
	
}

