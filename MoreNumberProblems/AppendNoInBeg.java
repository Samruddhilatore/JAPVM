class AppendNoInBeg {
    // static int getSum(int a){
    //     int sum = 0;
        
    //     while(a > 0){
    //         int rem = a%10;
    //         sum=sum+rem;
    //         a=a/10;
    //     }
    //     return sum;
    // }
    
    // static int getCount(int a){
    //     int count = 0;
        
    //     while(a > 0){
    //         a=a/10;
    //         count++;
    //     }
    //     return count;
    // }
    static int shift1(int n) {
    int temp = n, power = 1;

    while (temp > 9) {
        power *= 10;
        temp /= 10;
    }

    int first = n / power;
    int rest = n % power;

    return rest * 10 + first;
}

    
    // static int appendNumberAtBeginning(int a){
    //     int sumOfDigits = getSum(a);
    //     int countOfDigits = getCount(a);
    //     int power = 1;
        
    //     while(countOfDigits > 0){
    //         power = power * 10;
    //         countOfDigits--;
    //     }
    //     return sumOfDigits * power + a;
    // }
    
    public static void main(String[] args) {
        int num = 1234;
        
        int ans = shift1(num);
        System.out.println(ans);
    }
}