import java.util.Scanner;

class ArmStrong{
	static int getCountOfNum(int a){
		int count = 0;

		while(a>0){
			int rem = a%10;
			count++;
			a=a/10;
		}
		return count;
	}

	static boolean getArmStrongNumber(int a){
		int count = getCountOfNum(a);
		int sum = 0;
		int temp = a;

		 while (temp > 0) {
        int rem = temp % 10;
        int power = 1;

        for (int i = 1; i <= count; i++) {
            power *= rem;
        }

        sum += power;
        temp /= 10;
    }
    return a == sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		boolean isArmStrong = getArmStrongNumber(num);
		System.out.print(isArmStrong);
	}
}