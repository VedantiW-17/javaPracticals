package practicals;

import java.util.Scanner;

public class Book {
	private String name;
	private double price;
	private String bookType;
	private int quantity;

	public Book(String n, Double p, String b, int q) {
		setBookName(n);
		setBookPrice(p);
		setBookType(b);
		setBookQuantity(q);
		showBookData();
	}

	public Book() {
		acceptBookData();
		showBookData();
	}

	public void setBookName(String s) {
		name = s;
	}

	public String getBookName() {
		return name;
	}

	public void setBookPrice(Double p) {
		price = p;
	}

	public Double getBookPrice() {
		return price;
	}

	public void setBookType(String b) {
		bookType = b;
	}

	public String getBookType() {
		return bookType;
	}

	public void setBookQuantity(int q) {
		quantity = q;
	}

	public int getBookQuantity() {
		return quantity;
	}

	public void acceptBookData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Book Name=");
		setBookName(sc.next());
		System.out.println("Enter Book price=");
		setBookPrice(sc.nextDouble());
		System.out.println("Enter Book Type=");
		setBookType(sc.next());
		System.out.println("Enter Book Quantity=");
		setBookQuantity(sc.nextInt());
	}

	public void showBookData() {
		System.out.println("---------Book Details----------- ");
		System.out.println("Book Name =" + getBookName());
		System.out.println("Book price =" + getBookPrice());
		System.out.println("Book Type =" + getBookType());
		System.out.println("Book Quantity=" + getBookQuantity());

	}

}
