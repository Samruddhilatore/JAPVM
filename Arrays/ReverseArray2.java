class ReverseArray2{
	static void reverseArray(int a[]){
		int i = 0;
		int j = a.length-1;

		while(i<j){
			a[i] = a[i] + a[j];
			a[j] = a[i] - a[j];
			a[i] = a[i] - a[j];
			i++;
			j--;
		}
	}

	static void display(int a[]){
		for(int i = 0; i <a.length; i++){
			System.out.print(a[i] + " ");
		}
	}
	public static void main(String[] args) {
		int a[] = {1, 2, 3, 4, 5};

		reverseArray(a);
		display(a);
	}
}