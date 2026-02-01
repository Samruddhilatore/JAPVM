class ReplaceWithFandL{
	static void replaceFirstAndLast(int a[]){
		for(int i = 0; i < a.length; i++){
			int num = a[i];
			int last = a[i]%10; //3

			while(num > 9){
				num = num/10; //1
			}
			a[i] = num*10+last;
		}
	}

	static void displayArrays(int a[]){
		for(int i = 0; i <a.length; i++){
			System.out.print(a[i] + " ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		int arr[] = {123, 235, 6754, 3257, 64};

		displayArrays(arr);
		replaceFirstAndLast(arr);
		displayArrays(arr);
	}
}