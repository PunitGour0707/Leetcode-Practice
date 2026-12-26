class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> li) {
        int n=li.size();
        int[] hash=new int[101];
        for(int i=0;i<n;i++){
            hash[li.get(i)]++;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<101;i++){
            if(hash[i]%2!=0)ans.add(i);
        }
        return ans;
    }
}