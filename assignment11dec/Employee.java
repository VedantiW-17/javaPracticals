package assignment11dec;

import java.util.Scanner;

public class Employee {
	private static Employee arr[] = new Employee[5];

	private String name;
	private int age;
	private double salary;

	public Employee(String n, int a, double s) {
		setName(n);
		setAge(a);
		setSalary(s);
		showEmployeeData();
	}

	public Employee() {
		//acceptEmployeeData();
		//showEmployeeData();

	}

	public void setName(String n) {
		name = n;
	}

	public String getName() {
		return name;
	}

	public void setAge(int a) {
		age = a;
	}

	public int getAge() {
		return age;
	}

	public void setSalary(double s) {
		salary = s;
	}

	public double getSalary() {
		return salary;
	}

	public static void enterEmployeeData() {
		for (int k = 0; k < arr.length; k++) {
			arr[k] = new Employee();
			arr[k].acceptEmployeeData();
		}
	}

	public static void displayEmployeeData() {
		int k = 0;
		while (k < arr.length) {
			arr[k].showEmployeeData();
			k++;
		}
	}

	public static void sortEmployeeSalary() {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].getSalary() > arr[j].getSalary()) {
					Employee obj = arr[i];
					arr[i] = arr[j];
					arr[j] = obj;
				}
			}
		}
	}
	public static void sortEmployeeAge() {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].getAge() < arr[j].getAge()) {
					Employee obj = arr[i];
					arr[i] = arr[j];
					arr[j] = obj;
				}
			}
		}
	}
	

	public void acceptEmployeeData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Employee Name = ");
		setName(sc.next());
		System.out.println("Enter the Employee Age= ");
		setAge(sc.nextInt());
		System.out.println("Enter the Employee  Salary= ");
		setSalary(sc.nextDouble());

	}

	public void showEmployeeData() {
		System.out.println("Employee Name  =" + getName());
		System.out.println("Employee Age=" + getAge());
		System.out.println("Employee Salary   =" + getSalary());
	}

}
