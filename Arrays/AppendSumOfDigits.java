class AppendSumOfDigits{
	static int getSum(int a){
		int sum = 0;

		while(a!=0){
			int rem = a%10;
			sum=sum+rem;
			a/=10;
		}
		return sum;
	}

	static int getCount(int a){
		int sum = getSum(a);
		int power = 1;

		while(sum != 0){
			sum/=10;
			power=power*10;;
		}
		return power;
	}

	static void appendSum(int a[]){
		for(int i = 0; i < a.length; i++){
			int num = a[i];
			int sum = getSum(num);
			int power = getCount(num);

			a[i] = num*power+sum; 
		}
	}

	static void displayArray(int a[]){
		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] + " ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		int arr[] = {123,235,6754,3257,64,2367,288,35,645,374,56};
		
		displayArray(arr);
		appendSum(arr);
		displayArray(arr);
	}
}