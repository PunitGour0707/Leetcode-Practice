class Solution {
    public int findTheDistanceValue(int[] a1, int[] a2, int d) {
        int n=a1.length;
        int ans=0;
        for(int i=0;i<n;i++){
            boolean yes=true;
            for(int j=0;j<a2.length;j++){
                if(Math.abs(a1[i]-a2[j])<=d){
                    yes=false;
                    break;
                }
            }
            if(yes) ans++;
        }
        return ans;
    }

}