class Program3{
	static int getsecLastDigit(int a){
		int last = 0;

		while( a!= 0){
			int rem = a%10;
			if(a >= 10 && a <= 99){
				last = rem;
			}
			a=a/10;
		}
		return last;
	}
	public static void main(String[] args) {
		int n = 12;

		System.out.println(getsecLastDigit(n));
	}
}
