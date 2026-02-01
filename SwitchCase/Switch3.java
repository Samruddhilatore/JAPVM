import java.util.Scanner;

class Switch3{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Character: ");
		char input=sc.next().charAt(0);
		char input2 = input.toLowerCase();

		switch(input){
			case 'A' : 
			System.out.print("Excellent");
			break;

			case 'B' : 
			System.out.print("Good");
			break;

			case 'C' : 
			System.out.print("Average");
			break;

			case 'D' : 
			System.out.print("Poor");
			break;

			case 'E' : 
			System.out.print("Fail");
			break;

			default : 
			System.out.print("Not defined");
			break;
		}
	}
}