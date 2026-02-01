//Write a Java program to find the maximum between two numbers.
import java .util.Scanner;

class MaxNum{
	public static void main(String[] args) {
		int num1;
		int num2;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter num1 ");
		num1=sc.nextInt();
		System.out.println("Enter num2 ");
		num2=sc.nextInt();

		if(num1 > num2){
			System.out.println("The mmaximum Number is num1: "+num1);
		}
		if(num1 < num2){
			System.out.println("The mmaximum Number is num2: "+num2);
		}
		if(num1==num2){
			System.out.println("Both numbers are the same");
		}
	}
}