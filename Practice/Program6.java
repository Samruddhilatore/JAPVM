class Program6{
	static int shift(int a){
		int temp = a;
		int power = 1;

		while(temp > 9){
			power = power*10;
			temp= temp/10;
		}
		int first = a/power;
		int rest = a%power;

		return rest * 10 + first;
	}
	public static void main(String[] args) {
		int n = 10;
		System.out.print(shift(n));
	}
}