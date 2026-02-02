class DivisibleBy5and4{
    static void replaceNumbers(int a[]) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 4 == 0 && a[i] % 5 == 0)
                a[i] = -3;
            else if (a[i] % 4 == 0)
                a[i] = -1;
            else if (a[i] % 5 == 0)
                a[i] = -2;
        }
    }

    static void display(int a[]) {
        for (int i = 0; i < a.length; i++)
            System.out.print(a[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {10,14,24,12,18,26,20,23,22,15,26};

        display(arr);
        replaceNumbers(arr);
        display(arr);
    }
}

