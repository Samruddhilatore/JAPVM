class Program8{
	static boolean isPrime(int a){
		boolean flag = true;

		if( a <= 1){
			flag = false;
		}

		for(int i = 2; i <= a/2; i++){
			if(a % i == 0){
				flag = false;
			}
		}
		return flag;
	}
	public static void main(String[] args) {
		int n=0;

		if(isPrime(n)){
			System.out.print("Prime Num");
		}else{
			System.out.print("Not Prime Num");
		}
	}
}