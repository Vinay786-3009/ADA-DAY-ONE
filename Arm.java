public class Arm {

    public static void main(String args[]) {
        int num = 153;
        int temp = num;
        int count = 0;
        while (num != 0) {
            int digit = num % 10;
            count++;
            num = num / 10;
        }
        num = temp;
        int sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum += (int) Math.pow(digit, count);
            num = num / 10;
        }
        if (sum == temp) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}
