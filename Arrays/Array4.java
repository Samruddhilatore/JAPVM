class Array4{
	static double getEvenAvg(int a[]){
		int count = 0;
		int sum = 0;

		for(int i = 0; i < a.length; i++){
			if(a[i] % 2 == 0){
				count++;
				sum=sum+a[i];
			}
		}
		double digit = sum /count;
		return digit;
	}

	static double getOddAvg(int a[]){
		int count = 0;
		int sum = 0;

		for(int i = 0; i < a.length; i++){
			if(a[i] % 2 != 0){
				count++;
				sum=sum+a[i];
			}
		}
		double digit = sum /count;
		return digit;
	}
	public static void main(String[] args) {
		int arr[] = {5,10,16,22,25};

		double sum=getEvenAvg(arr);
		System.out.println(sum);

		double sum1=getOddAvg(arr);
		System.out.print(sum1);
	}
}