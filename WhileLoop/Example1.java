// Write a Java program to print all natural numbers from 1 to n. - using while loop

import java.util.Scanner;

class Example1{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int start = 1;
		System.out.println("Enter the number: ");
		int n=sc.nextInt();

		while(start<=n){
			System.out.println(start+" ");
			start++;
		}
	}
}