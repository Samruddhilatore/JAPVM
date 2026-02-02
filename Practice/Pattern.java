class Pattern{
	public static void main(String[] args) {
		int n = 5;

		for(int i = 1; i <= n; i++){
			for(int j = 1; j <= n; j++){
				if(i==j || i % 2 != 0 && j %2 !=0||i+j==6){
					for(int k = 1; k <= n*n; k++){
						if(k <= n || k >= n*3 && k <= n*4 || k>n*4){
							System.out.print("*");
						}
					}else{
						for(int k = 1; k <= n*n; k++){
						System.out.print(" ");
					}
					}
				}
						
					
				}
				System.out.println();
			}
		}
	}
