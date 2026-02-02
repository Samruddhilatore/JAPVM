import java.util.Scanner;

class Switch4{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter color: ");
		String color=sc.next();

		switch(color){
			case "Red" : 
			System.out.print("Stop");
			break;

			case "Yellow" :
			System.out.print("Ready");
			break;

			case "Go" :
			System.out.print("Go");
			break;
		}		
	}
}