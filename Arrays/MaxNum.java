import java.util.Scanner;
class MaxNum{
	static int getMaxElement(int a[]){
		int max = 0;

		for(int i = 0; i < a.length; i++){
			if( a[i] > max){
				max = a[i];
			}
		}
		return max;
	}
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int arr[]=new int[5];

			System.out.print("Enter elements");
			for(int i = 0; i < arr.length; i++){
				arr[i] = sc.nextInt();
			}

			int max = getMaxElement(arr);
			System.out.print(max);
		}
}