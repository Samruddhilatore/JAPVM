import java.util.Scanner;
class ReverseArray{
	static void revArray(int a[]){
    	int i = 0;
    	int j = a.length - 1;

    	while(i < j){
        	a[i] = a[i] + a[j];
        	a[j] = a[i] - a[j];
        	a[i] = a[i] - a[j];
        	i++;
        	j--;
   		}
	}
	
	 static void printArray(int a[]) {
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if (i < a.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int arr[]=new int[5];

			System.out.print("Enter elements");
			for(int i = 0; i < arr.length; i++){
				arr[i] = sc.nextInt();
			}

			printArray(arr);
			revArray(arr);
			printArray(arr);
		}
}