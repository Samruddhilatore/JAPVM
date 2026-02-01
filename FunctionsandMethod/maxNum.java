import java.util.Scanner;

class maxNum{
	static void getMaxNum(int a, int b){
		if(a > b){
			System.out.println("Number 1 is bigger");
		}else{
			System.out.println("Number 2 is bigger");
		}
	}

	static void getMinNum(int a, int b){
		if(a < b){
			System.out.println("Number 1 is smaller");
		}else{
			System.out.println("Number 2 is smaller");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n1 = sc.nextInt();
		System.out.println("Enter another number: ");
		int n2 = sc.nextInt();

		getMaxNum(n1,n2);
		getMinNum(n1, n2);
	}
}