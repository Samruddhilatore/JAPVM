class Progam5{
	static int count(int m){
		int count=0;

		while(m != 0){
			m/=10;
			count++;
		}
		return count;
	}
	static int append(int n, int m){
		int count = count(m);
		int power = 1;

		while( count > 0){
			power = power * 10;
			count--;
		}
		// return n * power + sum;
		return n * power + m;
	}
	public static void main(String[] args) {
		int n = 99;
		int m = 451;

		System.out.print(append(n,m));
	}
}