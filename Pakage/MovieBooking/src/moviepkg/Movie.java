package moviepkg;

public class Movie {

    private int movieID;
    private String title;
    private String genre;
    private double ticketPrice;
    private double discount;   // percentage

    // Constructor
    public Movie(int movieID, String title, String genre, double ticketPrice) {
        this.movieID = movieID;
        this.title = title;
        this.genre = genre;
        this.ticketPrice = ticketPrice;
    }

    // Set discount percentage
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void displayMovie() {
        System.out.println("Movie ID   : " + movieID);
        System.out.println("Title      : " + title);
        System.out.println("Genre      : " + genre);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Discount   : " + discount + "%");
    }
}
