import java.util.*;
import java.math.*;

class solution6{
    public static void main(String []argh)
    {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();   // number of test cases

        for(int i = 0; i < t; i++) {
            try {
                BigInteger n = new BigInteger(sc.next());

                // Ranges of primitive types
                BigInteger BYTE_MIN = BigInteger.valueOf(Byte.MIN_VALUE);
                BigInteger BYTE_MAX = BigInteger.valueOf(Byte.MAX_VALUE);

                BigInteger SHORT_MIN = BigInteger.valueOf(Short.MIN_VALUE);
                BigInteger SHORT_MAX = BigInteger.valueOf(Short.MAX_VALUE);

                BigInteger INT_MIN = BigInteger.valueOf(Integer.MIN_VALUE);
                BigInteger INT_MAX = BigInteger.valueOf(Integer.MAX_VALUE);

                BigInteger LONG_MIN = BigInteger.valueOf(Long.MIN_VALUE);
                BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

                boolean canFit = false;

                System.out.println(n + " can be fitted in:");

                // Check byte
                if (n.compareTo(BYTE_MIN) >= 0 && n.compareTo(BYTE_MAX) <= 0) {
                    System.out.println("* byte");
                    canFit = true;
                }
                // Check short
                if (n.compareTo(SHORT_MIN) >= 0 && n.compareTo(SHORT_MAX) <= 0) {
                    System.out.println("* short");
                    canFit = true;
                }
                // Check int
                if (n.compareTo(INT_MIN) >= 0 && n.compareTo(INT_MAX) <= 0) {
                    System.out.println("* int");
                    canFit = true;
                }
                // Check long
                if (n.compareTo(LONG_MIN) >= 0 && n.compareTo(LONG_MAX) <= 0) {
                    System.out.println("* long");
                    canFit = true;
                }

                if (!canFit) {
                    System.out.println(n + " can't be fitted anywhere.");
                }

            } catch (Exception e) {
                // for numbers that can't even be read as BigInteger properly
                System.out.println(sc.next() + " can't be fitted anywhere.");
            }
        }
    }
}