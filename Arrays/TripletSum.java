class TripletSum{
	static void getTripletSum(int a[], int sum){
		for(int i = 0;  i<a.length-2; i++){
			for(int j = i+1; j<a.length-1; j++){
				for(int k = i+2; k <a.length; k++){
					if( sum == a[i] + a[j] + a[k]){
						System.out.println(a[i] + " " + a[j]+" "+a[k]);
					}
				}
			}
		}
	}
	public static void main(String[] args) {
		int arr[] = { 3,6,9,12,15};
		int target = 30;

		getTripletSum(arr,target);
	}
}