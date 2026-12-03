class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        int n=arr.length;
        Arrays.sort(arr);
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i!=0 && arr[i]==arr[i-1]) continue;
            int j=i+1;
            int k=n-1;
            while(j<k){
                int sum=arr[i]+arr[j]+arr[k];
                if(sum<0) j++;
                else if(sum>0) k--;
                else {
                    List<Integer> triplet=new ArrayList<>();
                    triplet.add(arr[i]);
                    triplet.add(arr[j]);
                    triplet.add(arr[k]);
                    j++;
                    k--;
                    ans.add(triplet);
                    while(j<k && arr[j]==arr[j-1]) j++;
                    if(k!=n-1){
                        while(j<k && arr[k]==arr[k+1]) k--;
                    }
                    
                }
            }
        }
        return ans;
    }
}