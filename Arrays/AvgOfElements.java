class AvgOfElements{
	static int getCount(int a){
		int count = 0;

		while(a != 0){
			a/=10;
			count++;
		}
		return count;
	}

	static int getSum(int a){
		int sum = 0;

		while(a!=0){
			int rem = a%10;
			sum=sum+rem;
			a/=10;
		}
		return sum;

	}

	static double getAvgElements(int a[]){
		for(int i = 0; i < a.length; i++){
			int num = a[i];

			int sum=getSum(num);
			int count=getCount(num);

			a[i] = (double)sum/count;
		}
	}

	static void displayArray(int a[]){
		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] + " ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int arr[] = {123, 235, 6754, 3257, 54, 655};

		displayArray(arr);
		getAvgElements(arr);
		displayArray(arr);
	}
}