import java.util.Scanner;

class SameDigits{
	static void findDigitsifSame(int a){
		int temp = a;
		int lastDigit = a%10;
		while(temp>0){
			int rem=temp%10;
			
        if (rem != lastDigit) {
            System.out.println("Non Repeating Number");
            return;
        }

        temp /= 10;
    }

    System.out.println("Repeating Number");
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		 findDigitsifSame(num);
		

	}
}