// Write a Java program to find the sum of all odd numbers between 1 to n.

import java.util.Scanner;

class Odd{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int start=1;
		System.out.println("Enter end number: ");
		int end=sc.nextInt();

		System.out.println("Odd Numbers: ");
		while(start<=end){
			if(start%2!=0){
				System.out.print(start+ " ");
			}
			start++;
		}
	}
}