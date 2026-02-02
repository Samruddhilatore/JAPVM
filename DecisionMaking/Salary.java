//gross salary
import java .util.Scanner;

class Salary{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter you basic Salary: ");
		double basicSalary=sc.nextDouble();

		if(basicSalary<=10000){
			double hra = basicSalary*20/100;
			double da = basicSalary*80/100;
			double grossSalary = basicSalary+hra+da;
			System.out.println("Basic Salary: "+basicSalary);
			System.out.println("The Gross Salary is: "+grossSalary);
		}
		else if(basicSalary<=20000 && basicSalary>10000){
			double hra1 = basicSalary*25/100;
			double da1 = basicSalary*90/100;
			double grossSalary1 = basicSalary+hra1+da1;
			System.out.println("Basic Salary: "+basicSalary);
			System.out.println("The Gross Salary is: "+grossSalary1);
		}
		else{
			double hra2 = basicSalary*30/100;
			double da2 = basicSalary*95/100;
			double grossSalary2 = basicSalary+hra2+da2;
			System.out.println("Basic Salary: "+basicSalary);
			System.out.println("The Gross Salary is: "+grossSalary2);
		}

	}
}