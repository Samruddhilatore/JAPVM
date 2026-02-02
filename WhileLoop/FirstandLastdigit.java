//Write a Java program to find the first and last digit of any number.
//Write a Java program to find the sum of the first and last digit of any number.

import java.util.Scanner;

class FirstandLastdigit{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num=sc.nextInt();
		
		int last=num%10;
		int sum;

		int first=num;
		while(first>=10){
			first=first/10;
		// 	System.out.println("The last number is: "+last);
		    }
		sum=first+last;
		System.out.println("The first number is: "+first);
		System.out.println("The last number is: "+last);
		System.out.println("The sum is: "+sum);
	}
}