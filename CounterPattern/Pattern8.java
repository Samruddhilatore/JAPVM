import java.util.Scanner;

class Pattern8{
	static void getPattern(int n ){
		 int count = n * (n - 1) / 2 + 1;   // 11 when n = 5

    for (int i = 1; i <= n; i++) {
        int c = count + (i - 1);
        int diff = n;

        for (int j = 1; j <= i; j++) {
            System.out.print(c + "\t");
            c = c - diff;
            diff--;
        }
        System.out.println();
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num = sc.nextInt();

		getPattern(num);
	}
}