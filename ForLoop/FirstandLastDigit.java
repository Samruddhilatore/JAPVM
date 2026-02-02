//Write a Java program to find the first and last digit of any number.
//    Write a Java program to find the sum of the first and last digit of any number.

import java.util.Scanner;

class FirstandLastDigit {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

		System.out.println("Enter Number: ");
		int num=sc.nextInt();
        int last = num % 10;
        int first = num;

        for (; first >= 10; first = first / 10) {
            // loop reduces number to single digit
        }

        int sum = first+last;
        System.out.println("First digit: " + first);
        System.out.println("Last digit : " + last);
        System.out.println("Sum        : " + sum);
    }
}

