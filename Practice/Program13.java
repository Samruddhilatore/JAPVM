class Program13{
	static int multi(int a){
		int num = 0;

		while(a!=0){
			int rem=a%10;
			int mul = rem*2;
			num=num*10+mul;
			a/=10;
		}
		return num;
	}

	static int reverse(int a){
		int num = multi(a);
		int rev = 0;
		while(num!=0){
			int rem=num%10;
			rev=rev*10+rem;
			num/=10;
		}
		return rev;
	}
	public static void main(String[] args) {
		int n = 1234;
		System.out.print(reverse(n));
	}
}