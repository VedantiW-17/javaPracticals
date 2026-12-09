package assignment9dec;

public class BookConstructor {
	private String title;
	private String author;
	private double price;
	
	public BookConstructor(String t,String a) {
		setTitle(t);
		setAuthor(a);
		displayData() ;
	}
     
	public BookConstructor(String t,String a,double p) {
		setTitle(t);
		setAuthor(a);
		setPrice(p);
		displayData() ;
	}

	public void setTitle(String t) {
		title = t;
	}

	public String getTitle() {
		return title;
	}

	public void setAuthor(String a) {
		author = a;
	}

	public String getAuthor() {
		return author;
	}

	public void setPrice(Double p) {
		price = p;
	}

	public Double getPrice() {
		return price;
	}

	public void displayData() {
		System.out.println("the title Name =" + getTitle());
		System.out.println("the Author Name =" + getAuthor());
		System.out.println("the Price =" + getPrice());

	}

}
