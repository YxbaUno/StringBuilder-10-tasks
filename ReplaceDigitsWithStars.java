import java.util.Scanner;
public class ReplaceDigitsWithStars {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your text: ");
        String text = scanner.nextLine();
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == '1' || sb.charAt(i) == '2' || sb.charAt(i) == '3' || sb.charAt(i) == '4' || sb.charAt(i) == '5' || sb.charAt(i) == '6' || sb.charAt(i) == '7' || sb.charAt(i) == '8' || sb.charAt(i) == '9' || sb.charAt(i) == '0') {
                sb.setCharAt(i, '*');
            }
        }
        System.out.println(sb);
    }
}
