/**
 * OOPS Banner App UseCase 2 - OOPS Banner Display Application
 *
 * This program prints OOPS banner in console
 * using '*' and spaces with height of 7 lines
 *
 * @author Developer
 * @version 1.0
 */
public class Main {
    /**
     * Main method – entry point of the Java program
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        String[] banner = {
                "   ***         ***      ******       *****",
                " **   **     **   **    **    **   **",
                "**     **   **     **   **    **  **",
                "**     **   **     **   ******      *** ",
                "**     **   **     **   **             **",
                " **   **     **   **    **            **",
                "   ***         ***      **       *****"
        };
        for (String c: banner){
            System.out.println(c);
        }
    }
}