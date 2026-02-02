class PatternD7{
	public static void main(String[] args) {
		int n = 5;

		for(int i = n; i >= 1; i--){
			for(int sp = i; sp < n; sp++){
				System.out.print(" ");
			}
			for(int j = i; j >= 1; j--){
				System.out.print(j);
			}
			for(int j = 2; j <= i; j++){
				System.out.print(j);
			}
			System.out.println();
		}
		for(int i = 2; i <= n; i++){
			for(int sp = i; sp < n; sp++){
				System.out.print(" ");
			}
			for(int j = i; j >= 1; j--){
				System.out.print(j);
			}
			for(int j = 2; j <= i; j++){
				System.out.print(j);
			}
			System.out.println();
		}
	}
}