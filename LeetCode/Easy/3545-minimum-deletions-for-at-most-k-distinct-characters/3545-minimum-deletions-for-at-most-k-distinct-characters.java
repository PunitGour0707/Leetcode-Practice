class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int[] hash=new int[26];
        for(int i=0;i<n;i++){
            hash[s.charAt(i)-'a']++;
        }
        PriorityQueue<Integer> pq=new PriorityQueue();
        for(int i=0;i<26;i++){
            if(hash[i]!=0)pq.add(hash[i]);
        }
        int cnt=0;
        while(pq.size()>k){
            cnt+=pq.poll();
        }
        return cnt;
    }
}