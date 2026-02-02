import java.util.Scanner;

class LengthConversion{
	public static void main(String[] args) {
		int lengthInCm;

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter lengthInCm = ");
		lengthInCm = sc.nextInt();

		int meter = lengthInCm * 100;
		int km = lengthInCm * 1000;

		System.out.println("The conversion of " + lengthInCm + "cm in meters is " + meter);
		System.out.println("The conversion of " + lengthInCm + "cm in kilometer is " + km);

	}
}