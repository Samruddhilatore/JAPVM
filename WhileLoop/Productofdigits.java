import java.util.Scanner;

class Productofdigits{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int digit=sc.nextInt();
		int lastDigit;
		
		int prod=1;
		if(digit == 0){
			prod=0;
		}


		while(digit > 0){
			lastDigit=digit%10;
			digit=digit/10;
			prod=prod*lastDigit;
		}
		System.out.println("The product of all digits is: "+prod);
	}
}