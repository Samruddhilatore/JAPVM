class PatternD11{
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int sp = i; sp < n; sp++) {
                System.out.print(" ");
            }
            for (int j = n; j >= n - i + 1; j--) {
                if(j % 2 != 0){
                    System.out.print((char) (64 + j));
                }else{
                    System.out.print((char) (96 + j));
                }
            }
            for (int j = n - i + 2; j <= n; j++) {
                if(j % 2 != 0){
                    System.out.print((char) (64 + j));
                }else{
                    System.out.print((char) (96 + j));
                }
            }
            System.out.println();
        }

        for (int i = n - 1; i >= 1; i--) {
            for (int sp = i; sp < n; sp++) {
                System.out.print(" ");
            }
            for (int j = n; j >= n - i + 1; j--) {
                if(j % 2 != 0){
                    System.out.print((char) (64 + j));
                }else{
                    System.out.print((char) (96 + j));
                }
            }
            for (int j = n - i + 2; j <= n; j++) {
                if(j % 2 != 0){
                    System.out.print((char) (64 + j));
                }else{
                    System.out.print((char) (96 + j));
                }
            }
            System.out.println();
        }
    }
}
