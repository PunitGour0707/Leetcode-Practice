class Solution {
    public long subArrayRanges(int[] arr) {
        int n=arr.length;
        long ans=0,l,s;
        for(int i=0;i<n;i++){
            l=arr[i];
            s=arr[i];
            for(int j=i;j<n;j++){
               l=Math.max(arr[j],l);
               s=Math.min(arr[j],s);
               ans+=l-s;
            }
        }
        return ans;
    }
}