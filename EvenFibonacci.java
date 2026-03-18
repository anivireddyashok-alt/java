public class EvenFibonacci {
    public static void main(String[] args) {
        int n = 50;
        int a = 0, b = 1, count = 0;
        System.out.println("Even Fibonacci numbers:");
        while (count < n) {
            if (a % 2 == 0) {
                System.out.println(a + " ");
                count++;
            }
            int next = a + b;
            a = b;
            b = next;
        }
    }
}