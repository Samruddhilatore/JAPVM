// import java.util.Scanner;

// class Practice{
// 	public static void main(String[] args) {
// 		Scanner sc = new Scanner(System.in);
// 		System.out.print("Enter Number: ");
// 		int num1=sc.nextInt();
// 		System.out.print("Enter Number: ");
// 		int num2=sc.nextInt();
// 		System.out.print("Enter Number: ");
// 		int num3=sc.nextInt();

// 		int res = num1<num2 && num1<num3 ? num1 : num2<num3 ? num2 : num3;
// 		System.out.println(res);
// 	}
// }

import java.util.Scanner;
class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

		System.out.println("Enter number: ");
		int n=sc.nextInt();
		
		int num=1;
		int prod = 1;

		while(prod<=10){
			int table = prod*n;
			System.out.println(table);
			prod++;
		}	
		
    }
}