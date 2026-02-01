//    Write a Java program to print a multiplication table of any number.

import java.util.Scanner;

class Table{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number: ");
		int num = sc.nextInt();
		int prod=1;
		int res;

		for(int num1=1;prod<=10;prod++){
				res = prod*num;
				System.out.println(num+"x"+num1+"="+res);
		}
	}
}