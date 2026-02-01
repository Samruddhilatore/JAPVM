import java.util.Scanner;

class RectPeri{
	public static void main(String[] args) {
		int length;
		int breadth;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Length ");
		length=sc.nextInt();
		System.out.println("Enter breadth ");
		breadth=sc.nextInt();

		int peri = 2 * (length + breadth);
		int area = length * breadth;

		System.out.println("The perimeter of Rectangle is " + peri);
		System.out.println("The area of Rectangle is      " + area);
	}
}