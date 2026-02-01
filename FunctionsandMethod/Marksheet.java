// Write a  program to enter marks of five subjects and calculate total, average and percentage.
import java.util.Scanner;

class Marksheet{
	static int totalMarks(int a, int b, int c, int d, int e){
		return a+b+c+d+e;
			}

	static double getAverage(int a, int b, int c, int d, int e){
		int total=totalMarks(a,b,c,d,e);
		double average = total/5;
		return average;
	}
	
	static double getPercentage(int a, int b, int c, int d, int e) {
    	int total = totalMarks(a, b, c, d, e);
    	double percentage = (total / 500.0) * 100;
    	return percentage;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Marks of physics: ");
		int physics=sc.nextInt();

		System.out.println("Enter Marks of chemistry: ");
		int chemistry=sc.nextInt();

		System.out.println("Enter Marks of biology: ");
		int biology=sc.nextInt();

		System.out.println("Enter Marks of mathematics: ");
		int mathematics=sc.nextInt();

		System.out.println("Enter Marks of computer: ");
		int computer=sc.nextInt();

		int markstotal = totalMarks(physics, chemistry, biology, mathematics, computer);
		System.out.println("Total Marks out of 500: "+markstotal);

		double percent = getPercentage(physics, chemistry, biology, mathematics, computer);
		System.out.println("Percentage: "+percent);

		double average = getAverage(physics, chemistry, biology, mathematics, computer);
		System.out.println("Average: "+average);
	}
}