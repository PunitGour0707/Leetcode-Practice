class Solution {
    public int minimumBuckets(String s) {
        int n=s.length();
        char[] arr=s.toCharArray();
        for(int i=0;i<n;i++){
             if(arr[i]=='H' ){
               if(i>0 && arr[i-1]=='b'){
                continue;
               }
                else if(i<n-1 && arr[i+1]=='.'){
                arr[i+1]='b';
               }
               else if(i>0 && arr[i-1]=='.'){
                arr[i-1]='b';
               }
              
               else return -1;
             }
        }
        int cnt=0;
        for(int i=0;i<n;i++){
            if(arr[i]=='b')cnt++;
        }
        return cnt;
        
    }
}