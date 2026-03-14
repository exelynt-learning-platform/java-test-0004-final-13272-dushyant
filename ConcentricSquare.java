public class ConcentricSquare {
    public static void main(String[] args) {
        int n = 4; // The maximum number in the pattern

        // We loop from -3 to 3 (which gives us 7 rows and 7 columns)
        for (int i = -(n - 1); i <= (n - 1); i++) {

            for (int j = -(n - 1); j <= (n - 1); j++) {
                // The value is just the maximum absolute distance from the center (0,0) plus 1
                int value = Math.max(Math.abs(i), Math.abs(j)) + 1;

                System.out.print(value + " ");
            }

            // Move to the next line after finishing the row
            System.out.println();
        }
    }
}