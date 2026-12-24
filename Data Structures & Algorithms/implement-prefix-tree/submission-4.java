class TrieNode {
    Map<Character, TrieNode> childrens;
    boolean endOfWord;

    TrieNode() {
        childrens = new HashMap<>();
        endOfWord = false;   
    }
}

class PrefixTree {
    TrieNode node;
   
    public PrefixTree() {
        node = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = node;
        for(char ch : word.toCharArray()) {
            if(!curr.childrens.containsKey(ch)) {
                curr.childrens.put(ch, new TrieNode());
            }
            curr = curr.childrens.get(ch);
        }
        curr.endOfWord = true;
    }

    public boolean search(String word) {
        TrieNode curr = node;
        for(char ch : word.toCharArray()) {
            if(!curr.childrens.containsKey(ch)) {
                return false;
            }
            curr = curr.childrens.get(ch);
        }
        return curr.endOfWord;
    }

    public boolean startsWith(String prefix) {
        TrieNode curr = node;
        for(char ch : prefix.toCharArray()) {
            if(!curr.childrens.containsKey(ch)) {
                return false;
            }
            curr = curr.childrens.get(ch);
        }
        return true;
    }
}
