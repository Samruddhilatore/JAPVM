class RevNum {
    static int getSum(int n, int x, int y){
        int sum = 0;
        for(int i = 1; i <= n; i++){
            if(i%x == 0 || i%y == 0){
                sum = sum+i;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        int n = 20000;
        int x = 3;
        int y = 5;

        int sum = getSum(n,x,y);
        System.out.println(sum);
    }
}