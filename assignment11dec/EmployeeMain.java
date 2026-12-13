package assignment11dec;

public class EmployeeMain {
 public static void main(String[] args) {
	Employee employee1= new Employee("veena",5,35000); 
	System.out.println();
	Employee employee2=new Employee();
	Employee.enterEmployeeData();
	System.out.println("------------------");
	Employee.displayEmployeeData();
	System.out.println("------------------------------------");
	Employee.sortEmployeeSalary();
	System.out.println("Employee list according to the ascending order of thier salary");
	Employee.displayEmployeeData();
	System.out.println("-----------------------------------------");
	Employee.sortEmployeeAge();
	System.out.println("Employee list according to the decending order of thier Age");
	Employee.displayEmployeeData();
}
}
