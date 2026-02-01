import java.util.Scanner;

class StrongNumber{
	static boolean strongNumber(int a) {
    int temp = a;
    int sum = 0;

    while (temp > 0) {
        int rem = temp % 10;
        int fact = 1;   

        for (int i = 1; i <= rem; i++) {
            fact *= i;
        }

        sum += fact;
        temp /= 10;
    }
    return a == sum;
}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		int num = sc.nextInt();

		boolean strngNum = strongNumber(num);
		System.out.println("is Strong Number? "+ strngNum);
	}
}