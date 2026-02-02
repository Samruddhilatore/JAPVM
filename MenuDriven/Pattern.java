import java.util.Scanner;

class Pattern{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char yesOrNo;

		do{

			System.out.println("---------TASKS----------");
			System.out.println("1. Right aligned pattern");
			System.out.println("2. Right aligned pattern(reverse)");
			System.out.println("3. Left aligned pattern");
			System.out.println("4.Left aligned pattern(reverse)");
			System.out.println("-----------------------------");
			System.out.println("Enter your choice: ");
			int num = sc.nextInt();

			switch(num){
				case 1:
				for(int i = 1; i <=5; i++){
            		for(int j = 1; j<=i; j++){
                		System.out.print("*");
            		}
            		System.out.println();
        		}
        		break;

        		case 2:
        		 for(int i = 5; i >=1; i--){
            		for(int j = 1; j<=i; j++){
                		System.out.print("*");
            		}
            		System.out.println();
        		}
        		break;

        		case 3 :
                  for(int i = 1; i<= 5; i++){
            		for(int sp = i; sp<5; sp++) {
               			 System.out.print(" ");
            		}
            		for(int j = 1; j<=i; j++){
                		System.out.print("*");
            		}
            		System.out.println();
        		}
        		break;

        		case 4:
        			for(int i = 5; i >=1; i--){
            			for(int sp = i; sp < 5; sp++){
                			System.out.print(" ");
            			}
            			for(int j = 1; j<=i; j++){
               				 System.out.print("*");
            			}
            			System.out.println();
        			}
        			break;

			}
			System.out.println("Do you want to continue operations: ");
			yesOrNo=sc.next().charAt(0);
		}while(yesOrNo  == 'Y' || yesOrNo=='y');
	}
}
