class Swap{
	public static void main(String[] a){
		int num1 = 11;
		int num2 = 22;

		num1 = num1 + num2;
		num2 = num1 - num2;
		num1 = num1 - num2;

		System.out.println(num1);
		System.out.print(num2);
	}
}