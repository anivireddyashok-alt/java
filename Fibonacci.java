class Fibonacci {
    public static void main(String[] args) {
        int n = 10;          
        int a = 0, b = 1;
        int i = 0;
        while (i < n) {
            if (i == 0) {
                System.out.println(a + " ");
            } 
            else if (i == 1) {
                System.out.println(b + " ");
            } 
            else {
                int c = a + b;
                System.out.println(c + " ");
                a = b;
                b = c;
            }
            i++;
        }
    }
}