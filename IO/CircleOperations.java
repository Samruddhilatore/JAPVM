import java.util.Scanner;

class CircleOperations{
	public static void main(String[] args) {
		double radius;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Radius = ");
		radius = sc.nextDouble();
 		
 		double diameter = radius * 2;

 		double circumference = 2 * 3.14 * radius * radius;

 		double area = 2 * 3.14 * radius;

 		System.out.println("The diameter of circle is      " + diameter);
 		System.out.println("The circumference of circle is " + circumference);
 		System.out.println("The area of circle is          " + area);
	}
}