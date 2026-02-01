package reservationpkg;

import roompkg.Room;

public class BookRoom{
	public static void main(String[] args) {
		Room r = new Room(121, "DOUBLE", 5000);

		Reservation rev = new Reservation(12, 111, "Samruddhi", 3);
		
		double discountedPrice = r.getDiscountedPrice();
        rev.calculateTotal(discountedPrice);

        System.out.println("---- Room Details ----");
        r.displayRoom();

        System.out.println("---ReservationDetails---");
        rev.displayReservation();
	}
}