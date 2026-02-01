//   Write a Java program to print all alphabets from a to z. - using while loop

class AtoZ{
	public static void main(String[] args) {
		char letter = 'A';

		while(letter<='Z'){
			System.out.print(letter+" ");
			letter++;
		}
		System.out.println();

		char letter1='a';
		while(letter1<='z'){
			System.out.print(letter1+" ");
			letter1++;
		}
}

}