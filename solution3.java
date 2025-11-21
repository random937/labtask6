import java.util.*;

public class solution3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int i = scan.nextInt();        // Read integer
        double d = scan.nextDouble();  // Read double
        scan.nextLine();               // Clear buffer after nextDouble()

        String s = scan.nextLine();    // Read string

        // Output
        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
