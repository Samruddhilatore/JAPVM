class SumOfDigits{
	static int getSum(int a){
		int sum = 0;

		while(a!=0){
			int rem = a%10;
			sum=sum+rem;
			a/=10;
		}
		return sum;
	}

	static void getElementSum(int a[]){
		for(int i = 0; i < a.length; i++){
			int num = a[i];

			int sum = getSum(num);

			a[i] = sum;
		}
	}

	static void displayArray(int a[]){
		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] + " ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		int arr[] = {123, 235, 6754, 3257};

		displayArray(arr);
		getElementSum(arr);
		displayArray(arr);
	}
}