public class Arithmetic218 {
	public static void main(String[] args) {
		
        System.out.println("*********");
        System.out.println("*       *");
        System.out.println("*       *");
        System.out.println("*       *");
        System.out.println("*       *");
        System.out.println("*       *");
        System.out.println("*       *");
        System.out.println("*       *");
        System.out.println("*********");

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (row == 0 || row == 8 || column == 0 || column == 8) {
                    System.out.print("*");
                } else {
                    System.out.print(" "); 
                }
            }
            System.out.println();
        }



        System.out.println("   ***   ");
        System.out.println(" *     * ");
        System.out.println("*       * ");
        System.out.println("*       * ");
        System.out.println("*       * ");
        System.out.println("*       * ");
        System.out.println("*       * ");
        System.out.println(" *     * ");
        System.out.println("   ***   ");

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (((row == 0 || row == 8) && column >= 3 && column <= 5) ||
                    ((row == 1 || row == 7) && (column == 1 || column == 7))
                    || (row >= 2 && row <= 6) && (column == 0 || column == 8)) {

                    System.out.print("*");
                } else {
                    System.out.print(" "); 
                }
            }
            System.out.println();
        }



        System.out.println("  *  ");
        System.out.println(" *** ");
        System.out.println("*****");
        System.out.println("  *  ");
        System.out.println("  *  ");
        System.out.println("  *  ");
        System.out.println("  *  ");
        System.out.println("  *  ");
        System.out.println("  *  ");


        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if ((row >= 0 && row <= 8 && (column == 2)) || (row == 1 && (column == 1 || column == 3)) || (row == 2 && (column == 0 || column == 1 || column == 3 || column == 4))) {
                  System.out.print("*");
                } else {
                    System.out.print(" "); 
                }
            }
            System.out.println();
        }


       
        System.out.println("    *    ");
        System.out.println("   * *   ");
        System.out.println("  *   *  ");
        System.out.println(" *     * ");
        System.out.println("*       *");
        System.out.println(" *     * ");
        System.out.println("  *   *  ");
        System.out.println("   * *   ");
        System.out.println("    *    ");


        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (((row == 0 || row == 8) && column == 4)

                    || ((row == 1 || row == 7) && (column == 3 || column == 5))

                    || ((row == 2 || row == 6) && (column == 2 || column == 6)) ||

                    ((row == 3 || row == 5) && (column == 1 || column == 7)) || 

                    ((row == 4) && (column == 0 || column == 8))) {

                  System.out.print("*");
                } else {
                    System.out.print(" "); 
                }
            }
            System.out.println();
        }

	}
}
