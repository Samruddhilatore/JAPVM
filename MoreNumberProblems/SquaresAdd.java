import java.util.Scanner;
class SquaresAdd{
	static int getSquareAddition(int a){
		int temp = a;
		int sum = 0;
		

		while(temp > 0){
			int rem = temp%10;
			int	square=rem*rem;
			
			sum=sum+square;
			temp=temp/10;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		int addition = getSquareAddition(num);
		System.out.println(addition);
	}
}
