import java.util.Scanner;
public class RemoveAllSpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your text: ");
        String text = scanner.nextLine();
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == ' ') {
                sb.deleteCharAt(i);
                i--;
            }
        }
        System.out.println(sb);
    }
}
