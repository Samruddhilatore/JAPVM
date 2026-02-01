//Write a Java program to print all natural numbers in reverse (from n to 1). - using while loop

import java.util.Scanner;

class Example2{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter end number: ");
		int start= sc.nextInt();
		int n = 1;

		while(n <= start){
			System.out.print(start + " ");
			start--;
		}
	}
}