import java.util.Scanner;

public class solution4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");

        for (int i = 0; i < 3; i++) {
            String s = sc.next();
            int x = sc.nextInt();

            // %-15s → left-justify string in 15 spaces
            // %03d   → print integer in 3 digits (pad with leading zeros)
            System.out.printf("%-15s%03d%n", s, x);
        }

        System.out.println("================================");
    }
}