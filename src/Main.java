/**
 * OOPS Banner App UseCase 4 - OOPS Banner Display Application
 *
 * This program demonstrates separation of banner data and rendering logic
 * using an inner class to encapsulate character patterns.
 *
 * @author Developer
 * @version 4.0
 */
public class Main {
    static class CharacterPatternMap {

        // Class variables (shared structure)
        private final char character;
        private final String[] pattern;

        /**
         * Constructor to initialize character pattern data.
         *
         * @param character the character to be displayed
         * @param pattern the banner pattern representing the character
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }
        /**
         * Returns the character.
         *
         * @return character value
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Returns the banner pattern for the character.
         *
         * @return array of strings representing banner rows
         */
        public String[] getCharacterPattern() {
            return pattern;
        }
    }
    /**
     * Renders the banner by composing patterns row by row.
     *
     * @param patterns array of CharacterPatternMap objects
     */
    public static void renderBanner(CharacterPatternMap[] patterns) {

        int height = patterns[0].getCharacterPattern().length;

        for (int row = 0; row < height; row++) {
            String line = "";
            for (CharacterPatternMap cp : patterns) {
                line += cp.getCharacterPattern()[row] + "  ";
            }
            System.out.println(line);
        }
    }
    /**
     * Creates banner data for letter O.
     *
     * @return CharacterPatternMap for O
     */
    public static CharacterPatternMap createOPattern() {
        return new CharacterPatternMap('O', new String[]{
                "    ***    ",
                " **     ** ",
                "**       **",
                "**       **",
                "**       **",
                " **     ** ",
                "    ***    ",
        });
    }

    /**
     * Creates banner data for letter P.
     *
     * @return CharacterPatternMap for P
     */
    public static CharacterPatternMap createPPattern() {
        return new CharacterPatternMap('P', new String[]{
                "******  ",
                "**    **",
                "**    **",
                "******  ",
                "**      ",
                "**      ",
                "**      "
        });
    }
    /**
     * Creates banner data for letter S.
     *
     * @return CharacterPatternMap for S
     */
    public static CharacterPatternMap createSPattern() {
        return new CharacterPatternMap('S', new String[]{
                "    *****  ",
                "  **       ",
                " **        ",
                "   ***     ",
                "      **   ",
                "     **    ",
                "*****      "
        });
    }

    public static void main(String[] args) {
        CharacterPatternMap[] bannerCharacters = {
                createOPattern(),
                createOPattern(),
                createPPattern(),
                createSPattern()
        };
        renderBanner(bannerCharacters);
    }
}