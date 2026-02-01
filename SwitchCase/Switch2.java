import java.util.Scanner;

class Switch2{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number 1: ");
		int num1 = sc.nextInt();

		System.out.print("Enter Number 2: ");
		int num2 = sc.nextInt();

		System.out.print("Enter operator: ");
		char operator=sc.next().charAt(0);

		int res;


		switch(operator){
			case '+' :
		    res = num1 + num2;
			System.out.print("Output is: "+res);
			break;

			case '-' :
			res = num1 - num2;
			System.out.print("Output is: "+res);
			break;

			case '*' :
			res = num1 * num2;
			System.out.print("Output is: "+res);
			break;

			case '/' :
			res = num1 / num2;
			System.out.print("Output is: "+res);
			break;

			case '%' :
			res = num1 % num2;
			System.out.print("Output is: "+res);
			break;
		}
	}
}