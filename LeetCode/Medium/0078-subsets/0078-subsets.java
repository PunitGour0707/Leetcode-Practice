class Solution {
    // List<List<Integer>> ans;
    // public void solver(int[] arr,int idx, List<Integer> sub){
    //     if (idx>=arr.length){
    //         ans.add(new ArrayList<>(sub);
    //         return;
    //     }
    //     sub.add(arr[idx]);
    //     solver(arr,idx+1,sub);
    //     sub.remove(sub.size()-1);
    //     solver(arr,idx+1,sub);
    // }
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>>ans=new ArrayList<>();
        // List<Integer> sub=new ArrayList<>();
        // solver(arr,0,sub);
        // return ans;
        int n= arr.length;
        int num=1<<n;
        for(int i=0;i<num;i++){
        List<Integer> sub=new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i &(1<<j))!=0) sub.add(arr[j]);
            }
            ans.add(sub);
        }
        return ans;
    }
}