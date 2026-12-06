import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    // 网格
    private final boolean[] grid;
    private final int size;
    private int openNum = 0;
    // 并查集
    private final WeightedQuickUnionUF unionUF;
    private final WeightedQuickUnionUF fullUF;
    // 头尾哨兵节点
    private final int topSentinel;
    private final int bottomSentinel;

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("N must be positive");
        }
        this.grid = new boolean[n * n];
        this.size = n;
        // 初始化并查集
        unionUF = new WeightedQuickUnionUF(n * n + 2); // 最后两个节点是头尾哨兵
        fullUF = new WeightedQuickUnionUF(n * n + 1);   // 不带尾哨兵
        topSentinel = n * n;
        bottomSentinel = n * n + 1;
    }

    private void validate(int row, int col) {
        if (row < 1 || row > this.size || col < 1 || col > this.size) {
            throw new IllegalArgumentException("row and col must be between 1 and n");
        }
    }

    private int getIndex(int row, int col) {
        // 行和列下标都是正整数（从1开始）
        return (row - 1) * this.size + (col - 1);
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        validate(row, col);
        if (isOpen(row, col)) {
            return;
        }

        int index = getIndex(row, col);
        this.grid[index] = true;
        this.openNum++;

        // 检查上下左右，如果是打开的就合并
        if (row >= 2) {
            if (isOpen(row - 1, col)) {
                unionUF.union(getIndex(row - 1, col), index);
                fullUF.union(getIndex(row - 1, col), index);
            }
        }
        if (row <= this.size - 1) {
            if (isOpen(row + 1, col)) {
                unionUF.union(getIndex(row + 1, col), index);
                fullUF.union(getIndex(row + 1, col), index);
            }
        }
        if (col >= 2) {
            if (isOpen(row, col - 1)) {
                unionUF.union(getIndex(row, col - 1), index);
                fullUF.union(getIndex(row, col - 1), index);
            }
        }
        if (col <= this.size - 1) {
            if (isOpen(row, col + 1)) {
                unionUF.union(getIndex(row, col + 1), index);
                fullUF.union(getIndex(row, col + 1), index);
            }
        }

        // 如果位于最上面或者最下面，连接到哨兵
        if (row == 1) {
            unionUF.union(index, topSentinel);
            fullUF.union(index, topSentinel);
        }
        if (row == this.size) {     // 不能用else-if，对1x1网格
            unionUF.union(index, bottomSentinel);
        }
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        validate(row, col);
        return grid[getIndex(row, col)];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        validate(row, col);
        return fullUF.find(topSentinel) == fullUF.find(getIndex(row, col));
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return this.openNum;
    }

    // does the system percolate?
    public boolean percolates() {
        return unionUF.find(topSentinel) == unionUF.find(bottomSentinel);
    }

    // test client (optional)
    public static void main(String[] args) {

    }
}
