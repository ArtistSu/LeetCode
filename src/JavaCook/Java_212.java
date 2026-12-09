package JavaCook;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_212 {
    private static class TrieNode {
        private boolean isEnd;
        private TrieNode[] children;

        public TrieNode() {
            this.children = new TrieNode[26];
        }
    }

    private TrieNode root;

    private final int[][] directions = new int[][]{{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

    /**
     * B is the total number of characters across all words.
     * L is the longest word in words array
     * @TimeComplexity O(m * n * 4 * 3 ^(L-1))
     * @SpaceComplexity O(B + L) TrieTree will tale O(B), DFS and StringBuilder will take O(L)
     */
    public List<String> findWords_google_l4(char[][] board, String[] words) {
        // Defensive check
        if (board == null || board.length == 0 ||
                board[0].length == 0 ||
                words == null || words.length == 0) {
            return new ArrayList<>();
        }

        List<String> res = new ArrayList<>();

        // 1. Build Trie tree
        root = new TrieNode();
        for (String word : words) {
            buildTrieTree(root, word, 0);
        }

        // 2. DFS
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int idx = board[i][j] - 'a';
                if (root.children[idx] != null) {
                    dfs(board, i, j, root, res, new StringBuilder());
                }
            }
        }
        return res;
    }

    public void buildTrieTree(TrieNode root, String word, int index) {
        if (index == word.length()) {
            root.isEnd = true;
            return;
        }

        char ch = word.charAt(index);
        int idx = ch - 'a';
        if (root.children[idx] == null) {
            root.children[idx] = new TrieNode();
        }
        buildTrieTree(root.children[idx], word, index + 1);
    }

    public void dfs(char[][] board, int x, int y, TrieNode node, List<String> res, StringBuilder path) {
        char ch = board[x][y];
        int idx = ch - 'a';

        if (node.children[idx] == null) {
            return;
        }

        TrieNode next = node.children[idx];
        path.append(ch);

        if (next.isEnd) {
            // collect res
            res.add(path.toString());
            // Distinct
            next.isEnd = false;
        }

        board[x][y] = '#';

        int m = board.length;
        int n = board[0].length;
        for (int[] direction : directions) {
            int newX = x + direction[0];
            int newY = y + direction[1];
            if (newX < 0 || newY < 0 || newX >= m || newY >= n) continue;

            if (board[newX][newY] != '#') {
                dfs(board, newX, newY, next, res, path);
            }
        }

        board[x][y] = ch;
        path.deleteCharAt(path.length() - 1);
    }
}