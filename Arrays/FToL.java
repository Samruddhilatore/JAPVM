//Array Case 7: Shift First Element to Last(Without 3rd variable)

import java.util.Scanner;

	class FToL{
		static void getElements(int a[]){
			if( a == null) return;

			if(a.length == 1) return;

			//using third variable
			if(a.length == 2){
				int first = a[0];
				a[0] = a[1];
				a[1] = first;
			}

			for (int i = 0; i < a.length - 1; i++) {
        		a[i] = a[i] + a[i + 1];
        		a[i + 1] = a[i] - a[i + 1];
        		a[i] = a[i] - a[i + 1];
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