class Solution {
    public List<List<Integer>> kSmallestPairs(int[] a1, int[] a2, int k) {
        int n = a1.length;
        int m = a2.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> (b[0] + b[1]) - (a[0] + a[1]));
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (pq.size() < k)
                    pq.add(new int[] { a1[i], a2[j] });
                else if (pq.size() >= k && pq.peek()[0] + pq.peek()[1] > a1[i] + a2[j]) {
                    pq.poll();
                    pq.add(new int[] { a1[i], a2[j] });

                } else
                    break;

            }
        }
        List<List<Integer>> a = new ArrayList<>();
        while (k > 0) {
            List<Integer> temp = new ArrayList<>();
            int[] p = pq.poll();
            temp.add(p[0]);
            temp.add(p[1]);
            a.add(temp);
            k--;
        }
        return a;

    }
}