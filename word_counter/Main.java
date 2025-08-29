import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("\nEnter a sentence: ");
        String text = input.nextLine();

        System.out.print("Number of matches: ");
        int n = input.nextInt();

        input.close();
        System.out.println();

        String[] words = text.toLowerCase().trim().split("\\s+");

        Map<String, Integer> valueCount = new HashMap<>();
        for (String word : words) {
            valueCount.put(word, valueCount.getOrDefault(word, 0) + 1);
        }

        boolean found = false;

        for (Map.Entry<String, Integer> entry : valueCount.entrySet()) {
            if (entry.getValue() == n) {
                System.out.println("Word " + entry.getKey() + " is there " + n + " times");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No words with the given frequency " + n);
        }
    }
}



