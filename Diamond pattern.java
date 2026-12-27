public class DiamondPattern {
    public static void main(String[] args) {
        int n = 4;

        // 1. Upper Half
        for (int i = 1; i <= n; i++) {
            // Spaces print karne ke liye
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars print karne ke liye
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 2. Lower Half
        for (int i = n; i >= 1; i--) {
            // Spaces print karne ke liye
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars print karne ke liye
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
