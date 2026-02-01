class EqualMatrix{
	static boolean equalMat(int a[][], int b[][]){
		for(int i = 0; i < a.length; i++){
			for(int j = 0; j < a.length; j++){
				if(a[i][j] != b[i][j]){
					return false;
				}
			}
		}
		return true;
	}

	static void display(int a[][]){
		for(int i = 0; i < a.length; i++){
			for(int j = 0; j <a[i].length; j++){
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		int a[][]={{1,2,3},{4,5,6},{7,8,9}};
		int b[][]={{1,2,3},{4,7,6},{7,8,9}};

		display(a);
		display(b);
		if(equalMat(a,b)){
			System.out.println("Is equal");
		}else{
			System.out.println("Is not equal");
		}

	}
}