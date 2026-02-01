import java.util.Scanner;

class Pattern2{

	static void getPattern(int n){
		int count = (n*(n+1))/2;
		for(int i = 1; i <=n; i++){
			for(int j = 1; j <= i; j++){
				System.out.print(count+"\t");
				count--;
			}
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