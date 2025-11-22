class Whatsapp {
    public static void aa() {
        System.out.println("chatting");

    }

    public static void bb() {
        System.out.println("calls");
        aa();
    }

    public static void cc() {
        System.out.println("status");
        bb();
    }

    public static void dd() {
        System.out.println("meta ai");
        cc();
    }
}

class Inter {
    public static void main(String[] args) {
        Whatsapp wp = new Whatsapp();
        wp.dd();
    }
}
// concept name is chaining
//functions calling itself repeatedly in same class is called chaining
