class Ex{
	public static void main(String[] args) {
		int secs = 23407;

		double hours = secs / 3600; 
		double remainingSecs = secs % 3600; 

		double minutes = remainingSecs / 60;
		double sec = remainingSecs % 60;

		System.out.println("Hours:" + hours);
		System.out.println("Minutes:" + minutes);
		System.out.println("Seconds:" + sec);
	}
}