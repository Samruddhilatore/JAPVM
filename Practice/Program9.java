class Program9{
	static int count(int a){
		int count = 0;

		while(a!=0){
			a/=10;
			count++;
		}
		return count;
	}

	static boolean ArmStrong(int a){
		int temp = a;
		int count = count(a);
		int sum=0;

		while( a != 0){
			int rem = a%10;
			int power = 1;
			for(int i = 1; i <=count; i++){
				power = rem*power;
			}
			sum=sum+power;
			a/=10;
		}
		return sum == temp; 
	}
	public static void main(String[] args) {
		int n = 153;

		if(ArmStrong(n)){
			System.out.print("ArmStrongNum");
		}else{
			System.out.print("Not ArmStrongNum");
		}
	}
}