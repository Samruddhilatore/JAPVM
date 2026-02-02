import java.util.Scanner;

class EvenDigitsinNum{
	static int getEvenNumber(int a){
		int count = 0;
		int temp = a;
		int count1 = 0;

		while(temp != 0){
			int rem1 = temp%10;
			count1++;
			temp=temp/10;
		}

		for(int i = 1; i <= count1; i++){
          int rem = a%10;
           if(rem%2==0){
               count++;
           }
           a=a/10;
        }
        return count;
	}

	static int getOddNumber(int a){
		int count = 0;
		int temp = a;
		int count1 = 0;

		while(temp != 0){
			int rem1 = temp%10;
			count1++;
			temp=temp/10;
		}

		for(int i = 1; i <= count1; i++){
          int rem = a%10;
           if(rem%2!=0){
               count++;
           }
           a=a/10;
        }
        return count;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num = sc.nextInt();

		int even = getEvenNumber(num);
		System.out.println("Even digits in this number are: "+ even);

		int odd = getOddNumber(num);
		System.out.println("Odd digitd in this number are: "+odd);
	}
}