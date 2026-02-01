//Palindrome of a number

import java.util.Scanner;

class Palindrome{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num=sc.nextInt();
		int digit=num;
		int sum=0;

		while(num!=0){
			int rem = num%10;
			sum=sum*10+rem;
			num=num/10;
		}


		if(digit==sum){
			System.out.println("The number "+digit+ " is a palindrome");
		}else{
			System.out.println("The number "+digit+ " is not a palindrome");
		}
		// System.out.print("reversed number: "+sum);
	// 	System.out.print("The reversed number is: "+rem);
	}
}