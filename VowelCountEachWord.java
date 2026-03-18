import java.util.Scanner;
import java.util.StringTokenizer;

public class VowelCountEachWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        StringTokenizer tokenizer = new StringTokenizer(sentence);
        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken();
            int vowelCount = 0;
            for (int i = 0; i < word.length(); i++) {
                char ch = Character.toLowerCase(word.charAt(i));
                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {
                    vowelCount++;
                }
            }
            System.out.println("Word: " + word + " → Vowels: " + vowelCount);
        }
        sc.close();
    }
}
