class PatternWithSpace1 {
    public static void main(String[] args) {
        int n = 5;
        int count = (n * (n + 1)) / 2;
        
        for (int i = n; i >= 1; i--) {
            int c = count;
            for (int sp = n; sp > i; sp--) {
                System.out.print("\t");
            }
            
            for (int j = 1; j <= i; j++) {
                System.out.print(c + "\t");
                c=c-j;
            }
            count = count-i;
            System.out.println();
        }
    }
}