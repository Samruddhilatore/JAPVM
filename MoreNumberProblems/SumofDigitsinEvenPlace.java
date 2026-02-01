import java.util.Scanner;

class SumofDigitsinEvenplace{
	static int sumofEven(int a){
		int count=1;
		int sum = 0;

		while(a>0){
			int rem = a%10; //6
			count++;
			if(count%2==0){
				sum=sum+rem;
			}
			a=a/10;
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		int num = sc.nextInt();

		int sum=sumofEven(num);
		System.out.print("Sum of digits on even Places: "+ sum);

	}
}