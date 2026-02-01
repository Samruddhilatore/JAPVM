class SumOfMinDiag{
	static int sumOfMinDiag(int a[][]){
		int sum = 0;

		for(int i = a.length - 1; i >= 0; i--){
			for(int j = a.length - 1; j >= 0; j--){
				if(a[i] == a[j]){
					sum=sum+a[i][j];
				}
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		int a[][] = {{1,2,3},{4,6,6},{7,8,9}};

		int sum = sumOfMinDiag(a);
		System.out.print(sum);
	}
}