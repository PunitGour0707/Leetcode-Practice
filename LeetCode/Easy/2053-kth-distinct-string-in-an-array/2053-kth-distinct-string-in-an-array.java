class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        String ans="";
        HashMap<String,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        int cnt=0;
        for(int i=0;i<n;i++){
            if(mp.get(arr[i])==1)cnt++;
            if(cnt==k){
                ans=arr[i];
                break;
            }
        }
        return ans;
    }
}