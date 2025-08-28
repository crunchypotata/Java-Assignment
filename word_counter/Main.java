import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("\nВведите предложение: ");
        String text = input.nextLine();

        System.out.print("Количество совпадений: ");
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
                System.out.println("Cлово " + entry.getKey() + " встречается " + n + " раз(а)");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Нет слов с количеством повторений " + n);
        }
    }
}



