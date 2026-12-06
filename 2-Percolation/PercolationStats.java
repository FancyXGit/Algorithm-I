import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;

public class PercolationStats {

    private double mean;
    private double stddev;
    private double confidenceLo;
    private double confidenceHi;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException("n or trials must be postive");
        }

        double[] count = new double[trials];

        // 待抽取的索引
        int[] toSelect = new int[n * n];
        int remain = n * n;
        for (int i = 0; i < n * n; i++) {
            toSelect[i] = i;
        }

        for (int i = 0; i < trials; i++) {
            Percolation p = new Percolation(n);

            int site = 0;

            while (!p.percolates() && remain > 0) {
                int selectIndex = StdRandom.uniformInt(remain);
                int select = toSelect[selectIndex];

                p.open(select / n + 1, select % n + 1);

                intSwap(toSelect, selectIndex, remain - 1);
                remain--;

                site++;
            }

            count[i] = (double) site / (n * n);
            for (int j = 0; j < n * n; j++) {
                toSelect[j] = j;
            }
            remain = n * n;
        }

        this.mean = StdStats.mean(count);
        this.stddev = StdStats.stddev(count);

        this.confidenceLo = this.mean - (1.96 * this.stddev) / Math.sqrt(count.length);
        this.confidenceHi = this.mean + (1.96 * this.stddev) / Math.sqrt(count.length);
    }

    private void intSwap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    // sample mean of percolation threshold
    public double mean() {
        return mean;
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return stddev;
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        return confidenceLo;
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        return confidenceHi;
    }

    // test client (see below)
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);

        PercolationStats ps = new PercolationStats(n, trials);

        System.out.printf("%-18s = %.16f%n", "mean", ps.mean());
        System.out.printf("%-18s = %.16f%n", "stddev", ps.stddev());
        System.out.printf("%-18s = [%.16f, %.16f]%n", "95% confidence interval", ps.confidenceLo(),
                          ps.confidenceHi());
    }
}
