class ReverseK2{
	public static void main(String[] args) {
		int n = 5;

		for(int i = 1; i <= 2*n-1; i++){
			if(i <= n){
				for(int sp = i; sp > 1; sp--){
					System.out.print(" ");
				}
				for(int j = i; j <= n; j++){
					System.out.print(i);
				}
			}else{
				for(int sp = 2*n-i; sp > 1; sp--){
					System.out.print(" ");
				}
				for(int j = 1; j <= i-n+1; j++){
					System.out.print(2*n-i);
				}
			}
			System.out.println();
		}
		System.out.println("---------------------------");
		for(int i = 1; i <= 2*n-1; i++){
			if(i <= n){
				for(int sp = i; sp > 1; sp--){
					System.out.print(" ");
				}
				for(int j = i; j <= n; j++){
					if(i % 2 != 0){
						System.out.print((char)(i + 64));
					}else{
						System.out.print((char)(i + 96));
					}
				}
			}else{
				for(int sp = 2*n-i; sp > 1; sp--){
					System.out.print(" ");
				}
				for(int j = 1; j <= i-n+1; j++){
					if(i % 2 != 0){
						System.out.print((char)( 2*n-i+ 64));
					}else{
						System.out.print((char)(2*n-i + 96));
					}
				}
			}
			System.out.println();
		}
	}
}