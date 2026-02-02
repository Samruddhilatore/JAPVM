// Write a Java program to print all natural numbers in reverse (from n to 1). - using while loop

import java.util.Scanner;

class NaturalNumbers1{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter number: ");
		int n = sc.nextInt();

		for(int i=1;i<=n;n--){
			System.out.print(n+" ");
		}
	}
}