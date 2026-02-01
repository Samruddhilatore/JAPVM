import java.util.Scanner;

class PerfectNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print(" Enter a number: ");
		int num = sc.nextInt();

		int temp = num;
		int sum = 0;

		for(int i = 1; i < temp; i++){
			if(temp%i == 0){
				System.out.println("Factors "+ i);
				sum = sum + i;
			}
		}

		if(temp == sum){
			System.out.println("Perfect  Number");
		}else{
			System.out.println("Not an Perfect Number");
		}	
	}
}