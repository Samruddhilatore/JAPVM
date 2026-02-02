//Write a Java program to print a multiplication table of any number.

import java.util.Scanner;

class Tables{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number for it's table: ");
		int num=sc.nextInt();

		int start=1;

		while(start<=10){
			int table=num*start;
			System.out.println(num+" x "+start+" = "+ table);
			start++;
		}
	}
}