import java.util.Scanner;

class TriangleAngle{
	public static void main(String[] args) {
		int angA;
		int angB;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter angle A ");
		angA = sc.nextInt();
		System.out.println("Enter angle B ");
		angB = sc.nextInt();

		int angC = 180 - (angA + angB);

		System.out.println("The thirs angle of the triangle ABC is " + angC);

	}
}