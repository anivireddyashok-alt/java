class FibonacciEven {
    public static void main(String[] args) {
        int n = 50;
        int a = 0, b = 1;
        int i = 0;
        while (i < n) {
            if (i == 0) {
                if (a % 2 == 0) {
                    System.out.print(a + " ");
                }
            } 
            else if (i == 1) {
                if (b % 2 == 0) {
                    System.out.print(b + " ");
                }
            } 
            else {
                int c = a + b;
                if (c % 2 == 0) {
                    System.out.print(c + " ");
                }
                a = b;
                b = c;
            }
            i++;   
        }
    }
}