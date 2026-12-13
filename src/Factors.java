public class Factors {
    public static void main() {


        for (int i = 1; i <= 10; i++) {

            System.out.print("Factors of " + i + " are: ");
            for (int j = 1; j <= i; j++) {

                if (i % j == 0) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }
}








