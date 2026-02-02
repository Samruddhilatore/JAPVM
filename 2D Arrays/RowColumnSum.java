class RowColumnSum{
	static void rowSum(int a[][]){
		for(int i = 0; i < a.length; i++){
			int sum = 0;
			for(int j = 0; j <a[i].length; j++){
				sum=sum+a[i][j];
			}
			System.out.println(sum);
		}
	}

	static void columnSum(int a[][]){
		for(int j = 0; j < a[0].length; j++){
			int sum = 0;
			for(int i =0; i < a.length; i++){
				sum=sum+a[i][j];
			}
			System.out.println(sum);
		}		
	}

	public static void main(String[] args) {
		int a[][] = {{1,2,3},{4,5,6},{7,8,9}};

		rowSum(a);
		columnSum(a);

		

	}
}