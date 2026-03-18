
class Main {

    static void rearrange(int[] a, int l, int h) {
        if (l >= h) {
            return;
        }
        int p = a[l];
        int i = l;
        for (int j = l + 1; j <= h; j++) {
            if (a[j] < p) {
                i++;
                int t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }
        a[l] = a[i];
        a[i] = p;
        rearrange(a, l, i);
        rearrange(a, i + 1, h);
    }

    public static void main(String[] args) {
        int[] road = {1, 2, 3, 4, 5};
        rearrange(road, 0, road.length - 1);
        System.out.println(road[3]);
    }
}
