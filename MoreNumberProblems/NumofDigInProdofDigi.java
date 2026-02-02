import java.util.Scanner;

class NumofDigInProdofDigi{
	static int getProdOfNum(int a){
		int prod = 1;
		while(a > 0){
			int rem = a%10;
				prod *= rem; 
			a=a/10;
		}
		return prod;
	}

	// static int getDigits()

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Number: ");
		int num = sc.nextInt();

		int product = getProdOfNum(num);
		System.out.println("The product of even digits is: "+ product);

	}
}