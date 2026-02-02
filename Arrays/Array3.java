class Array3{
	static int getOddElementSum(int a[]){
		int sum = 0;

		for(int i = 0; i <a.length; i++){
			if(a[i]%2 != 0)
				sum=sum+a[i];
		}
		return sum;
	}
	public static void main(String[] args) {
		int arr[] = {11,22,33,44,55};

		int sum=getOddElementSum(arr);
		System.out.print(sum);
	}
}