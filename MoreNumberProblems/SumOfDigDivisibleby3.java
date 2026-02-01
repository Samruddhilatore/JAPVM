import java.util.Scanner;

class SumOfDigDivisibleby3{
	static int getSumOfDigits(int a){
		int sum = 0;

		while(a>0){
			int rem = a%10;
			if(rem%3==0){
				sum=sum+rem;
			}
			a=a/10;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your number: ");
		int num = sc.nextInt();

		int sumofDigits = getSumOfDigits(num);
		System.out.print(sumofDigits);
	}
}