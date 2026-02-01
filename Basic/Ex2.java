	class Ex2{
		public static void main(String[] args) {
			int days = 4536;

			int years = days / 365;
			int remainingdays = days % 365;

			int weeks = remainingdays / 7;
			int day = remainingdays % 7;

			System.out.println(years);
			System.out.println(weeks);
			System.out.println(day);
		}
	}