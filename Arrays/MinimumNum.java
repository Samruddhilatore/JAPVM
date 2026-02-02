class MinimumNum{
	static int findMin(int a[]){
		// if(a == null){
		// 	return;
		// }

		// if(a.length == 1)
		// 	return;

		int min = a[0];
		for(int i = 0; i <a.length; i++){
			if(min > a[i]){
				min=a[i];
			}
		}
		return min;
	}

	public static void main(String[] args) {
		int arr[] = { 11,2,3,5,6};

		System.out.print(findMin(arr));
	}
}