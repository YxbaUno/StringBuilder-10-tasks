import java.util.Scanner;
public class TextEditor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("==== TEXT EDITOR =====");
        System.out.println("1. Append text");
        System.out.println("2. Insert text");
        System.out.println("3. Delete character");
        System.out.println("4. Reverse text");
        System.out.println("5. Show text");
        System.out.println("6. Exit");
        System.out.print("Choose: ");
        int choice = sc.nextInt();
        sc.nextLine();
        while (choice != 6) {
            switch (choice) {
                case 1:
                    System.out.print("Enter text: ");
                    String append = sc.nextLine();
                    sb.append(append);
                    break;
                case 2:
                    System.out.println("Enter text");
                    String insert = sc.nextLine();
                    System.out.println("at what index: ");
                    int indexInsert = sc.nextInt();
                    sb.insert(indexInsert, insert);
                    break;
                case 3:
                    System.out.println("At what index start to delete? ");
                    int deletestart = sc.nextInt();
                    System.out.println("At what index stop to delete? ");
                    int deletestop = sc.nextInt();
                    sb.delete(deletestart, deletestop);
                    break;
                case 4:
                    sb.reverse();
                case 5:
                    System.out.println(sb);
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();
        }
    }
}
