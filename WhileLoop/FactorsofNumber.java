//print all factors of number

import java.util.Scanner;

class FactorsofNumber{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter number: ");
	int num=sc.nextInt();
	int num1=1;

	int rem;

	while(num1<=num){
		rem = num%num1;
		if(rem==0){
				System.out.println("Factors are: "+num1);
		}
		num1++;
	}
	}
}