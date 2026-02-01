class Program12{
	static int getLCM(int n, int m){
		int lcm=0;
		int small = n < m ? n : m;
		for(int i = 1; i <=small; i++){
			if( n%i==0 && m%i==0){
				lcm= i;
			}
		}
		return lcm;
	}
	public static void main(String[] args) {
		int n = 12;
		int m = 42;

		System.out.print(getLCM(n,m));
	}
}