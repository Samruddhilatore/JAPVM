//power of number
import java.util.Scanner;

class PowerofNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number: ");
		int number = sc.nextInt();

		System.out.println("Enter Power: ");
		int power = sc.nextInt();

		int val=1;

		while(power>=1){
			val = val*number;
			power--;
		}
		System.out.println("The power is: "+val);

	}
}