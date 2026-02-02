class ShiftFirstToLast{
	static void firstToLastArray(int a[]){
		if(a == null || a.length == 1){
			return;
		}

		if(a.length == 2){
			int first = a[0];
			a[0] = a[1];
			a[1] = first;
		}

		int temp = a[0];
		for(int i = 0; i < a.length-1; i++){
			a[i] = a[i+1];
		}
		a[a.length - 1] = temp;
	}

	static void withoutThirdVariable(int a[]){
		if(a == null || a.length == 1){
			return;
		}

		if(a.length == 2){
			a[0] = a[0] + a[1];
			a[1] = a[0] - a[1];
			a[0] = a[0] - a[1];
		}

		for(int i = 0; i < a.length-1; i++){
			a[i] = a[i] + a[i+1];
			a[i+1] = a[i] - a[i+1];
			a[i] = a[i] - a[i+1];
		}
	}

	static void displayArray(int a[]){
		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] + " ");
		}
	}
	public static void main(String[] args) {
		int A[] = {10,20,30,40,50};

		firstToLastArray(A);
		displayArray(A);

		int B[] = {10,20,30,40,50};
		withoutThirdVariable(B);
		displayArray(B);

	}
}