class Practice1{
	static int sumOfMultiples(int a){
		int sum = 0;

		for(int i = 1; i < a; i++){
			if(i%3 == 0 || i%5 == 0){
				sum=sum+i;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		int a = 1000;

		int sum = sumOfMultiples(a);
		System.out.print(sum);
	}
}