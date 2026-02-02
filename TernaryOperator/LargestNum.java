import java.util.Scanner;

class LargestNum{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st Number ");
		int num1 = sc.nextInt();
		System.out.println("Enter 2nd Number");
		int num2 = sc.nextInt();
		System.out.println("Enter 3rd Number");
		int num3 = sc.nextInt();

		int large = (num1>num2) && (num1>num3) ? num1 : (num2>num3) ? num2 : num3;


		System.out.println("The largest number is: " + large);
	}
}