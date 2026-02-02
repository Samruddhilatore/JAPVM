import java.util.Scanner;

class Switch5{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter character: ");
		char input=sc.next().charAt(0);

		switch(input){
			case 'a' :
			System.out.print("VOWEL");
			break;

			case 'e' :
			System.out.print("VOWEL");
			break;

			case 'i' :
			System.out.print("VOWEL");
			break;

			case 'o' :
			System.out.print("VOWEL");
			break;

			case 'u' :
			System.out.print("VOWEL");
			break;

			default :
			System.out.print("CONSONANT");
		}
	}
}