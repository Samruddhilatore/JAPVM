//	 Write a Java program to print all even numbers between 1 to 100. - using while loop

import java.util.Scanner;

class EvenNumbers{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int start=1;
		System.out.println("Enter end number: ");
		int end=sc.nextInt();

		System.out.println("Even Numbers: ");
		while(start<=end){
			if(start%2==0){
				System.out.print(start+ " ");
			}
			start++;
		}
		System.out.println();

		System.out.println("Odd Numbers: ");
		start=1;
			while(start<=end){
			if(start%2!=0){
				System.out.print(start+ " ");
				
			}
			start++;
		}
	}
}