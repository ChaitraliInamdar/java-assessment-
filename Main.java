public class Pattern {

    public static void main(String[] args) {

        int n = 5;

        // Upper part

        for (int i = 1; i <= n; i++) {

            for (int j = i; j < n; j++) {

                System.out.print(" ");

            }

            System.out.print("*");

            if (i > 1) {

                for (int j = 1; j <= (i - 1) * 2 - 1; j++) {

                    System.out.print(" ");

                }

                System.out.print("*");

            }

            System.out.println();

        }

        // Lower part

        for (int i = n - 1; i >= 1; i--) {

            for (int j = n; j > i; j--) {

                System.out.print(" ");

            }

            System.out.print("*");

            if (i > 1) {

                for (int j = 1; j <= (i - 1) * 2 - 1; j++) {

                    System.out.print(" ");

                }

                System.out.print("*");

            }

            System.out.println();

        }

    }

}
 
