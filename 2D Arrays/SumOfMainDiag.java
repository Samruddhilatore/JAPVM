class SumOfMainDiag{
	static int sumOfMainDiag(int a[][]){
		int sum = 0;

		for(int i = 0; i < a.length; i++){
			for(int j = 0; j < a.length; j++){
				if(a[i] == a[j]){
					sum=sum+a[i][j];
				}
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		int a[][] = {{1,2,3},{4,5,6},{7,8,10}};

		int sum = sumOfMainDiag(a);
		System.out.println(sum);
	}
}