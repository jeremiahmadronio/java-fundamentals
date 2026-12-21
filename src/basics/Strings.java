package basics;

public class Strings {

    public static void main(String[] args) {

        String name = "juan dela cruz";
        char[] letters = {'j', 'u', 'a', 'n'};

        // Basic info
        name.length();                                // length of the string -> 14
        name.charAt(0);                               // character at an index -> j
        name.codePointAt(0);                    // ASCII value of a character -> 106
        name.toCharArray();                           // string to char array

        // Searching
        name.indexOf("d");                            // first index of a text, -1 if none -> 5
        name.lastIndexOf("z");                    // last index of a text -> 13
        name.contains("juan");                        // has this text? -> true
        name.startsWith("juan");                      // starts with this text? -> true
        name.endsWith("cruz");                        // ends with this text? -> true

        // Extracting
        name.substring(1);                  // from index to the end -> uan dela cruz
        name.substring(1, 5);                         // start to end, end not included -> "uan "
        name.split(" ");                        // split into array -> [juan, dela, cruz]

        // Comparing
        name.equals("juan");                          // same content? -> false
        name.equalsIgnoreCase("Juan");    // same content, ignore case -> false
        name.compareTo("marco");                      // alphabetical order (negative = before) -> -3
        name.isEmpty();                               // no characters? -> false
        name.isBlank();                               // empty or spaces only? -> false

        // Modifying (returns a new String)
        name.toUpperCase();                              // all uppercase -> JUAN DELA CRUZ
        name.toLowerCase();                              // all lowercase -> juan dela cruz
        name.replace("juan", "marco");  // replace a text -> marco dela cruz
        "  hi  ".trim();                                 // remove spaces at start and end -> hi
        "  hi  ".strip();                                // same as trim, newer -> hi
        name.repeat(2);                            // repeat the string -> juan dela cruzjuan dela cruz
        name.concat("!");                            // add text at the end -> juan dela cruz!

        // Regex
        name.matches("[a-z ]+");                      // whole string matches pattern? -> true
        name.replaceAll("[aeiou]", "*");              // replace all matches -> j**n d*l* cr*z
        name.replaceFirst("a", "A");                  // replace first match only -> juAn dela cruz

        // Converting
        String.valueOf(123);                          // number to string -> 123
        String.join("-", "a", "b", "c");              // join with a separator -> a-b-c
        String.copyValueOf(letters);                  // char array to string -> juan
        new String(letters);                          // char array to string -> juan
        name.hashCode();                              // numeric code of the string
        name.intern();                                // string pool copy, rarely used

        // StringBuilder (changes the same object)
        StringBuilder build = new StringBuilder();

        build.append("sjuan");                        // add at the end -> sjuan
        build.insert(0, "hello ");                    // add at an index -> hello sjuan
        build.reverse();                              // reverse the content -> nauj solleh
        build.deleteCharAt(6);                        // remove char at an index -> nauj slleh
        build.replace(6, 10, "james");                // replace a range -> nauj sjames
        build.setCharAt(0, 'N');                      // change one char -> Nauj sjames

        String result = build.toString();             // StringBuilder back to String -> Nauj sjames
    }
}