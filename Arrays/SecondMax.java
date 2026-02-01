import java.util.Scanner;
class SecondMax{
	static int getSecondMax(int a[]){
		int max = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;

		for(int i = 0; i < a.length; i++){
			if(a[i] > max){
				secondMax = max;
				max = a[i];
			}else if(a[i] > secondMax && a[i] != max) {
                secondMax = a[i];
            }
		}
		return secondMax;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			int arr[]=new int[5];

			System.out.print("Enter elements");
			for(int i = 0; i < arr.length; i++){
				arr[i] = sc.nextInt();
			}

			int secondMax = getSecondMax(arr);
			System.out.print(secondMax);
	}
}