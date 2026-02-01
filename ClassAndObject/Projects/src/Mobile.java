class MobileDetails {
    String brand;
    int battery;

    void getDetails(){
    	System.out.println(brand);
    	System.out.println(battery);
    }

    void call() {
        System.out.println("Calling...");
    }
}

class Mobile{
	public static void main(String[] args) {
		MobileDetails m1 = new MobileDetails();

		m1.getDetails();

		m1.brand = "Samsung";
		m1.battery = 50000;

		m1.getDetails();

		m1.call();
	}
}
