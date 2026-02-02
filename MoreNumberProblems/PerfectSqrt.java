import java.util.Scanner;

class PerfectSqrt{
	static boolean getPerfectSqrt(int a){
		int temp = a;
		for(int i = 1; i<a/2; i++){
			int check = i*i;
			if(check == temp){
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		boolean res = getPerfectSqrt(num);
		System.out.print(res);
	}
}