import java.util.Scanner;
public class ReverseUserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String original = sc.nextLine();
        System.out.println("Original: " + original);
        StringBuilder rev = new StringBuilder();
        rev.append(original);
        rev.reverse();
        System.out.println("Reversed: " + rev);
    }
}
