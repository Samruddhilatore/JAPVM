//Write a Java program to find the sum of all natural numbers between 1 to n.
 import java.util.Scanner;

 class SumofNaturalNum{
 	public static void main(String[] args) {
 		int start = 1;
 		int sum = 0;

 		Scanner sc = new Scanner(System.in);
 		System.out.println("Enter the Range: ");
 		int end = sc.nextInt();

 		while(start<=end){
 			if(start%2==0){
 				sum=start+sum;
 				}
 				start++;
 		}
 		System.out.println(sum);
 	}
 }