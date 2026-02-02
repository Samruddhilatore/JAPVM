class WatchDetails{
	String company;
	String watchType;
	int price;
	String color;

	void getDetails(){
		System.out.println(" Company: "+ company);
		System.out.println(" watchType: "+ watchType);
		System.out.println(" Price: "+ price);
		System.out.println(" Color: "+ color);
	}

	String getCompany(){
		return company;
	}

	int getPrice(){
		return price;
	}
}

class Watch{
	public static void main(String[] args) {
		WatchDetails w1 = new WatchDetails();

		w1.getDetails();

		w1.company="Titan";
		w1.watchType="Roman";
		w1.price=12000;
		w1.color="Black";

		w1.getDetails();

		System.out.println(w1.getPrice());
		System.out.println(w1.getCompany());
	}
}