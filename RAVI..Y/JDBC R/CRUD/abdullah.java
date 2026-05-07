public class ModifyString {

    public static String modifyString(String T) {
        // Check if the string contains any numerical values
        if (T.matches(".*\\d.*")) {
            return T; // Return the string as is if it contains any numerical values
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
        String T1 = "HelloWorld";
        String T2 = "helloWorld";
        String T3 = "Hello123";
        String T4 = "123Hello";
        String T5 = "";

        System.out.println(modifyString(T1));  // Output: "HELLOWORLD"
        System.out.println(modifyString(T2));  // Output: "helloworld"
        System.out.println(modifyString(T3));  // Output: "Hello123"
        System.out.println(modifyString(T4));  // Output: "123Hello"
        System.out.println(modifyString(T5));  // Output: ""
    }
}
