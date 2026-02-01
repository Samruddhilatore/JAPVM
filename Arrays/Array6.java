class Array6{
	static int getCount(int a[]){
		int count = 0;

		for(int i = 0; i <a.length; i++){
			count++;
		}
		return count;

	}
	static int[] getReverse(int a[]){
		int reverse[] = new int[getCount(a)];
		

		int index = 0;
		for(int i = a.length-1; i >= 0; i--){
				reverse[index] = a[i];
				index++;
		}
		return reverse;
	} 
	public static void main(String[] args) {
		int arr[] = {2,4,6,8,10};

		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}
		System.out.println();

		int reverse[]=getReverse(arr);
		for(int i=0;i<reverse.length;i++)
			System.out.print(reverse[i]+" ");
	}
}
