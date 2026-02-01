class Array1{
	static int getSum(int a[]){
		int sum = 0;

		for(int i = 0; i <a.length; i++){
			sum=sum+a[i];
		}
		return sum;
	}
	public static void main(String[] args) {
		int arr[] = {11,22,33,44,55};

		int sum=getSum(arr);
		System.out.print(sum);
	}
}