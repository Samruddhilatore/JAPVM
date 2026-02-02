class FindPairs{
	static void findPairs(int a[], int sum){
		for(int i = 0; i < a.length; i++){
			for(int j = i+1; j < a.length; j++){
				if(sum == a[i] + a[j]){
					System.out.println(a[i] + " " + a[j]);
				}
			}
		}
	}
	public static void main(String[] args) {
		int arr[] = {4, 8,12, 16};
		int target = 20;

		findPairs(arr,target);

	}
}