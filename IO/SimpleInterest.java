import java.util.Scanner;
class SimpleInterest{
	public static void main(String[] args) {
		double p;
		double t;
		double r;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter P: ");
		p = sc.nextDouble();

		System.out.println("Enter T: ");
		t = sc.nextDouble();

		System.out.println("Enter R: ");
		r = sc.nextDouble();


		double simpleInt = p*t*r/100;
		System.out.println("Simple Interest = " + simpleInt);
	}
}

	
