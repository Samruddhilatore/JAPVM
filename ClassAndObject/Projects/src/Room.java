class RoomDetails{
	String measurement;
	int cupboards;
	String color;
	int windows;
	int noOfCurtains;

	void getDetails(){
		System.out.println("Measurement of room: " + measurement);
		System.out.println("No. of cupboards: "+ cupboards);
		System.out.println("Color of room: "+ color);
		System.out.println("No. of Windows: "+ windows);
		System.out.println("No. of noOfCurtains: "+ noOfCurtains);
	}

	int getCupboards(){
		return cupboards;
	}

	String getMeasurements(){
		return measurement;
	}
}
class Room{
	public static void main(String[] args) {
		RoomDetails r1 = new RoomDetails();

		r1.getDetails();

		r1.measurement = "10x10";
		r1.cupboards = 2;
		r1.color = "Pink";
		r1.windows = 3;
		r1.noOfCurtains=6;

		r1.getDetails();

		System.out.println(r1.getMeasurements());
		System.out.println(r1.getCupboards());
	}
}