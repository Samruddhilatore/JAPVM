//factorial of a number

import java.util.Scanner;

class Factorial{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number: ");
		int num=sc.nextInt();
		int val=1;
		
		

		while(num>0){
			val=num*val;
			num--;
		}
		System.out.println(val);
}	
}
