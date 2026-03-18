import java.util.Scanner;
class InputPana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();
        str = str.toLowerCase();
        boolean isPanagram = true;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (str.indexOf(ch) < 0) {
                isPanagram = false;
                break;
            }
        }
        if (isPanagram)
            System.out.println("The given string is a pangram");
        else
            System.out.println("The given string is not a pangram");
        sc.close();
    }
}