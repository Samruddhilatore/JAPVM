//Array Case 8: Shift Last Element to First

	import java.util.Scanner;

	class ShiftLastToFirst{
		static void getElements(int a[]){
			if( a == null) return;

			if(a.length == 1) return;

			//using third variable
			if(a.length == 2){
				int first = a[0];
				a[0] = a[1];
				a[1] = first;
			}

			int temp = a[a.length-1];
			for(int i = a.length - 1; i > 0; i--){
				a[i] = a[i-1];
			}
			a[0] = temp;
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