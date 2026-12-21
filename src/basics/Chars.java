package basics;

public class Chars {

    public static void main(String[] args) {

        char letter = 'a';
        char digitChar = '7';
        char[] word = {'j', 'a', 'v', 'a'};

        // Basics & ASCII / Unicode math
        int ascii = letter;                           // char to int code -> 97
        int upperAscii = 'A';                         // uppercase A code -> 65
        char fromCode = (char) 66;                    // int code back to char -> 'B'
        char nextLetter = (char) (letter + 1);        // shift letter by 1 -> 'b'
        int alphaIndex = letter - 'a';                // 0-based position in alphabet -> 0
        int numericVal = digitChar - '0';             // digit char to actual int -> 7

        // Checking type (Character helper methods)
        boolean isLetter = Character.isLetter(letter);              // a-z, A-Z, etc. -> true
        boolean isDigit = Character.isDigit(digitChar);             // 0-9 -> true
        boolean isLetterOrDigit = Character.isLetterOrDigit('#');   // alphanumeric? -> false
        boolean isUpper = Character.isUpperCase('A');               // uppercase? -> true
        boolean isLower = Character.isLowerCase('a');               // lowercase? -> true
        boolean isSpace = Character.isWhitespace(' ');              // space, tab, newline? -> true

        // Converting case & digit value
        char upper = Character.toUpperCase(letter);   // 'a' -> 'A'
        char lower = Character.toLowerCase('Z');      // 'Z' -> 'z'
        int digit = Character.getNumericValue('9');   // '9' -> 9

        // Comparing & equality
        boolean same = letter == 'a';                 // primitive comparison -> true
        int cmp = Character.compare('a', 'c');        // negative if first comes before -> -2

        // Converting between char, char[], and String
        String asString = String.valueOf(letter);     // single char to String -> "a"
        String fromArray = new String(word);          // char array to String -> "java"
        char first = "jonbrix".charAt(0);             // String to single char -> 'j'

        // Escape characters
        char newline = '\n';                          // line break
        char tab = '\t';                              // horizontal tab
        char singleQuote = '\'';                      // literal single quote
        char backslash = '\\';                        // literal backslash

        // Wrapper boxing (rarely needed outside collections)
        Character boxed = letter;                     // autobox char to Character
        char unboxed = boxed;                         // unbox back to primitive char
    }
}
