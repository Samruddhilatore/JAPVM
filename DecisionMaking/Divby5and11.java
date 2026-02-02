//    Write a Java program to check whether a number is divisible by 5 and 11 or not.
import java.util.Scanner;

class Divby5and11{
	public static void main(String[] args) {
		int num;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		num=sc.nextInt();

		if(num%5 == 0){
			System.out.println("The number " +num+" is divisible by 5.");
		}
		if(num%11 == 0){
			System.out.println("The number " +num+" is divisible by 11.");
		}
		if(num%5 != 0 && num%11 != 0){
			System.out.println("Number is not divisible by 5 or 11");
		}
	}
}