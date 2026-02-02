class Array2{
	static int getSum(int a[]){
		int sum = 0;

		for(int i = 0; i <a.length; i++){
			sum=sum+a[i];
		}
		return sum;
	}

	static int getCount(int a[]){
		int count = 0;

		for(int i = 0; i <a.length; i++){
			count++;
		}
		return count;

	}

	static double getAvg(int a[]){
		int sum=getSum(a);
		int count = getCount(a);

		double avg = sum/count;

		return avg;
	}
	public static void main(String[] args) {
		int arr[] = {2,4,6,8,10};

		int sum=getSum(arr);
		System.out.println(sum);
		System.out.println(getAvg(arr));
	}
}