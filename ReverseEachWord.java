import java.util.Scanner;
import java.util.StringTokenizer;

public class ReverseEachWord {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // Create StringTokenizer (space is default delimiter)
        StringTokenizer tokenizer = new StringTokenizer(sentence);

        // Process each word
        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken();

            // Reverse the word
            String reversed = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reversed = reversed + word.charAt(i);
            }

            System.out.print(reversed + " ");
        }

        sc.close();
    }
}
