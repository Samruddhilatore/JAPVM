import java.util.Scanner;

class Pattern4{

	static void getPattern(int n){
		int count = (n*(n+1))/2;
		for(int i = 1; i <= n; i++){
			int c = count;
			for(int j = 1; j <=i; j++){
				System.out.print(c+"\t");
				c++;
			}
			count= count-i-1;
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		getPattern(num);
	}
}