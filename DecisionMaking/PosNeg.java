//Write a Java program to check whether a number is negative, positive or zero.
import java.util.Scanner;

class PosNeg{
	public static void main(String[] args) {
		int num;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your number: ");
		num = sc.nextInt();

		if(num==0){
			System.out.println("The number is 0");
		}
		if(num>0){
			System.out.println("The number is positive " + num);
		}
		if(num<0){
			System.out.println("The number is negitive " + num);
		}
	}
}