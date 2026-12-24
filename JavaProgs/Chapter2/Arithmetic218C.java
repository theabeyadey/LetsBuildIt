public class Arithmetic218C {
    public static void main(String[] args) {

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {

                if ((row == 0 || row == 8) && (column < 3 || column > 5)) {

                    System.out.print(" ");
                }

                else if ((row == 1 || row == 7)
                         && column != 1 && column != 7) {

                    System.out.print(" ");
                }

                else if (row == 0 || row == 9 - 1 || column == 0 || column == 9 - 1 || 
                        ((row == 1 || row == 7) && (column == 1 || column == 7))) {

                    System.out.print("*");
                }

                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
