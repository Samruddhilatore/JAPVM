import java.util.Scanner;

class RemovingaDigit{
	static int removeADigit(int a, int r){
		int result = 0;
        int place = 1;

		while(a>0){
			int rem = a%10;

			if(rem!=r){
				result = rem * place + result;
				place*=10;
			}
			a/=10;
		}
		return result;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		System.out.print("Enter a number to remove: ");
		int remove = sc.nextInt();

		int digitAfterRemoval=removeADigit(num, remove);
		System.out.print(digitAfterRemoval);

	}
}