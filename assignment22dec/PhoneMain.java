package assignment22dec;

public class PhoneMain {
public static void main(String[] args) {
	 System.out.println("------- CellPhone Details--------");
	 CellPhone obj1=new CellPhone();
	 obj1.acceptCellPhoneData();
	 obj1.displayCellPhoneData();
	 System.out.println();
	 System.out.println("------- SmartPhone Details--------");
	 SmartPhone obj2=new SmartPhone();
	 obj2.acceptSmartPhoneData();
	 obj2.displaySmartPhoneData();
	 System.out.println("------- Landline Details--------");
	 LandLine obj3=new LandLine ();
	 obj3.acceptLandlineData();
	 obj3.displaylandLineData();
	 
}
}
