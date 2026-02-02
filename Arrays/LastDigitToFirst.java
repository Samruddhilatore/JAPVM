class LastDigitToFirst{
	static int getLastDigit(int a){
        int last = a%10;
        return last;
    }

    static int getPower(int num) {
        int power = 1;
        while (num >= 10) {
            power *= 10;
            num /= 10;
        }
        return power;
    }

    static void moveLastDigitToFirst(int a[]){
    	if(a == null) return;


    	for(int i = 0; i < a.length; i++){
    		int num = a[i];

    		int last = getLastDigit(num);
    		int power = getPower(num);
    		int remaining = num / 10;

    		a[i] = last*power + remaining;
    	}
    }

    static void displayArray(int a[]){

		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] + " ");
			}
            System.out.println();
	}

    public static void main(String[] args) {
		int arr[] = {123,234,345,4563,54,5};

		displayArray(arr);
        moveLastDigitToFirst(arr);
        displayArray(arr);
        
	}
}