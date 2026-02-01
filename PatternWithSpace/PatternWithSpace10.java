class PatternWithSpace10 {
    public static void main(String[] args) {
        int n = 5;
        int count=(n*(n+1))/2;
        for(int i = 1; i <= n; i++){
            int c = count;
            for(int sp = i; sp>1; sp--){
                System.out.print("\t");
            }
            for(int j = i; j <= n; j++){
                System.out.print(c + "\t");
                c=c-j-1;
            }
            count = count-i;
            System.out.println();
        }
    }
}