class Ex1{
	public static void main(String[] args) {
		int salary = 50000;

		int da = salary * 40 / 100;
		int houseRent = salary * 20 / 100;

		int total = salary + da + houseRent;

		System.out.println(da);
		System.out.println(houseRent);

		System.out.println("Gross salary of ramesh is " + total);
	}
} 