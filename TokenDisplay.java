import java.util.StringTokenizer;

public class TokenDisplay {
    public static void main(String[] args) {
        String data = "Apple,Banana,Orange,Grapes";
        StringTokenizer tokenizer = new StringTokenizer(data, ",");
        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }
    }
}
