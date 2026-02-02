import java.util.Scanner;

class ArithmeticOp{
	public static void main(String[] args) {
		int num1;
		int num2;

		System.out.println("Enter num1 ");
		System.out.println("Enter num2 ");

		Scanner sc = new Scanner(System.in);

		num1 = sc.nextInt();
		num2 = sc.nextInt();

		

		int add = num1+num2;
		System.out.println("The addition is       " + add);
		int sub = num1-num2;
		System.out.println("The subtraction is    " + sub);
		int mul = num1*num2;
		System.out.println("The multiplication is " + mul);
		int div = num1/num2;
		System.out.println("The division is       " + div);
		int mod = num1%num2;
		System.out.println("The modulus is       " + mod);

	}
}