import java.util.Scanner;

class SumofNum{
	public static void main(String[] args) {
		int num1;
		int num2;

		Scanner sc = new Scanner(System.in);

		num1 = sc.nextInt();
		num2 = sc.nextInt();

		System.out.println("Enter num1 " + num1);
		System.out.println("Enter num2 " + num2);

		int add = num1+num2;
		System.out.println("The addition is       " + add);
	}
}