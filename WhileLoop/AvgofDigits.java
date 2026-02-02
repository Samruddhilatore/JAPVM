//Average of all digits in a number

import java.util.Scanner;

class AvgofDigits{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		double count=0;
		double sum=0;
		int lastDigit;

		while(n>0){
				lastDigit=n%10;
				sum=sum+lastDigit;
				n=n/10;
				count++;
		}

		double avg=sum/count;
		System.out.println("The avg is: "+avg);
	}
}