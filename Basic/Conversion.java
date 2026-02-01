//Two numbers are input through the keyboard into two
//locations C and D. Write a program to interchange the
//contents of C and D.


class Conversion{
	public static void main(String[] args) {
		int c = 65;
		int d = 54;

		c = c + d;
		d = c - d;
		c = c - d;

		System.out.println(c);
		System.out.println(d);
	}
}