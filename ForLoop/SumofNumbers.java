// Write a Java program to find the sum of all natural numbers between 1 to n.

import java.util.Scanner;

class SumofNumbers{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Number: ");
		int num = sc.nextInt();
		int sum=0;

		for(int num2=1;num2<=num;num2++){
				sum=sum+num2;
	}
	System.out.println("Sum: "+sum);
}
}