class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int m = pairs.size();
        StringBuilder sb=new StringBuilder(s);
        List<List<Integer>> li = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            li.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int a = pairs.get(i).get(0);
            int b = pairs.get(i).get(1);
            li.get(a).add(b);
            li.get(b).add(a);
        }
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            if(!vis[i]){
                ArrayList<Integer> curidx=new ArrayList<>();
                ArrayList<Character> cur=new ArrayList<>();
                dfs(li,i,curidx,vis);
                for(int j=0;j<curidx.size();j++){
                    cur.add(s.charAt(curidx.get(j)));
                }
                Collections.sort(cur);
                Collections.sort(curidx);
                for(int j=0;j<cur.size();j++){
                    sb.setCharAt(curidx.get(j),cur.get(j));
                }

            }
        }
        return sb.toString();
    }
    public void dfs(List<List<Integer>> li,int i,List<Integer> curidx,boolean[] vis){
        if(i>=li.size() || vis[i])return;
        curidx.add(i);
        vis[i]=true;
        for(int  nei:li.get(i)){
            if(!vis[nei]){
                dfs(li,nei,curidx,vis);
            }
        }
    }

}