class ReplaceWithFirstDigit{
	static int getCount(int a){
		int count = 0;

		while(a != 0){
			a/=10;
			count++;
		}
		return count;
	}

	static int getPower(int a){
		int count = getCount(a);
		int power = 1;

		while(a >= 10){
			a/=10;
			power=power*10;;
		}
		return power;
	}

	static void replaceDigits(int a[]) {
        for (int i = 0; i < a.length; i++) {
            int power = getPower(a[i]);
            a[i] = a[i] / power;
        }
    }

	static void displayArray(int a[]){
		for(int i = 0; i < a.length; i++){
			System.out.print(a[i] + " ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int arr[] = {123,235,6754,3257,64,2367,288,35,645,374,56};

		displayArray(arr);
		replaceDigits(arr);
		displayArray(arr);
	}
}