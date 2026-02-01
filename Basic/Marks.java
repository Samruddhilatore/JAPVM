class Marks{
	public static void main(String[] a){
		int sub1 = 67;
		int sub2 = 78;
		int sub3 = 89;
		int sub4 = 99;
		int sub5 = 73;

		double total = sub1 + sub2 + sub3 + sub4 + sub5;

		double avg = total/5.0;

		double percent = total/600 * 100;

		System.out.println(total);
		System.out.println(avg);
		System.out.println(percent);
	}
}