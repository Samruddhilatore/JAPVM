import java.util.Scanner;

class Pattern11 {

    static void getPattern(int n) {
        int count = 0;

        for (int i = 1; i <= n; i++) {
            count = count + (n - i + 1);
            int c = count;
            int diff = n; 

            for (int j = 1; j <= i; j++) {
                System.out.print(c + "\t");
                c = c - diff;
                diff--;
            }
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