import java.util.ArrayList;
import java.util.List;

public class Trie {
    private Node root;

    public Trie() {
        root = new Node();
    }

    public void insert(String word) {// stringi charlara ayır, charlarla tree oluştur
        Node node = root;
        for (char ch : word.toCharArray()) {
            node.children.putIfAbsent(ch, new Node()); // önceden varsa eklememeli
            node = node.children.get(ch);
        }
        node.isEndOfWord = true;
    }

    public boolean search(String word) {
        Node node = root;
        for (char ch : word.toCharArray()) // kelimeyi charlara böl, trie deki charlarla karşılaştır
        {
            if (!node.children.containsKey(ch)) // eğer harfi bulduysa true dönmeli,
                return false;

            node = node.children.get(ch); // bir sonraki chara eriş
        }
        return node.isEndOfWord;
    }

    public List<String> suggest(String word) {

        List<String> suggestions = new ArrayList<String>();

        Node node = root;

        for (char ch : word.toCharArray()) {

            if (!node.children.containsKey(ch)) // gezinirken içine alınan worddeki harflerden hiçbiri olmadıysa dön
                return suggestions;

            node = node.children.get(ch);
        }
        findSuggestions(node, word, suggestions);
        return suggestions;
    }

    private void findSuggestions(Node node, String prefix, List<String> suggestions) {

        if (node.isEndOfWord) // kelimeyi ekle (base case)
            suggestions.add(prefix);

        for (char ch : node.children.keySet()) // triedeki tüm harfleri dön (prefix chars)
            findSuggestions(node.children.get(ch), prefix + ch, suggestions);

    }
}
