class TrieNode {
    Map<Character, TrieNode> childrens;
    boolean endOfWord;

    TrieNode() {
        childrens = new HashMap<>();
        endOfWord = false;
    }

    void addWord(String word) {
        TrieNode curr = this;

        for (char ch : word.toCharArray()) {
            if (!curr.childrens.containsKey(ch)) {
                curr.childrens.put(ch, new TrieNode());
                curr = curr.childrens.get(ch);
            } else {
                curr = curr.childrens.get(ch);
            }
        }
        curr.endOfWord = true;
    }
}

class Solution {
    int ROWS;
    int COLS;

    List<String> res = new ArrayList<>();

    // need to store these words in trie
    //  = ["bat","cat","back","backend","stack"]

    // need to verify that ongoing seraching, is the words available?
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode node = new TrieNode();

        for (String word : words) {
            node.addWord(word);
        }

        ROWS = board.length;

        COLS = board[0].length;

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                dfs(i, j, new StringBuilder(), board, node);
            }
        }

        return res;
    }

    private void dfs(int i, int j, StringBuilder sb, char[][] board, TrieNode node) {
        if (i < 0 || i >= ROWS || j < 0 || j >= COLS || board[i][j] == '#') {
            return;
        }

        char ch = board[i][j];

        TrieNode nextNode = node.childrens.get(ch);

        if (nextNode == null) {
            return;
        }

        sb.append(ch);

        if (nextNode.endOfWord) {
            res.add(sb.toString());
            nextNode.endOfWord = false;
        }

        board[i][j] = '#';

        // up
        dfs(i - 1, j, sb, board, nextNode);

        // down
        dfs(i + 1, j, sb, board, nextNode);

        // left
        dfs(i, j - 1, sb, board, nextNode);

        // right
        dfs(i, j + 1, sb, board, nextNode);

        board[i][j] = ch;
        sb.deleteCharAt(sb.length() - 1);
    }
}