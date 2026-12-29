class Solution {
    public int deleteAndEarn(int[] arr) {
        int n=arr.length;
        Arrays.sort(arr);
        int[] dp=new int[20000+2];
        Arrays.fill(dp,-1);
        return solve(arr,0,dp);
    }
    public int solve(int[] arr,int i,int[] dp){
        if(i>=arr.length)return 0;
        int val=arr[i];
        int cursum=0;
        int idx=i;
        if(dp[i]!=-1)return dp[i];
        while(idx<arr.length && arr[idx]==val){
            cursum+=arr[i];
            idx++;
        }
        int i1=idx;
        if(idx<=arr.length-1) val=arr[i]+1;
        while(idx<arr.length && arr[idx]==val){
         idx++;
        }
        int i2=idx;
        return dp[i]=Math.max(cursum+solve(arr,i2,dp),solve(arr,i1,dp));

    }
}