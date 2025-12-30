/**
 * OOPS Banner App UseCase 2 - OOPS Banner Display Application
 *
 * Refactors banner rendering logic into reusable static methods.
 *
 * @author Developer
 * @version 3.0
 */
public class Main {
    /**
     * Main method – entry point of the Java program
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        String[] patternResult = generateOopsPattern();

        for (String s: patternResult){
            System.out.println(s);
        }

    }
    public static String[] generateOopsPattern(){
        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        String[] result = new String[7];

        for (int i = 0; i<result.length; i++){
            result[i] = oPattern[i]+" "+oPattern[i] +" "+pPattern[i]+" "+sPattern[i];
        }

        return result;
    }

    //Method to generate O pattern
    public static String[] getOPattern(){
        return new String[]{
                "    ***    ",
                " **     ** ",
                "**       **",
                "**       **",
                "**       **",
                " **     ** ",
                "    ***    ",
        };
    }

    //Method to generate P pattern
    public static String[] getPPattern(){
        return new String[]{
                "******  ",
                "**    **",
                "**    **",
                "******  ",
                "**      ",
                "**      ",
                "**      "
        };
    }
    //Method to generate S pattern
    public static String[] getSPattern(){
        return new String[]{
                "    *****  ",
                "  **       ",
                " **        ",
                "   ***     ",
                "      **   ",
                "     **    ",
                "*****     "
        };
    }
}