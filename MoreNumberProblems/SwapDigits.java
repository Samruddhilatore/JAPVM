import java.util.Scanner;

class SwapDigits{
	static int swapDigi(int a){
		int temp = a;
		int last = temp%10;

		int div = 1;
        while (temp >= 10) {
            temp /= 10;
            div *= 10;
        }
        int first = temp;

        int middle = (a % div) / 10;

        return last * div + middle * 10 + first;
	}

	public static void main(String[] args) {
		Scanner  sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();

		int digits = swapDigi(num);
		System.out.println("After Swapping: "+digits);
	}
}