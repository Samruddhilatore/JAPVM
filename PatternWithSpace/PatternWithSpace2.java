class PatternWithSpace2 {
    public static void main(String[] args) {
        int n = 5;
        
        int count = 5; 

        for(int i = 1; i <= n; i++){
            int c = count;
            for(int sp = 1; sp < i; sp++){
                System.out.print("\t");
            }
            for(int j = i; j <= n; j++){
                System.out.print(c + "\t");
                c--;
            }
            count = count + n - i;
            System.out.println();
        }
    }
}