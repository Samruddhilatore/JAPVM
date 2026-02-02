import java.util.Scanner;

class ArmStrong{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print(" Enter a number: ");
		int num = sc.nextInt();
		int temp = num;
		int power = 0;

		

		while(temp > 0){
			temp = temp/10;
			power++;
		}

		int res = 0;
		int y = power; 
		temp = num;

		while(temp != 0){
			int x = temp%10;
			int sum = 1;
			y = power;

				while(y>=1){
					sum = sum*x;
					y--;
				}
				sum = res+sum;
		        temp= temp/10;
			
		}


		if(num == sum){
			System.out.println("Armstrong Number");
		}else{
			System.out.println("Not an Armstrong Number");
		}
		// System.out.println(count);
		// int power = count;

		
	}
}