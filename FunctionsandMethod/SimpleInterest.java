//  Write a  program to enter P, T, R and calculate Simple Interest.

import java.util.Scanner;

class SimpleInterest{
	static double getSimpleInterest(int a, int b, int c){
		int si = (a*b*c/100);
		return si;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Price: ");
		int price = sc.nextInt();

		System.out.println("Enter rate of interest: ");
		int rot = sc.nextInt();

		System.out.println("Enter Duration: ");
		int duration=sc.nextInt();

		double simpleInt = getSimpleInterest(price, rot, duration);
		System.out.println("The simple Interest is: "+simpleInt);
	}
}