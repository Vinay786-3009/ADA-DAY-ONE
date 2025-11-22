public class Serial {
    public static void main(String[] args) {

        for (int num = 1; num <= 45; num++) { // serial numbers from 1 to 45
            int count = 0;

            for (int i = 1; i <= num; i++) { // count divisors
                if (num % i == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(num + " is prime");
            } else {
                System.out.println(num + " is NOT prime");
            }
        }
    }
}
