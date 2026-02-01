import java.util.Scanner;

class StrongNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print(" Enter a number: ");
		int num = sc.nextInt();

		int temp = num;
		int sum = 0;

		while(num!=0){
			int rem = num%10;
			int fact = 1;
			
			for(int i = 1; i < rem; i++){
				fact = fact * i;
			}
			sum = fact + sum;
			num = num/10;

		}

		if(temp == sum){
			System.out.print("Strong number");
		}else{
			System.out.print("not a strong number");
		}
	}
}