//Reverse a number

import java.util.Scanner;

class RevNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num=sc.nextInt();
		int sum=0;

		while(num!=0){
			int rem = num%10;
			sum=sum*10+rem;
			num=num/10;
		}
	System.out.print("reversed number: "+sum);
	// 	System.out.print("The reversed number is: "+rem);
	}
}