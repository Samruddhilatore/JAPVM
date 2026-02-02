// //Q 2

// 1. Find last digit
// 2. Find second last digit
// 3. Find first digit
// 4. Find second digit from left
// 5. Shift first digit to last
// 6. Shift last digit to first
// 7. Append one number to another
// 8. Exit

import java.util.Scanner;

class Question2{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char yesOrNo;

		do{
			System.out.println("Enter your number: ");
			int num = sc.nextInt();

			System.out.println("----------TASKS----------");
			System.out.println("1. Find last digit");
			System.out.println("2. Find second last digit");
			System.out.println("3. Find first digit");
			System.out.println("4. Find second digit from left");
			System.out.println("5. Shift first digit to last");
			System.out.println("6. Shift last digit to first");
			System.out.println("7. Append one number to another");

			System.out.println("Enter your choice: ");
			int operation = sc.nextInt();

			int temp = num;

			switch(operation){
				case 1: 
					int last = temp%10;
					System.out.println("The last digit of number is: "+last);
					break;

				case 2: 
					int sub = temp/10;
					int secondLast = sub % 10;
					System.out.println("second last number is: "+secondLast);
					break;

				case 3:
					int first=0;
					int temp1=0;
					while(temp>=10){
						temp = temp/10;
					}
					first=temp;
					System.out.println("The first digit is: "+first);
					break;

				case 4:
					if (temp >= 10 && temp <= 99) {
    
   					 System.out.println("Second digit from left is: "+temp % 10);
					} else {

    				while (temp >= 100) {
       					 temp = temp / 10;
    				}
    				System.out.println("Second digit from left is: "+ temp % 10);
					}
					break;

			}


			System.out.println("Do you want to continue operations: ");
			yesOrNo=sc.next().charAt(0);
		}while(yesOrNo == 'Y' || yesOrNo == 'y');

		System.out.println("Thankyou!!");
	}
}