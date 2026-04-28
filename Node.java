import java.util.HashMap;
import java.util.Map;

import java.util.HashMap;
import java.util.Map;

class Node {
    Map<Character, Node> children = new HashMap<>();
    boolean isEndOfWord;

    public Node() {
        this.isEndOfWord = false;
    }
}