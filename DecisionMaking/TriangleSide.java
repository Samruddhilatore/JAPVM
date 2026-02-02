////java program to input all sides of triangle and chevk whether triangle is valid or not
import java.util.Scanner;

class TriangleSide{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter side 1: ");
		double side1=sc.nextDouble();

		System.out.println("Enter side 2: ");
		double side2=sc.nextDouble();

		System.out.println("Enter side 3: ");
		double side3=sc.nextDouble();

		if(side1+side2>side3 || side2+side3>side1 || side1+side3>side2){
					System.out.println("The triangle is valid.");
		}
		else{
			System.out.println("The triangle is not valid");
		}

		//isoceles
		if(side1==side2 || side2==side3 || side1==side3){
			System.out.println("The triangle in isoceles triangle");
		}
		else if(side1!=side2 && side2!=side3){
			System.out.println("The traingle is scalene triangle");
		}
		else{
			System.out.println("The triangle is equilateral traingle");
		}
	}
}