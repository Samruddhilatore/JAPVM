class FirstDigitToLast{
    static int getFirstDigit(int a){
        while (a >= 10) {
            a /= 10;
        }
        return a;
    }

    static int getPower(int num) {
        int power = 1;
        while (num >= 10) {
            power *= 10;
            num /= 10;
        }
        return power;
    }

	static void displayArray(int a[]){

		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] + " ");
			}
            System.out.println();
	}

	 static void moveFirstDigitToLast(int a[]) {
        for (int i = 0; i < a.length; i++) {
            int num = a[i];

            int first = getFirstDigit(num);
            int power = getPower(num);
            int remaining = num % power;

            a[i] = remaining * 10 + first;
        }
    }


	public static void main(String[] args) {
		int arr[] = {123,234,345,4563,54};

		displayArray(arr);
        moveFirstDigitToLast(arr);
        displayArray(arr);
        
	}
}