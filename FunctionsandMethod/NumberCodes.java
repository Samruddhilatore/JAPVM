import java.util.Scanner;

class NumberCodes{
	//Count the number of digits in any number
	static int countDigits(int x){
		int count=0;
		while(x!=0){
			count++;
			x=x/10;
		}
		return count;
	}

	//Find the first and last digit of any number
	static void firstlast(int x){
		int first=0;
		int last = x%10;
		while(x!=0){
		    first = x%10; 
		    x=x/10;
		}
		System.out.println("First: "+first);
		System.out.println("Last: "+last);
	}

	//Find the sum of the first and last digit of any number
	static void firstlastAdd(int x){
		int first=0;
		int last = x%10;
		while(x!=0){
		    first = x%10; 
		    x=x/10;
		}
		int sum = first + last;
		System.out.println("Addition: "+sum);
	}


	//Calculate the sum of digits of any number
	static void getSumofDigits(int x){
		int sum=0;
		while(x!=0){
			int rem=x%10;
			sum=sum+rem;
			x=x/10;
		}
		System.out.println("Sum of digits: "+sum);
	}

	//Calculate the product of digits of any number
	static void getProductofDigits(int x){
		int prod = 1;
		while(x!=0){
			int rem = x%10;
			prod = prod * rem;
			x=x/10;
		}
		System.out.println("Product of digits: "+prod);
	}

	//Reverse a given number
	static int reverseNumber(int x){
		int rev = 0;
		while(x!=0){
			int rem = x%10;
			rev = rev*10+rem;
			x=x/10;
		}
		return rev;
	}

	//Check whether a number is palindrome or not
	// static void palindromeNumber(int x){
	// 	int temp = x;
	// 	int rev = 0;
	// 	while(x!=0){
	// 		int rem = x%10;
	// 		rev = rev*10+rem;
	// 		x=x/10;
	// 	}
		

	// 	if(temp == rev){
	// 		System.out.println("Palindrome");
	// 	}else{
	// 		System.out.println("Not a palindrome");
	// 	}
	// }

	static boolean palindromeNumber(int x){
		int reverse = reverseNumber(x);

		return x == reverse;
	}

	//Print all ASCII characters with their values
	static void asciiAlpha(int x){
		for(int i = 1; i <= 26; i++){
			System.out.print((char)(64+i)+":");
			System.out.println(64+i);
		}
	}	

	//Find the power of any number using a for loop
	static void powerOfNumber(int x){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter power: ");
		int power = sc.nextInt();
		int val = 1;

		for(int i = 1; i <= power; i++){
			val = val * x;
		}
		System.out.println("Power of number: "+ val);
	}

	//Factors of number
	static void factorsOfNumber(int x){
		for(int i = 1; i <= x; i++){
			if(x%i==0){
				System.out.println("Factors: "+i);
			}
		}
	}

	//facorial of a number
	static void factorial(int x){
		int fact = 1;
		for(int i = x; i >= 1; i--){
			fact = fact*i;
		}
		System.out.println("Factorial: "+fact);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		int num = sc.nextInt();

		int countDigi=countDigits(num);
		System.out.println("Count: "+countDigi);
		firstlast(num);
		firstlastAdd(num);
		getSumofDigits(num);
		getProductofDigits(num);
		int revNum=reverseNumber(num);
		System.out.println("Rev Number: "+revNum);
		boolean pali = palindromeNumber(num);
		System.out.println("Palindrome: "+pali);
		asciiAlpha(num);
		powerOfNumber(num);
		factorsOfNumber(num);
		factorial(num);
	}
}