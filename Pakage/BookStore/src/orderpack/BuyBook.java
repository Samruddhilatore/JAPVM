package orderpack;

import bookpack.Book;

public class BuyBook {

    public static void main(String[] args) {
        Book b = new Book(101, "Java Programming", "James Gosling", 500);

        Order o = new Order(1, 501, "Samruddhi", 2);

        double discountedPrice = b.getDiscountedPrice();
        o.calculateTotal(discountedPrice);

        System.out.println("---- Book Details ----");
        b.displayBook();

        System.out.println("\n---- Order Details ----");
        o.displayOrder();
    }
}
