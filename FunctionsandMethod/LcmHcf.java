import java.util.Scanner;

class LcmHcf{
	static int getHcf(int a , int b){
		int res = 0;

		int small = a < b ? a : b;

		for(int i = 1; i <= small; i++){
			if(a%i == 0 && b%i == 0){
				res = i;
			}
		}
		return res;
	}

	static int getLcm(int a, int b){
		int hcf = getHcf(a,b);

		int lcm = a*b/hcf;
		return lcm;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n1 = sc.nextInt();

		System.out.println("Enter a number: ");
		int n2 = sc.nextInt();

		int hcf = getHcf(n1,n2);
		System.out.println("The HCF is: "+ hcf);

		int lcm = getLcm(n1,n2);
		System.out.println("The LCM is: " + 				lcm);


	}
}