package roompkg;

public class Room{
	private int roomNum;
	private String roomType;
	private double ratePerNight;
	private static final double DISCOUNT = 10.0;

	public Room(int roomNum, String roomType, double ratePerNight) {
        this.roomNum = roomNum;
        this.roomType = roomType;
        this.ratePerNight = ratePerNight;
    }

    public double getDiscountedPrice() {
        return ratePerNight - (ratePerNight * DISCOUNT / 100);
    }

    public void displayRoom() {
        System.out.println("roomNum   : " +roomNum);
        System.out.println("roomType     : " + roomType);
        System.out.println("ratePerNight    : " + ratePerNight);
        System.out.println("Discount  : " + DISCOUNT + "%");
    }

}