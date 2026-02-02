import java.util.Scanner;

class ArmStrongNumber{
	static int countDigit(int num){
		int count = 0;
		while(num!=0){
			count++;
			num=num/10;
		}
		return count;
	}

	static boolean isArmStrong(int num){
		int power = countDigit(num);
		int temp = num;
		int sum = 0;
		while(num!=0){
			int rem = num%10;
			sum=sum+(int)Math.pow(rem, power);
			num=num/10;
		}
		return temp == sum;
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Number: ");
		int num = sc.nextInt();

		int countDigi=countDigit(num);
		
		boolean yesOrNo = isArmStrong(num);
		System.out.println(yesOrNo);
	}
}