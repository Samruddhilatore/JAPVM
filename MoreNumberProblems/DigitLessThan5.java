import java.util.Scanner;

class DigitLessThan5{
	static int getdigitLessThan5(int a){
		int count=0;

		while(a>0){
			int rem = a%10;
			if(rem<5){
				count++;
			}
			a=a/10;
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		int num = sc.nextInt();

		int n = getdigitLessThan5(num);
		System.out.print("Digits less than 5 are: "+n);
	}
}