public class Main {
    public static String modifyString(String T) {
        // Check if the string contains any numerical values
        if (T.matches(".*\\d.*")) {
            return T; // Return the string as it is if it contains numerical values
        }

        if (T.isEmpty()) {
            return T; // Return the empty string if T is empty
        }

        // Check the case of the first character
        char firstChar = T.charAt(0);

        if (Character.isUpperCase(firstChar)) {
            // Convert all subsequent characters to uppercase
            return firstChar + T.substring(1).toUpperCase();
        } else {
            // Convert all subsequent characters to lowercase
            return firstChar + T.substring(1).toLowerCase();
        }
    }

    public static void main(String[] args) {
        String T1 = "Hello World";
        System.out.println(modifyString(T1)); // Output: HELLO WORLD

        String T2 = "HELLO WORLD";
        System.out.println(modifyString(T2)); // Output: HELLO WORLD

        String T3 = "d26243";
        System.out.println(modifyString(T3)); // Output: d26243

        String T4 = "esc";
        System.out.println(modifyString(T4)); // Output: esc

        String T5 = "hello world";
        System.out.println(modifyString(T5)); // Output: hello world
    }
}
