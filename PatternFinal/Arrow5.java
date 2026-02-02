class Arrow5{
	public static void main(String[] args) {
		int n = 5; 

		for(int i = 1; i <= 2*n-1; i++){
			if(i <= n){
				for(int j = n; j > n-i; j--){
					System.out.print(j);
				}
			}else{
				for(int j = n; j >= i-n+1; j--){
					System.out.print(j);
				}
			}
			System.out.println();
		}
	}
}