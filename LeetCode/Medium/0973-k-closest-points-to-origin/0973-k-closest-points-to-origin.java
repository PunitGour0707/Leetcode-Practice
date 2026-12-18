class Solution {
    public int[][] kClosest(int[][] arr, int k) {
        int n = arr.length;
        HashMap<Double, List<int[]>> mp = new HashMap<>();
        PriorityQueue<Double> pq = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            double x = Math.sqrt(Math.pow(arr[i][0], 2) + Math.pow(arr[i][1], 2));
            mp.putIfAbsent(x, new ArrayList<>());
            mp.get(x).add(arr[i]);
            pq.add(x);
        }
        int[][] ans = new int[k][2];
        int cnt = 0;
        while (cnt < k && !pq.isEmpty()) {
            List<int[]> li = mp.get(pq.poll());
            for (int[] current : li) {
                if (cnt > k)
                    break;
                ans[cnt][0] = current[0];
                ans[cnt][1] = current[1];
                cnt++;
            }
        }
        return ans;
    }
}