package ticketpkg;

import moviepkg.Movie;

public class BookTicket {

    public static void main(String[] args) {
        Movie movie = new Movie(101, "Inception", "Sci-Fi", 250);

        TicketBooking tb = new TicketBooking(1, 501, "Rahul", 5);

        int tickets = 5;

        if (tickets >= 5) {
            movie.setDiscount(20); 
        } 
        else if (tickets >= 3) {
            movie.setDiscount(10); 
        } 
        else {
            movie.setDiscount(0);
        }
        tb.calculateTotal(movie.getTicketPrice(), movie.getDiscount());
        System.out.println("------ Movie Details ------");
        movie.displayMovie();

        tb.displayBooking();
    }
}
