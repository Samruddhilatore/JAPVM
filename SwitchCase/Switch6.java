import java.util.Scanner; 

class Switch6{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter message: ");
		String str = sc.next();

		switch(str){
			case  "Hi" :
			System.out.print("Hello");
			break;

			case  "Thankyou" :
			System.out.print("Welcome");
			break;

			case  "Bye" :
			System.out.print("Goodbye");
			break;

			default: 
			System.out.print("No valid message");
		}
	}
}