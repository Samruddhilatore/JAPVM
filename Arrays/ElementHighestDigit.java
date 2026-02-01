class ElementHighestDigit{
	static int hightestDigit(int a){
		int highest = 0;

		while(a!=0){
			int rem = a%10;
			if(highest < rem){
				highest = rem;
			}
			a/=10;
		}
		return highest;
	}

	static void getHighestDigit(int a[]){
		for(int i = 0; i < a.length; i++){
			int num = a[i];
			int highest = hightestDigit(num);

			a[i] = highest;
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
		getHighestDigit(arr);
		displayArray(arr);
	}
}