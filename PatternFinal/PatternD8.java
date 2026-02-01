class PatternD8{
	public static void main(String[] args) {
		int n = 5;

		for(int i = 1; i <= n; i++){
			for(int sp = 1; sp < i; sp++){
				System.out.print(" ");
			}
			for(int j = i; j <= n; j++){
				if(i%2 != 0){
					System.out.print((char)(64+i));
				}else{
					System.out.print((char)(96+i));
				}
			}
			for(int j = i; j < n; j++){
				if(i%2 != 0){
					System.out.print((char)(64+i));
				}else{
					System.out.print((char)(96+i));
				}
			}
			System.out.println();	
		}
		for(int i = n-1; i >= 1; i--){
				for(int sp = 1; sp < i; sp++){
					System.out.print(" ");
				}
			for(int j = i; j <= n ; j++){
				if(i%2 != 0){
					System.out.print((char)(64+i));
				}else{
					System.out.print((char)(96+i));
				}
			}
			for(int j = i; j < n; j++){
				if(i%2 != 0){
					System.out.print((char)(64+i));
				}else{
					System.out.print((char)(96+i));
				}
			}
			System.out.println();
		}
	}
}