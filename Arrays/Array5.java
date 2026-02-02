class Array5{
	static int getSum(int a[]){
		int sum = 0;

		for(int i = 0; i <a.length; i++){
			sum=sum+a[i];
		}
		return sum;
	}

	static int getCount(int a[]){
		int count = 0;

		for(int i = 0; i <a.length; i++){
			count++;
		}
		return count;

	}

	static double getAvg(int a[]){
		int sum=getSum(a);
		int count = getCount(a);

		double avg = (double)sum/count;

		return avg;
	}

	static int[] getNumGreaterThanAvg(int a[]){
		int avgGreat[] = new int[getCount(a)];
		double avg = getAvg(a);

		int index = 0;
		for(int i = 0; i < a.length; i++){
			if(a[i] >= avg){
				avgGreat[index] = a[i];
				index++;
			}
		}
		return avgGreat;
	} 
	public static void main(String[] args) {
		int arr[] = {2,4,6,8,10};

		int avg[]=getNumGreaterThanAvg(arr);
		for(int i=0;i<avg.length;i++)
			System.out.print(avg[i]+" ");
	}
}