class Program10{
	static int factors(int a){
		int sum = 0;
		for(int i = 1; i < a; i++){
			if(a%i==0)
				sum=sum+i;
		}
		return sum;
	}

	static boolean perfectNum(int n){
		int sum = factors(n);

		return sum == n;
	}
	public static void main(String[] args) {
		int n = 28;

		if(perfectNum(n)){
			System.out.print("Perfect Number");
		}else{
			System.out.print("Not a perfectNum");
		}
	}
}