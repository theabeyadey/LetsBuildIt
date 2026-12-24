public class Arithmetic218B {
	public static void main(String[] args) {
		
        int row = 9;
        int column = 9;

        for (int frame = 1; frame <= row; frame++) {
            for (int lineStar = 1; lineStar <= column; lineStar++) {
                if (frame == 1 || frame == column || lineStar == 1 || lineStar == column) {
                    System.out.print("*");
                }
            else {
                    System.out.print(" "); 
                }
            }
            System.out.println();
        }
2.24 (Largest and Smallest Integers) Write an application that reads five integers and determines
and prints the largest and smallest integers in the group. Use only the programming techniques you
learned in this chapter.
2.25 (Divisible by 3) Write an application that reads an integer and determines and prints
whether it’s divisible by 3 or not. [Hint: Use the remainder operator. A number is divisible by 3 if
it’s divided by 3 with a remainder of 0.]
2.26 (Multiples) Write an application that reads two integers, determines whether the first
number tripled is a multiple of the second number doubled, and prints the result. [Hint: Use the
remainder operator.]
2.27 (Checkerboard Pattern of Asterisks) Write an application that displays a checkerboard pat-
tern, as follows:
System.out.printf("****%n *******%n ********%n *******%n ***%n");

System.out.println("*");
System.out.println("***");
System.out.println("*****");
System.out.println("****");
System.out.println("**");

System.out.print("*");
System.out.print("***");
System.out.print("*****");
System.out.print("****");
System.out.println("**");

System.out.print("*");
System.out.println("***");
System.out.println("*****");
System.out.print("****");
System.out.println("**");

System.out.printf("%s%n%s%n%s%n%s%n", "*", " ***", "*****", " ***", "*");


	}
}
