class Seriall {
    public static void main(String[] args) {

        int serial = 1;

        for (int num = 1; num <= 45; num++) {
            int count = 0;

            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(serial + ". " + num + " is prime");
            } else {
                System.out.println(serial + ". " + num + " is NOT prime");
            }

            serial++;
        }
    }
}
