class Number{
	public static void main(String[] a){
		int num = 1293;

		int unit = ((num%10)+1)%10;
		num = num/10;	

		int ten = ((num%10)+1)%10;
		num = num/10;

		int hun =  ((num%10)+1)%10;
		num = num/10;
		
		int th =  ((num%10)+1)%10;
		num = num/10;

		System.out.print(th);
		System.out.print(hun);	
		System.out.print(ten);
		System.out.print(unit);

	}
}