package JavaCook;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_79{
    private static final int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};

    /**
     * L is word.length()
     * @TimeComplexity O(m * n * 3^(L-1))
     * @SpaceComplexity O(L)
     */
    public boolean exist_google_l4(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        for(int i = 0; i < m; i++){
            for(int j = 0;  j < n; j++){
                if(backtrack(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean backtrack(char[][] board,String word,int x, int y, int index){
        if (board[x][y] != word.charAt(index)) {
            return false;
        }

        if (index == word.length() - 1) {
            return true;
        }

        char original = board[x][y];
        board[x][y] = '#';

        for(int[] direction : directions){
            int newX = x + direction[0];
            int newY = y + direction[1];

            if(newX >= 0 && newX < board.length && newY >= 0 && newY < board[0].length && board[newX][newY] != '#'){
                if (backtrack(board, word, newX, newY, index+1)) {
                    board[x][y] = original;
                    return true;
                }
            }
        }

        board[x][y] = original;
        return false;
    }
}