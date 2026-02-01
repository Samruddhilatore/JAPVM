import java.util.Scanner;

class SumOfArrays{
	static int[][] addMatrices(int a[][], int b [][], int r, int c){
		int sum[][] = new int[r][c];

		for(int i = 0; i < r; i++){
			for(int j = 0; j < c; j++){
				sum[i][j] = a[i][j] + b[i][j];
			}
		}
		return sum;
	}

	static void display(int a[][]){
		for(int i = 0; i < a.length; i++){
			for(int j = 0; j < a[i].length; j++){
				System.out.print(a[i][j] + " ");
			}
		}
		System.out.println();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of rows: ");
		int r = sc.nextInt();
		System.out.print("Enter number of cols: ");
		int c = sc.nextInt();

		int a[][] = new int[r][c];
		int b[][] = new int[r][c];

		System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        display(a);
        display(b);
        int sum[][]=addMatrices(a,b,r,c);
        display(sum);
	}
}