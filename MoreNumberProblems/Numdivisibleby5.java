import java.util.Scanner;

class Numdivisibleby5{
	static int digitDivisibleBy5(int a){
		int count=0;

		while(a>0){
			int rem = a%10;
			if(rem%5==0){
				count++;
			}
			a=a/10;
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num = sc.nextInt();

		int count = digitDivisibleBy5(num);
		System.out.print(count);

	}
}