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

    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node
bottomRight) { this.val = val; this.isLeaf = isLeaf; this.topLeft = topLeft; this.topRight =
topRight; this.bottomLeft = bottomLeft; this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    public Node construct(int[][] grid) {
        return construct(grid, 0, grid[0].length, 0, grid.length);
    }

    private Node construct(int[][] grid, int left, int right, int top, int bottom) {
        Node currentNode = new Node();

        boolean isLeaf = true;
        int prev = grid[top][left];
        for (int i = top; i < bottom && isLeaf; i++) {
            for (int j = left; j < right && isLeaf; j++) {
                if (grid[i][j] != prev) {
                    isLeaf = false;
                }
            }
        }

        if (isLeaf) {
            currentNode.val = prev == 1;
            currentNode.isLeaf = isLeaf;
            return currentNode;
        } else {
            int horizontalSplit = (left + right) / 2;
            int verticalSplit = (top + bottom) / 2;
            currentNode.topLeft = construct(grid, left, horizontalSplit, top, verticalSplit);
            currentNode.topRight = construct(grid, horizontalSplit, right, top, verticalSplit);
            currentNode.bottomLeft = construct(grid, left, horizontalSplit, verticalSplit, bottom);
            currentNode.bottomRight =
                construct(grid, horizontalSplit, right, verticalSplit, bottom);
        }

        return currentNode;
    }
}