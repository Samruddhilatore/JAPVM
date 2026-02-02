class ReverseElements{
	static int getReverse(int a){
		int reverse = 0;

		while(a!=0){
			int rem = a%10;
			reverse=reverse*10+rem;
			a/=10;
		}
		 return reverse;
	}

	static void reverseElement(int a[]){
		for(int i = 0; i < a.length; i++){
			int num = a[i];
			int reverse = getReverse(num);

			a[i] = reverse;
		}
	}

	static void displayArrays(int a[]){
		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] +  " ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int arr[] = {123, 235, 6754, 3257, 54, 655};

		displayArrays(arr);
		reverseElement(arr);
		displayArrays(arr);
	}
}