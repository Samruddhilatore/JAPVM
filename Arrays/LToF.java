//Array Case 12: Shift Last to First (Without Third Variable)
import java.util.Scanner;
class LToF{
	static void getElements(int a[]){
		if( a ==null || a.length == 1) return;

		for(int i = a.length-1; i > 0; i--){
			a[i] = a[i] + a[i-1];
			a[i-1] = a[i] - a[i-1];
			a[i] = a[i] - a[i-1];
		} 
	}

	static void printArray(int a[]){
			for(int i = 0; i <a.length; i++){
				System.out.print(a[i] + " ");
			}
			System.out.println();
	}
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int arr[]=new int[5];

			System.out.print("Enter elements");
			for(int i = 0; i < arr.length; i++){
				arr[i] = sc.nextInt();
			}

			printArray(arr);
			getElements(arr);
			printArray(arr);
		}
}