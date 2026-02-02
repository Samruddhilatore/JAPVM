//  Write a Java program to calculate the sum of digits of any number.
//Write a Java program to calculate the product of digits of any number.
import java.util.Scanner;

class SumofDigits{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num=sc.nextInt();

		int sum = 0;
		int prod=1;

		for(;num>0;){
			int last = num%10;
			num=num/10;
			sum=sum+last;
			prod=prod*last;
		}
		System.out.println("Sum: "+sum);
		System.out.println("Prod: "+prod);
	}
}