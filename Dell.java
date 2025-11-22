class Dell {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        for (int i = 1; i <= 30; i++) {
            int temp = 0;
            a = b;
            b = temp;
            temp = a + b;
            System.out.println(" " + temp);

        }
    }
}
