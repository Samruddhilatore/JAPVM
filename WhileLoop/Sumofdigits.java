import java.util.Scanner;

class Sumofdigits{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int digit=sc.nextInt();
		int lastDigit;
		
		int sum=0;

		while(digit<0){
			int rem = digit%10;
			sum=sum+rem;
		}

		if(digit == 0){
			sum=0;
		}

		while(digit > 0){
			lastDigit=digit%10;
			digit=digit/10;
			sum=sum+lastDigit;
		}
		System.out.println("The sum of all digits is: "+sum);
	}
}