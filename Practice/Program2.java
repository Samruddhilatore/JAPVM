class Program2{
	static int getFirstDigit(int a){
		int first = 0;

		while(a != 0){
			int rem=a10;
			first = rem;
			a/=10;
		}
		
		return first;
	}
	public static void main(String[] args) {
		int n = 2324;

		System.out.println(getFirstDigit(n));
	}
}
