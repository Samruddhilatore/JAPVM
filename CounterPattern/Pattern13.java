import java.util.Scanner;

class Pattern13 {

    static void getPattern(int n) {
        int count = (n*(n+1))/2;

        for(int i = 1; i <= n; i++){
            int c = count;
            int diff = n-i+1;

            for(int j = 1; j <= i; j++){
                System.out.print(c+"\t");
                c=c+diff;
                diff++;
            }
            count = count - (n-i+1);
            System.out.println();
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        getPattern(num);
    }
}