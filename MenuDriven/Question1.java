import java.util.Scanner;

class Question1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char yesOrNo;

        do {
            System.out.print("Enter Number: ");
            int num = sc.nextInt();

            System.out.println("------ TASKS ------");
            System.out.println("1. Count number of digits");
            System.out.println("2. Find first and last digit");
            System.out.println("3. Sum of first and last digit");
            System.out.println("4. Sum of digits");
            System.out.println("5. Product of digits");
            System.out.println("6. Reverse a number");
            System.out.println("7. Check palindrome");
            System.out.println("8. Find factorial");
            System.out.println("9. Find factors of a number");

            System.out.println("Enter your choice: ");
            int operation = sc.nextInt();

            switch (operation) {

                case 1:
                    int temp = num;
                    int count = 0;

                    while (temp != 0) {
                        temp = temp / 10;
                        count++;
                    }
                    System.out.println("Number of digits: " + count);
                    break;

                case 2 :
                    int temp1 = num;
                    int last = temp1%10;

                    while(temp1>=10){
                        temp1 = temp1/10;
                    }
                    int first = temp1;
                    System.out.println("First Number of digit: " + first);
                    System.out.println("Last Number of digit: " + last);
                    break;

                case 3:
                    int temp2 = num;
                    int last1 = temp2%10;

                    while(temp2>=10){
                        temp2 = temp2/10;
                    }
                    int first1 = temp2;
                    int add = first1+last1;
                    System.out.println("First Number of digit: " + first1);
                    System.out.println("Last Number of digit: " + last1);
                    System.out.println("The addition is: " + add);
                    break;

                case 4: 
                    int temp3 = num;
                    int sum = 0;

                    while(temp3!=0){
                        int rem = temp3%10;
                        sum=sum+rem;
                        temp3 = temp3/10;
                    }
                    System.out.println("The addition of digits is: "+sum);
                    break;

                case 5:
                    int temp4 = num;
                    int prod = 1;
                    while(temp4 != 0){
                        int rem2 = temp4 %10;
                        prod = prod * rem2;
                        temp4 = temp4/10;
                    }
                    System.out.println("The product is: "+prod);
                    break;

                case 6: 
                    int temp5 = num;
                    int sum1 = 0;

                    while(temp5!=0){
                        int rev = temp5%10; 
                        sum1=sum1*10+rev;
                        temp5=temp5/10;
                    }
                    System.out.println("The reversed num is: "+sum1);
                    break;

                case 7:
                    int temp6 = num;
                    int sum2 = 0;

                    while(temp6!=0){
                        int rev = temp6%10; 
                        sum2=sum2*10+rev;
                        temp6=temp6/10;
                    }

                    if(num == sum2){
                        System.out.println("Palindrome");
                    }else{
                        System.out.println("Not a palindrome");
                    }
                    break; 

                case 8:
                    int temp7 = num;
                    int fact=1;

                    for(int i = temp7; i >= 1; i--){
                        fact = fact*i;
                    }
                    System.out.println("The factorial is: "+fact);
                    break;

                case 9:
                    int temp8 = num;

                    for(int i = 1; i <= temp8/2; i++){
                        if(temp8%i==0){
                            System.out.println("The factors are "+i);
            
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
            }

            System.out.println("To continue type 'Y' or 'y': ");
            yesOrNo = sc.next().charAt(0);

        } while (yesOrNo == 'Y' || yesOrNo == 'y');

        System.out.println("Thank you!!");
    }
}
