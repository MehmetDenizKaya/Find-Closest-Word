import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Trie trie = new Trie();
        try (BufferedReader br = new BufferedReader(new FileReader("dictionary.txt"))) {
            String word;

            while ((word = br.readLine()) != null) {
                trie.insert(word.toUpperCase());
            }
        } catch (IOException e) {
            System.out.println("Error opening file: " + e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("input: ");
            String input = scanner.nextLine().toUpperCase();//

            if (input.isEmpty()) // check for last space(" ")
                break;

            if (trie.search(input))
                System.out.println("output -> correct word");

            else {
                List<String> suggestions = trie.suggest(input);// önceden alınan suggestionları al buraya koy
                System.out.print("output -> misspelled?");
                for (int i = 0; i < Math.min(3, suggestions.size()); i++) {
                    System.out.print(" " + suggestions.get(i));
                    if (i < Math.min(3, suggestions.size()) - 1)
                        System.out.print(",");

                }
                System.out.println();
            }
        }
        scanner.close();
    }
}
