class BookDetails{
	String name;
	String author;
	int price;
	int noOfCopies;

	void getDetails(){
		System.out.println("Name: "+name);
		System.out.println("Author: "+author);
		System.out.println("Price: "+price);
		System.out.println("No. of Copies:"+noOfCopies);
	}

	int getPrice(){
		return price;
	}

}

class Book{
	public static void main(String[] args) {
		BookDetails b1 = new BookDetails();

		b1.getDetails();

		b1.name = "Too good to be true";
		b1.author = "Prajakta Koli";
		b1.price = 200;
		b1.noOfCopies = 1000;

		b1.getDetails();

		System.out.println(b1.getPrice());
	}
}