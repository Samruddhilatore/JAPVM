class ReverseK1{
	public static void main(String[] args) {
		int n = 5;

		for(int i = 1; i <= 2*n-1; i++){
			if(i <= n){
				for(int sp = i; sp > 1; sp--){
					System.out.print(" ");
				}
				for(int j = i; j <= n; j++){
					System.out.print("*");
				}
			}else{
				for(int sp = 2*n-i; sp > 1; sp--){
					System.out.print(" ");
				}
				for(int j = 1; j <= i-n+1; j++){
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
}