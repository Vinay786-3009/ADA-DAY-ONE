import java.util.Scanner;

class Armstrong {
    public static void main(String[] args) {
        System.out.println("enter your number");
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int temp, sum = 0, rem = 0;
        temp = n;
        while (n != 0) {
            rem = n % 10;
            sum = sum + (rem * rem * rem);
            n = n / 10;
        }
        if (temp == sum)
            System.out.println("armstrong number");
        else
            System.out.println("not a armstrong number");
    }
}