/*
// Definition for a QuadTree node.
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
*/

class Solution {
    public Node construct(int[][] grid) {
        return dfs(grid, 0, 0,  grid.length);
    }

    private Node dfs(int[][] grid, int row, int col, int n) {
        if(n == 1) {
            return new Node(grid[row][col] == 1, true);
        }

        int mid = n / 2;
        Node topLeft = dfs(grid, row, col, mid);
        Node topRight = dfs(grid, row, col + mid, mid);
        Node botLeft = dfs(grid, row + mid, col, mid);
        Node botRight = dfs(grid, row + mid, col + mid, mid);

        if(topLeft.isLeaf && topRight.isLeaf && botLeft.isLeaf && botRight.isLeaf 
            && topLeft.val == topRight.val && topRight.val == botLeft.val && botLeft.val == botRight.val) {
            return new Node(topLeft.val, true);
        }

        return new Node(true, false, topLeft, topRight, botLeft, botRight);
    }
}