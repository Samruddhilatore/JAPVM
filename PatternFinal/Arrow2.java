class Arrow2{
	public static void main(String[] args) {
		int n = 5;

		for(int i = 1; i <= 2*n-1; i++){
			if(i <= n){
				for(int j = 1; j <= i; j++){
					System.out.print(i);
				}
			}else{
				for(int j = 2*n-i; j >= 1; j--){
					System.out.print(2*n-i);
				}
			}
			System.out.println();
		}
	}
}