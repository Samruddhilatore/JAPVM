//degree to radian
import java.util.Scanner;

class degtorad{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Angle A: ");
		double angA=sc.nextDouble();

		System.out.println("Enter Angle B: ");
		double angB=sc.nextDouble();

		System.out.println("Enter Angle C: ");
		double angC=sc.nextDouble();

		angA *= 180/3.14;
		angB *= 180/3.14;
		angC *= 180/3.14;

		System.out.println("degree to radian conversion");
		System.out.println(angA);
		System.out.println(angB);
		System.out.println(angC);
	}
}