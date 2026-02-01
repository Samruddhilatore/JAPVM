class Program7{
	static int shift(int a){
		int temp = a;
		int power = 1;
		int last = temp%10; //4

		while(temp > 9){
			power = power*10;
			temp= temp/10;
		}
		
		int rest = a%power;

		return last * power  + a/10;
	}
	public static void main(String[] args) {
		int n = 1234;
		System.out.print(shift(n));
	}
}