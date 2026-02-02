import java.util.Scanner;

class PerfectNumber{
	static boolean getperfectNum(int a){
		int temp = a;
		int sum = 0;
		for(int i = 1; i <= a/2; i++){
			if(a%i == 0){
				sum += i;
			}
		}
		if(temp == sum){
			return true;
		}
		return false;
	}
	// static int perfectNum(int a){
	// 	int factors = factorsOfNum(a);

	// }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		boolean perNum = getperfectNum(num);
		System.out.print("Is it a perfect Number "+perNum);
	}
}