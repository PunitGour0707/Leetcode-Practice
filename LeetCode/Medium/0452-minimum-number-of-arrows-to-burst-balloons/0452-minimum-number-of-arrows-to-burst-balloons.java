class Solution {
    public int findMinArrowShots(int[][] arr) {
        Arrays.sort(arr,(a,b)->Integer.compare(a[1],b[1]));
       
        int n = arr.length;
        int ans = 1;
        int i = 1;
        int max = arr[0][1];
        while (i < n) {
            if(max<arr[i][0]){
               ans++;
               max=arr[i][1];
            }
            i++;
        }
        return ans;
    }
}