import java.util.Scanner;

class LargeandSmallDigit{
	static int getLargeNum(int a){
		int large = 0;

		while(a!=0){
			int rem = a%10;
			if(rem>large){
				large = rem;
			}
			a=a/10;
		}
		return large;
	}

	static int getSmallNum(int a){
		int small=9;

		while(a!=0){
			int rem = a%10;
			if(rem<small){
				small = rem;
			}
			a=a/10;
		}
		return small;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		int largeDigit=getLargeNum(n);
		System.out.println("The largeDigit is: "+ largeDigit);
		int smallDigit=getSmallNum(n);
		System.out.println("The Small Digit is: "+ smallDigit);
	}
}