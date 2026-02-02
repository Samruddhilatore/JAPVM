//marksheet

import java.util.Scanner;

class Grade{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Physics marks: ");
		byte physics=sc.nextByte();

		System.out.println("Enter Chemistry marks: ");
		byte chemistry=sc.nextByte();

		System.out.println("Enter Biology marks: ");
		byte biology=sc.nextByte();

		System.out.println("Enter Mathematics marks: ");
		byte mathematics=sc.nextByte();

		System.out.println("Enter Computer marks: ");
		byte computer=sc.nextByte();

		int totalMarks = physics+chemistry+biology+mathematics+computer;
		double percentage = totalMarks/500.0 * 100;

		System.out.println("Physics     : "+physics);
		System.out.println("Chemistry   : "+chemistry);
		System.out.println("Biology     : "+biology);
		System.out.println("Mathematics : "+mathematics);
		System.out.println("Computer    : "+computer);
		System.out.println("------------------------------");
		System.out.println("Total Marks : "+totalMarks);

		if(percentage>= 90 && percentage<=100){
			System.out.println("Grade A");
		}
		else if(percentage>= 80 && percentage<90){
			System.out.println("Grade B");
		}
		else if(percentage>= 70 && percentage<80){
			System.out.println("Grade C");
		}
		else if(percentage>= 60 && percentage<70){
			System.out.println("Grade D");
		}
		else if(percentage>= 50 && percentage<60){
			System.out.println("Grade E");
		}
		else{
			System.out.println("Grade F | Fail");
		}
	}
}