class Parogram1{
	static int getSecondLastDigit(int a){
		a=a/10;
		int s = a%10;

		return s;
	}
	public static void main(String[] args) {
		int n = 64346;

		System.out.println(getSecondLastDigit(n));
	}
}