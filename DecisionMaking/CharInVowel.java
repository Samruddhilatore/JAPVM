//Write a Java program to input any alphabet and check whether it is vowel or consonant.
import java.util.Scanner;

class CharInVowel{
	public static void main(String[] args) {
		char enterChar='B';

		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter alphabet: ");
		// enterChar = sc.next();

		if(enterChar=='a' || enterChar=='e' || enterChar=='i' || enterChar=='o' || enterChar=='u'){
			System.out.println("The alphabet is a vowel");
		}
		else{
			System.out.println("The alphabet is a consonant");
		}
	}
}