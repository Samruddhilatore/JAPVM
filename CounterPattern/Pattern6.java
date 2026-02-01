import java.util.Scanner;

class Pattern6 {

    static void getPattern(int n) {
        for (int i = n; i >= 1; i--) {
        int c = i;
        int diff = n;

        for (int j = i; j <= n; j++) {
            System.out.print(c + "\t");
            c = c + diff;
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
