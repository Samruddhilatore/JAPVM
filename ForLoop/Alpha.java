//    Write a Java program to print all alphabets from a to z. - using while loop

import java.util.Scanner;

class Alpha{
	public static void main(String[] args) {
		// char alpha='a';

		for(char alpha='a';alpha<='z';alpha++){
			System.out.print(alpha+" ");
		}
		System.out.println();

		for(char alph='A';alph<='Z';alph++){
			System.out.print(alph+" ");
		}
	}
}