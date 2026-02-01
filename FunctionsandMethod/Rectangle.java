// Write a  program to enter the length and breadth of a rectangle and find its perimeter.
// Write a  program to enter the length and breadth of a rectangle and find its area.
import java.util.Scanner;

class Rectangle{

	static int getAreaofRect(int a, int b){
		return a*b;
	}

	static int getPerimeterofRect(int a, int b){
		int peri = 2 * (a + b);
		return peri;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter length of rectangle: ");
		int length = sc.nextInt();

		System.out.print("Enter breadth of rectangle: ");
		int breadth = sc.nextInt();

		int area = getAreaofRect(length, breadth);
		System.out.println("Area of rectangle: "+ area);

		int peri = getPerimeterofRect(length, breadth);
		System.out.println("Perimeter of Rectangle: "+peri);

	}
}