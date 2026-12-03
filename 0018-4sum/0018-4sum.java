class Solution {
    public List<List<Integer>> fourSum(int[] arr, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (i != 0 && arr[i] == arr[i - 1])
                continue;
            for (int j = i + 1; j < n; j++) {
                if (j != i + 1 && arr[j] == arr[j - 1])
                    continue;
                int k = j + 1;
                int l = n - 1;
                while (k < l) {
                    long sum = arr[i];
                    sum += arr[j];
                    sum += arr[k];
                    sum += arr[l];

                    if (sum > t)
                        l--;
                    else if (sum < t)
                        k++;
                    else if (sum == t) {
                        List<Integer> currans = new ArrayList<>();
                        currans.add(arr[i]);
                        currans.add(arr[j]);
                        currans.add(arr[k]);
                        currans.add(arr[l]);
                        ans.add(currans);
                        k++;
                        l--;
                        while (k < l && arr[k] == arr[k - 1])
                            k++;
                        while (k < l && arr[l] == arr[l + 1])
                            l--;
                    }
                }
            }
        }
        return ans;
    }
}