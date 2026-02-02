import java.util.Scanner;

class EvenandOddSum{
	static int getEvenSum(int a){
		int sum = 0;

		while(a!=0){
			int rem = a%10;
			if(rem%2==0){
				sum=sum+rem;
			}
			a=a/10;
		}
		return sum;
	}

	static int getOddSum(int a){
		int sum = 0;

		while(a!=0){
			int rem = a%10;
			if(rem%2!=0){
				sum=sum+rem;
			}
			a=a/10;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();

		int evenNumSum = getEvenSum(n);
		System.out.println("The sum of even numbers is: "+evenNumSum);

		int oddNumSum = getOddSum(n);
		System.out.println("The sum of odd numbers is: "+oddNumSum);
	}
}