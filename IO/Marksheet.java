import java.util.Scanner;

class Marksheet{
	public static void main(String[] args) {
		int sub1;
		int sub2;
		int sub3;
		int sub4;
		int sub5;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter marks for sub1 ");
		sub1 = sc.nextInt();
		System.out.println("Enter marks for sub2 ");
		sub2 = sc.nextInt();
		System.out.println("Enter marks for sub3 ");
		sub3 = sc.nextInt();
		System.out.println("Enter marks for sub4 ");
		sub4 = sc.nextInt();
		System.out.println("Enter marks for sub5 ");
		sub5 = sc.nextInt();

		int totalMarks = sub1 + sub2 + sub3 + sub4 + sub5;

		double avg = totalMarks/5.0;

		double percentage = totalMarks/500.0 * 100;

		System.out.println("Sub1 marks:  " + sub1);
		System.out.println("Sub2 marks:  " + sub2);
		System.out.println("Sub3 marks:  " + sub3);
		System.out.println("Sub4 marks:  " + sub4);
		System.out.println("Sub5 marks:  " + sub5);

		System.out.println("Total Marks: " + totalMarks);
		System.out.print("Average:     " + avg);
		System.out.println("      Percentage: " + percentage + "%");
	}
}