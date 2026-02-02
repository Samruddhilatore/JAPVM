import java.util.Scanner;

class SubOfArrays{
	static void subMatrices(int a[][], int b [][]){

		for(int i = 0; i < a.length; i++){
			for(int j = 0; j < a[i].length; j++){
				a[i][j] = a[i][j] - b[i][j];
			}
		}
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
		int a[][] = {{11,12,13},{14,15,16},{17,18,19}};
		int b[][] = {{4,5,6},{7,8,9},{1,2,3}};
		
        display(a);
        display(b);
        subMatrices(a,b);
        display(a);
	}
}