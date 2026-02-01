class SwapFirstAndLast2{
	static void swap(int a[]){
		a[0] = a[0] + a[a.length-1];
		a[a.length-1] = a[0] - a[a.length-1];
		a[0] = a[0] - a[a.length-1];
	}

	static void displayArray(int a[]){
		for(int i = 0; i <a.length; i++){
			System.out.print(a[i] + " ");
		}
	}
	public static void main(String[] args) {
		int a[]= { 10, 20, 30,40,50};
		displayArray(a);
		System.out.println();
		swap(a);
		System.out.println("_____________");
		displayArray(a);
	}
}ystem.out.println("_____________");