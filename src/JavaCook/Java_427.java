package JavaCook;
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;


    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}

public class Java_427 {
    public Node construct_google_l4(int[][] grid) {
        return dfs(grid,0,0,grid.length);
    }

    public Node dfs(int[][] grid, int row, int col, int size){
        int val = grid[row][col];

        for(int i = row; i < row+size; i++){
            for(int j = col; j < col+size; j++){
                if(grid[i][j] != val){
                    int half = size / 2;

                    Node topLeft = dfs(grid, row, col, half);
                    Node topRight = dfs(grid, row, col + half, half);
                    Node bottomLeft = dfs(grid, row + half, col, half);
                    Node bottomRight = dfs(grid, row + half, col + half, half);

                    return new Node(true,false,topLeft,topRight,bottomLeft,bottomRight);
                }
            }
        }

        return new Node(val == 1, true, null,null,null,null);
    }
}
