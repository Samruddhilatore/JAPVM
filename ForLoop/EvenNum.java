//   Write a Java program to print all even numbers between 1 to 100. - using for
//    Write a Java program to print all odd numbers between 1 to 100

import java.util.Scanner;

class EvenNum{
	public static void main(String[] args) {
		// int num1=100;
		// int num2=1;
			System.out.println("Even Number");
		for(int num=1; num<=100;num++){
			if(num%2==0){
				System.out.print(num+" ");
			}
		}
		System.out.println();

		System.out.println("Odd Number");
		for(int num=1; num<=100;num++){
			if(num%2!=0){
				System.out.print(num+" ");
			}
		}
	}
	}
