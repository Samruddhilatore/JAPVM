import java.util.Scanner;

class ProdOfEven{
	static int getProdOfEven(int a){
		int prod = 1;
		while(a > 0){
			int rem = a%10;
			if(rem%2 == 0){
				prod *= rem; 
			}
			a=a/10;
		}
		return prod;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Number: ");
		int num = sc.nextInt();

		int product = getProdOfEven(num);
		System.out.println("The product of even digits is: "+ product);

	}
}