import java.util.Scanner;

class Practice{
    static int getHcf(int a, int b){
        int smallNum = (a < b) ? a : b;
        int res=0;

        for(int i = 1; i<=smallNum; i++){
            if(a%i==0 && b%i==0){
                res=i;
            }
        }
        return res;
    }  

    static int getLcm(int a, int b){
        int hcf = getHcf(a, b);

        int lcm = a * b/hcf;

        return lcm;
    }  

    public static void main(String[] args) {
        int num = 12;
        int num1 = 44;

        int hcf = getHcf(num, num1);
        System.out.println("HCF"+hcf);

        int lcm = getLcm(num, num1);
        System.out.print("Lcm"+lcm);
    }
}