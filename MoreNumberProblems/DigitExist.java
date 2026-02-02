import java.util.Scanner;

class DigitExist{
	static boolean findDigit(int a, int d){
		while(a!=0){
			int rem = a%10;
			if(rem == d){
				return true;
			}
			a=a/10;
		}
		return false;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		System.out.print("Enter a digit to find: ");
		int digi = sc.nextInt();

		boolean digiexist=findDigit(num, digi);
		System.out.println("Digit Exist? : "+digiexist);
	}
}