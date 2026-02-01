package ticketpkg;

public class TicketBooking {

    private int bookingID;
    private int customerID;
    private String customerName;
    private int noOfTickets;
    private double totalAmount;

    // Constructor
    public TicketBooking(int bookingID, int customerID, String customerName, int noOfTickets) {
        this.bookingID = bookingID;
        this.customerID = customerID;
        this.customerName = customerName;
        this.noOfTickets = noOfTickets;
    }

    // Calculate total price
    public void calculateTotal(double pricePerTicket, double discount) {

        double amount = pricePerTicket * noOfTickets;
        double discountAmount = amount * (discount / 100);
        totalAmount = amount - discountAmount;
    }

    public void displayBooking() {
        System.out.println("\n------ Booking Details ------");
        System.out.println("Booking ID   : " + bookingID);
        System.out.println("Customer ID  : " + customerID);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Tickets Booked: " + noOfTickets);
        System.out.println("Total Payable Amount: " + totalAmount);
    }
}
