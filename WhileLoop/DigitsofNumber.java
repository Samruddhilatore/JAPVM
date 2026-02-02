// Write a Java program to count the number of digits in any number.

// Write a Java program to calculate the sum of digits of any number.

//Write a Java program to calculate the product of digits of any number.

import java.util.Scanner;

class DigitsofNumber{
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int digit=sc.nextInt();
		int count=0;
		int sum=0;
		int prod=1;

		while(digit > 0){
			digit=digit/10; 
			count++;
			// sum=sum+digit;
			//prod=prod*count;
		}

		System.out.println("The number has "+count+" digits");
		// System.out.println("The product of digits is: "+prod);
	}
}