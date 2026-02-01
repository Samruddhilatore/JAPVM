// Array Case 8: Shift Last Element to First
// WAP to shift last element to first from array.
//  Example Input:
// input: {10,20,30,40,50}
// output:{50,10,20,30,40}

class ShiftLastEleToFirst{
	static void shiftLastToFirst(int a[]){
		if(a == null || a.length == 1){
			return;
		}

		if(a.length == 2){
			int first = a[0];
			a[0] = a[1];
			a[1] = first;
		}

		int temp = a[a.length-1];
		for(int i = a.length-1; i > 0; i--){
			a[i] = a[i-1];
		}
		a[0]=temp;
	}

	static void withoutThirdVariable(int a[]){
		if(a == null || a.length == 1){
			return;
		}

		if(a.length == 2){
			int first = a[0];
			a[0] = a[1];
			a[1] = first;
		}

		for(int i = 0; i < a.length-1; i++){
			a[i] = a[i] + a[a.length-1];
			a[a.length-1] = a[i] - a[a.length-1];
			a[i] = a[i] - a[a.length-1];
		}
	}

	static void displayArray(int a[]){
		for(int i = 0; i < a.length; i++){
			System.out.println(a[i] + " ");
		}
	}
	
	public static void main(String[] args) {
		int A[] = {10,20,30,40,50};
		displayArray(A);
		System.out.println("--------------");
		shiftLastToFirst(A);
		System.out.println("--------------");
		displayArray(A);

		System.out.println("--------------");
		System.out.println("--------------");


		int B[] = {10,20,30,40,50};
		displayArray(B);
		System.out.println("--------------");
		withoutThirdVariable(B);
		System.out.println("--------------");
		displayArray(B);
	}
}