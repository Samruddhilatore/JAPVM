import java.util.Scanner;

class ReverseANumber{
	static int getNumReversed(int a){
		int sum = 0;

		while(a>0){
			int rem = a%10;
			sum=sum*10+rem;
			a=a/10;
		}
		return sum;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		int reversedNum = getNumReversed(num);
		System.out.print("The Original Number is: "+num+". The reversed Number is: "+reversedNum);	

	}
}