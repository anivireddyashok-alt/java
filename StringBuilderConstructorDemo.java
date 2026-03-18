class StringBuilderConstructorDemo {
    public static void main(String[] args) {
        StringBuilder sb1 = new StringBuilder();
        sb1.append("Hello");
        System.out.println("sb1 : " + sb1);
        StringBuilder sb2 = new StringBuilder("Java");
        sb2.append(" Programming");
        System.out.println("sb2 : " + sb2);
        StringBuilder sb3 = new StringBuilder(20);
        sb3.append("Welcome");
        System.out.println("sb3 : " + sb3);
    }
}