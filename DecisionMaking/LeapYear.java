//Write a Java program to check whether a year is a leap year or not.
import java.util.Scanner;

class LeapYear{
	public static void main(String[] args) {
		int year;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the year");
		year = sc.nextInt();

		if(year%4 == 0){
			System.out.println("Year "+year+" is a leap year");
		}
		else{
			System.out.println("Year "+year+" is not a leap year");
		}
	}
}