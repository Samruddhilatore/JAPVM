import java.util.Scanner;

class SumofEvenNumber{
	static boolean getEven(int a){
		int last = a%10;
		if(last%2==0){
			return true;
		}
		return false;
	}

	static int sumofDigit(int a){
		boolean res = getEven(a);
		int sum = 0;
		if(res == true){
			while(a > 0){
				int rem = a%10;
				sum=sum+rem;
				a=a/10;
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Number: ");
		int num = sc.nextInt();

		boolean evenOrNot=getEven(num);
		System.out.println("Is number even: "+evenOrNot);
		
		int sumofEven = sumofDigit(num);
		System.out.println("Sum of even: "+sumofEven);

	}
}