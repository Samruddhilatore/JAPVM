import java.util.Scanner;

class NumofdigitsinProd{
	static int getProdOfNum(int a){
		int prod = 1;
		while(a > 0){
			int rem = a%10;
				prod *= rem; 
			a=a/10;
		}
		return prod;
	}

	static int getProdDigitCount(int a){
		int count = 0;
		int product = getProdOfNum(a);

		while(product>0){
			int rev = product%10;
			count++;
			product=product/10;
		}
		return count;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Number: ");
		int num = sc.nextInt();

		int product = getProdDigitCount(num);
		System.out.println("The number of digit in product of number are "+ product);
	}
}