import java.util.Scanner;
import java.util.StringTokenizer;
public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        StringTokenizer tokenizer = new StringTokenizer(sentence);
        int wordCount = tokenizer.countTokens();
        System.out.println("Number of words: " + wordCount);
        sc.close();
    }
}
