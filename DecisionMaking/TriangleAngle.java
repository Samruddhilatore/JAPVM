//java program to input all angles of triangle and chevk whether triangle is valid or not
import java.util.Scanner;

class TriangleAngle{
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Angle A: ");
		double angA=sc.nextDouble();

		System.out.println("Enter Angle B: ");
		double angB=sc.nextDouble();

		System.out.println("Enter Angle C: ");
		double angC=sc.nextDouble();

		if(angA+angB+angC == 180){
			System.out.println("The triangle is valid");
		}
		else{
			System.out.println("The triangle is not valid");
		}
		//equilateral
		if(angA==angB && angB==angC && angA==angC){
			System.out.println("Triangle is an equilateral triangle");
		}
		else{
			System.out.println("Triangle is not an equilateral triangle");
		}

		
	}
}