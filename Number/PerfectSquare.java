import java.util.Scanner;

class PerfectSquare{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		int temp=  num;
		
		int n = (int)(Math.sqrt(num));

		// for (int i = n; i>=1; i-- ) {
		// 	if(i * i == temp){
		// 		System.out.print("PerfectSquare");
		// 	}else{
		// 		System.out.print("Not a PerfectSquare");
		// 	}
		// 	break;
		// }

		if(n* n == num){
			System.out.print("PerfectSquare");
		}else{
			System.out.print("Not a PerfectSquare");
		}


	}
}