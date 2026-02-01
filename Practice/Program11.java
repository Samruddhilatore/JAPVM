class Program11{
	static boolean StrongNum(int a){
		int temp = a;
		int sum = 0;
		

		while( temp!=0){
			int rem = temp%10;
			int fact = 1;
			for(int i = rem; i >= 1; i--){
				fact=fact*i;
			}
			sum=sum+fact;
			temp/=10;
		}
		return a == sum;
	}
	public static void main(String[] args) {
		int n = 145;

		boolean str=StrongNum(n);
		System.out.print(str);
	}
}