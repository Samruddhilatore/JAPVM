class PatternD6{
	public static void main(String[] args) {
		int n = 5;

		for(int i = 1; i <= n; i++){
			for(int sp = 1; sp < i; sp++){
				System.out.print(" ");
			}
			for(int j = i; j <= n; j++){
				System.out.print(j);
			}
			for(int j = n-1; j >= i; j--){
				System.out.print(j);
			}
			System.out.println();
		}
		for(int i = n-1; i >=1 ; i--){
			for(int sp = i; sp > 1; sp--){
				System.out.print(" ");
			}
			for(int j = i; j <= n; j++){
				System.out.print(j);
			}
			for(int j = n-1; j >= i; j--){
				System.out.print(j);
			}
			System.out.println();
		}
	}
}