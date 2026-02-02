class DivisibleBy6{
    static boolean containsSix(int num) {
        while (num != 0) {
            if (num % 10 == 6)
                return true;
            num /= 10;
        }
        return false;
    }

    static void replaceNumbers(int a[]) {
        for (int i = 0; i < a.length; i++) {
            boolean div6 = a[i] % 6 == 0;
            boolean has6 = containsSix(a[i]);

            if (div6 && has6)
                a[i] = -3;
            else if (div6)
                a[i] = -1;
            else if (has6)
                a[i] = -2;
        }
    }

    static void display(int a[]) {
        for (int i = 0; i < a.length; i++)
            System.out.print(a[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {15,23,18,26,72,36,49,38,60,17,22,46};

        display(arr);
        replaceNumbers(arr);
        display(arr);
    }
}
