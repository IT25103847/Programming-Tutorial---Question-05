public class PatternDrawer {
    public static void main(String[] args) {
        // --- Using while loop (Square/Rectangle) ---
        System.out.println("Using while loop:");
        int row = 0;
        while (row < 5) {
            int col = 0;
            while (col < 5) {
                System.out.print("* ");
                col++;
            }
            System.out.println();
            row++;
        }

        System.out.println("\nUsing for loop:");
        // --- Using for loop (Triangle) ---
        for (int i = 1; i <= 5; i++) {
            // Printing spaces for alignment
            for (int j = 5; j > i; j--) {
                System.out.print(" ");
            }
            // Printing stars
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}