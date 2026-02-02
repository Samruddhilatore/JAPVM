//Write a Java program to print all natural numbers from 1 to n.
import java.util.Scanner;

class NaturalNumbers{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number: ");
		int n=sc.nextInt();

		for(int i=1;i<=n;i++){
			System.out.print(i+" ");
		}
	}
}