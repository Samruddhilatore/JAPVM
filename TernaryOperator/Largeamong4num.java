import java.util.Scanner;

class Largeamong4num{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter num: ");
		int n1 = sc.nextInt();
		System.out.print("Enter num: ");
		int n2 = sc.nextInt();
		System.out.print("Enter num: ");
		int n3 = sc.nextInt();
		System.out.print("Enter num: ");
		int n4 = sc.nextInt();

		// if(n1>n2 && n1>n3 && n1>n4){
		// 	System.out.println("Large Number is: "+n1);
		// }
		// else if(n2>n3 && n2>n4){
		// 	System.out.println("Large Number is: "+n2);
		// }
		// else if(n3>n4){
		// 	System.out.println("Large Number is: "+n3);
		// }
		// else{
		// 	System.out.println("Large Number is: "+n4);
		// }

		int large = (n1>n2 && n1>n3 && n1>n4) ? n1 : (n2>n3 && n2>n4) ? n2 : (n3>n4) ? n3 : n4;
		System.out.println(large);
	}
}



//(n1>n2 && n1>n3 && n1>n4) ? n1 : (n2>n3 && n2>n4) ? n2 : (n3>n4) ? n3 : n4;
