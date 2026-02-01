import java.util.Scanner;

class TriArea{
	public static void main(String[] args) {
		int base;
		int height;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter base ");
		base=sc.nextInt();
		System.out.println("Enter height ");
		height= sc.nextInt();

		int area=(base * height) / 2;

		System.out.println("The area of given Triangle is " + area);
	}
}