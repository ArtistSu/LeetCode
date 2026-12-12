package JavaCook;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_52{

    /**
     * @TimeComplexity O(n! * n * n)
     * where n! is the upper bound on the
     * number of possible column permutations, and each candidate placement
     * requires O(n) time to validate.
     * @SpaceComplexity O(n^2)
     * for the boolean board, with O(n) additional
     * space for the recursion stack.
     */
    public int totalNQueens_google_l4(int n) {
        boolean[][] board = new boolean[n][n];
        return backtrack(board, 0, n);
    }

    public int backtrack(boolean[][] board, int row, int n) {
        if (row == n) {
            return 1;
        }

        int res = 0;

        for (int col = 0; col < n; col++) {
            if (isValid(board, row, col, n)) {
                board[row][col] = true;

                res += backtrack(board, row + 1, n);

                board[row][col] = false;
            }
        }

        return res;
    }

    public boolean isValid(boolean[][] board, int row, int col, int n) {
        for (int i = 0; i < row; i++) {
            if (board[i][col]) {
                return false;
            }
        }

        int i = row - 1;
        int j = col - 1;

        while (i >= 0 && j >= 0) {
            if (board[i][j]) {
                return false;
            }
            i--;
            j--;
        }

        i = row - 1;
        j = col + 1;

        while (i >= 0 && j < n) {
            if (board[i][j]) {
                return false;
            }
            i--;
            j++;
        }

        return true;
    }

}