import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdRandom;

public class RandomWord {
    public static void main(String[] args) {
        String champion = "";
        int count = 1;
        while (!StdIn.isEmpty()) {
            String candidate = StdIn.readString();
            if (count == 1 || StdRandom.bernoulli(1.0 / count)) {
                champion = candidate;
            }
            count++;
        }
        System.out.println(champion);
    }
}
