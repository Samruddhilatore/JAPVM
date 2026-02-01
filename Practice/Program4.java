class Program4{
	static int getSum(int n){
		int sum = 0;

		while(n != 0){
			int rem = n%10;
			sum=sum+rem;
			n/=10;
		}
		return sum;
	}
	static int count(int n){
		int count=0;

		while(n != 0){
			n/=10;
			count++;
		}
		return count;
	}
	static int append(int n){
		int sum = getSum(n);
		int count = count(n);
		int power = 1;

		while( count > 0){
			power = power * 10;
			count--;
		}
		// return n * power + sum;
		return sum * power + n;
	}
	public static void main(String[] args) {
		int n = 99;

		System.out.print(append(n));
	}
}