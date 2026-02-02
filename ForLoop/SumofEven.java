//  Write a Java program to find the sum of all even numbers between 1 to n.

import java.util.Scanner;

class SumofEven{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number: ");
		int num=sc.nextInt();
		int sum=0;

		for(int num1=1;num1<=num;num1++){
			if(num1%2==0){
				sum=sum+num1;
			}
		}
		System.out.println("Sum "+sum);

		int sum1=0;
		for(int num1=1;num1<=num;num1++){
			if(num1%2!=0){
				sum1=sum1+num1;
			}
		}
		System.out.print("Sum "+sum1);
	}
}