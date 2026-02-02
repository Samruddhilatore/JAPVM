import java.util.Scanner;

class CubeRoot{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num = sc.nextInt();

		//Math.cbrt();
		// int half=num/2;

		for(int i = 1 ; i<num; i++){
			if(i*i*i == num){
				System.out.print("Perfect Cube");
				break;
			}
			
		}
		System.out.print("Not a Perfect cube");


	}
}