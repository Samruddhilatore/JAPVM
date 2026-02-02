// Write a Java program to count the number of digits in any number.

import java.util.Scanner;

class DigitsofNumber{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter Number: ");
		int num=sc.nextInt();
		int count=0;
		

		for(int i=1;num>0;i++){
			num = num/10;
			count++;
		}
		System.out.println(count);
	}
}



// while(digit > 0){
			// digit=digit/10; 
			// count++;