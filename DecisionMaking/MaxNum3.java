// Write a Java program to find a maximum between three numbers.
import java .util.Scanner;

class MaxNum3{
	public static void main(String[] args) {
		int num1;
		int num2;
		int num3;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter num1 ");
		num1=sc.nextInt();
		System.out.println("Enter num2 ");
		num2=sc.nextInt();
		System.out.println("Enter num3 ");
		num3=sc.nextInt();

		if(num1>num2 && num1>num3){
			System.out.println("Num1 = "+num1+ " is greater among 3 numbers");
		}
		if(num2>num1 && num2>num3){
			System.out.println("Num2 = "+num2+ " is greater among 3 numbers");
		}
		if(num3>num1 && num3>num2){
			System.out.println("Num3 = "+num3+ " is greater among 3 numbers");
		}
	}
}