import java.util.Scanner;

class NumCodes{
    //Write a Java program to print all natural numbers from 1 to n. - using while loop
    static void naturalNum(int x){
    	System.out.println("Natural Number");
    	for(int i = 1 ; i <= x; i++){
    		System.out.println(i);
    	}
    }

    //Write a Java program to print all natural numbers in reverse (from n to 1). - using while loop
    static void naturalNumRev(int x){
    	System.out.println("Reversed natural numbers");
    	for(int i = x; i>=1; i--){
    		System.out.println(i);
    	}
    }

    // Write a Java program to print all alphabets from a to z.
    static void charAlpha(int x){
    	System.out.println("Alphabets");
    	for(int i = 1; i <= 26; i++){
    		System.out.println((char)(96+i));
    	}
    }

    // Write a Java program to print all even numbers between 1 to 100.
    static void evenNumbers(int x){
    	System.out.println("Even Numbers");
    	for(int i = 1; i<=x; i++){
    		if(i%2==0){
    			System.out.println(i + " ");
    		}
    	}
    }

    // Write a Java program to print all odd numbers between 1 to 100.
    static void oddNumbers(int x){
    	System.out.println("Odd Numbers");
    	for(int i = 1; i <= x; i++){
    		if(i%2 != 0){
    			System.out.println(i + " ");
    		}
    	}
    }

    //   Write a Java program to find the sum of all natural numbers between 1 to n.
    static void sumOfallNumbers(int x){
    	int sum = 0;
    	for(int i = 1; i <= x; i++){
    		sum = sum+i;
    	}
    	System.out.println("Sum of all natural numbers: "+sum);
    }

    //Write a Java program to find the sum of all even numbers between 1 to n.
    static void evenNumSum(int x){
    	int sum = 0;
    	for(int i = 1; i <= x; i++){
    		if(i%2 == 0){
    			sum = sum + i;
    		}
    	}
    	System.out.println("Sum of even Numbers: "+sum);
    }

    //  Write a Java program to find the sum of all odd numbers between 1 to n.
    static void oddNumSum(int x){
    	int sum = 0;
    	for(int i = 1; i<=x; i++){
    		if(i%2!=0){
    			sum= sum+ i;
    		}
    	}
    	System.out.println("Sum of odd Numbers: "+sum);
    }

    //Write a Java program to print a multiplication table of any number.
    static void numTable(int x){
    	for(int i = 1; i <= 10; i++){
    		int table = x*i;
    		System.out.println(x + "x" + i + "="+ table);
    	}
    }


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		naturalNum(num);
		System.out.println("_______________");
		naturalNumRev(num);
		System.out.println("_______________");
		charAlpha(num);
		System.out.println("_______________");
		evenNumbers(num);
		System.out.println("_______________");
		oddNumbers(num);
		System.out.println("_______________");
		sumOfallNumbers(num);
		System.out.println("_______________");
		evenNumSum(num);
		System.out.println("_______________");
		oddNumSum(num);
		System.out.println("_______________");
		numTable(num);
	}
}