package tads;

public class DisJointSet {
    int[] sets;

    public DisJointSet(int n) {
        sets = new int[n + 1];
        for (int i = 0; i < n; i++) {
            sets[i] = i;
        }
    }

    public int find(int x) {
        if (sets[x] == x)
            return x;
        return find(sets[x]);
    }

    public void join(int x, int y) {
        int xRep = find(x);
        int yRep = find(y);
        sets[yRep] = xRep;
    }

}
