import java.util.Scanner;

class DigitsGreaterThen5{
	static int getDigitsGreaterThen5(int a){
		int count = 0;

		while(a > 0){
			int rem = a%10;
			if(rem>5){
				count++;
			}
			a=a/10;
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner  sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();

		int digits = getDigitsGreaterThen5(num);
		System.out.println("Digits greater than 5: "+digits);
	}
}