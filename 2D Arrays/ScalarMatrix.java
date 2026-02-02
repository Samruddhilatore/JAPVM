class ScalarMatrix{
	static boolean scalarMat(int a[][]){
		int n = a.length;
		int diagonalValue=a[0][0];

		for(int i = 0; i < n; i++){
			for(int j = 0; j < n; j++){
				if(i != j && a[i][j] != 0){
					return false;
				}
				if(i == j && a[i][j] != diagonalValue){
					return false;
				}
			}
		}
		return true;
	}

	static void display(int a[][]){
		for(int i = 0; i < a.length; i++){
			for(int j = 0; j < a[i].length; j++){
				System.out.print(a[i][j]);
			}
			System.out.println();
		}

	}
	public static void main(String[] args) {
		int a[][]={{1,9},{0,1}};

		display(a);
		if(scalarMat(a)){
			System.out.print("Is a scalar Matrix");
		}else{
			System.out.print("Is not a scalar Matrix");
		}
	}
}