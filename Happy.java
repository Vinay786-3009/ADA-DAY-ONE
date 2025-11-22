import java.util.Scanner;

class Happy {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        int n, num, d, sum;

        System.out.println("enter the number");
        n = ob.nextInt();
        num = n;

        while (num != 1 && num != 4) {
            sum = 0;

            while (num > 0) {
                d = num % 10;
                sum = sum + (d * d);
                num = num / 10;
            }
            num = sum;
        }

        if (num == 1)
            System.out.println("It is a Happy Number");
        else
            System.out.println("It is NOT a Happy Number");
    }
}