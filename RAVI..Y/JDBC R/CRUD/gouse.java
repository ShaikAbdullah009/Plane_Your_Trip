It looks like you have some code to work with but there are some syntax issues and incomplete parts. I'll clean up the code and fill in the gaps. Here’s the revised version:

java
import java.util.*;

class Main {

    public static int findMex(Set<Integer> set) {
        int mex = 0;
        while (set.contains(mex)) {
            mex++;
        }
        return mex;
    }

    public static int minRemovalsToChangeMex(List<Integer> arr) {
        Set<Integer> set = new HashSet<>(arr);
        int originalMex = findMex(set);
        Map<Integer, Integer> countMap = new HashMap<>();
        
        for (int num : arr) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        if (originalMex == 0) {
            return countMap.getOrDefault(0, 0);
        }

        if (countMap.containsKey(originalMex)) {
            return countMap.get(originalMex);
        }

        return 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the number of elements:");
        int n = scanner.nextInt();
        
        List<Integer> arr = new ArrayList<>();
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr.add(scanner.nextInt());
        }
        
        int result = minRemovalsToChangeMex(arr);
        System.out.println("Minimum removals to change MEX: " + result);
    }
}


Here are the changes and corrections I made:
1. Corrected the syntax errors.
2. Completed the implementation of the minRemovalsToChangeMex method.
3. Added the main method for testing the functionality.
4. Added user input to test the code.

You can compile and run this code to test its functionality. Let me know if you need any further adjustments!