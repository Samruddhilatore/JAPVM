//Write a Java program to enter any number and print its reverse.
 import java.util.Scanner;

 class RevNumber{
 	public static void main(String[] args) {
 		Scanner sc = new Scanner(System.in);
 		System.out.println("Enter Number: ");
 		int num = sc.nextInt();
 		int rem=0;
 		int sum=0;

 		for(num;num>0;num=num/10){
 			rem=num%10;  //last digit
 			sum=sum*10+rem;//add tp sum
 			// num=num/10; //remove last digit

 		}
 		System.out.println("Reverse Number: "+sum);
 	}
 }