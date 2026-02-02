package reservationpkg;

public class Reservation {

    private int reservationID;
    private int customerID;
    private String customerName;
    private int noOfNights;
    private double totalAmount;

    public Reservation(int reservationID, int customerID, String customerName, int noOfNights) {
        this.reservationID = reservationID;
        this.customerID = customerID;
        this.customerName = customerName;
        this.noOfNights = noOfNights;
    }

    public void calculateTotal(double ratePerNight) {
        totalAmount = ratePerNight * noOfNights;
    }

    public void displayReservation() {
        System.out.println("Reservation ID  : " + reservationID);
        System.out.println("Customer ID     : " + customerID);
        System.out.println("Customer Name   : " + customerName);
        System.out.println("No Of Nights    : " + noOfNights);
        System.out.println("Total Payable   : " + totalAmount);
    }
}
