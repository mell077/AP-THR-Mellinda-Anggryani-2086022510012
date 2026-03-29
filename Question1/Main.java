package Question1;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        String input = "holly may interesting MARCH corey November junior january paul december";

        // 1. Stack input
        Stack<String> inputStack = new Stack<>();
        String[] words = input.split(" ");

        for (String word : words) {
            inputStack.push(word);
        }

        // 2. HashMap pasangan
        HashMap<String, String> map = new HashMap<>();

        while (!inputStack.isEmpty()) {
            String value = inputStack.pop();
            String key = inputStack.pop();
            map.put(key, value);
        }

        // 3. Stack hasil
        Stack<String> resultStack = new Stack<>();

        String[] order = {"junior", "interesting", "holly", "corey", "paul"};

        for (String key : order) {
            resultStack.push(key);
            resultStack.push(map.get(key));
        }

        // 4. Output array
        String[] result = resultStack.toArray(new String[0]);

        System.out.println(Arrays.toString(result));
    }
}