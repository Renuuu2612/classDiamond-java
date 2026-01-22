class classDiamond {
    public static void main(String[] args) {
        int n = 4;

        // Upper part (1 to 4 stars)
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Lower part (3 to 1 stars)
        for (int i = n - 1; i >= 1; i--) {

            // Spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
